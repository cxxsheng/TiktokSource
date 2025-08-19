package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import bytedance.io.BdFileSystem;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherImgInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MGT {
    public static final UrlModel LIZ(Message message, StoryPictureContent storyPictureContent, String str) {
        UrlModel url;
        UrlModel url2;
        if (message.isSelf()) {
            String picturePath = storyPictureContent.getPicturePath(message);
            List<Attachment> attachments = message.getAttachments();
            if (!CollectionUtils.isEmpty(attachments)) {
                String localPath = attachments.get(0).getLocalPath();
                if (!C1900090zR6.LJIILL(localPath) ? !(TextUtils.isEmpty(localPath) || !BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(localPath))) : FileUtils.exists(localPath)) {
                    picturePath = localPath;
                }
            }
            if (str == null) {
                url2 = storyPictureContent.getUrl();
            } else {
                url2 = storyPictureContent.getUrl(str);
            }
            if (C558560Loh.LIZ()) {
                LruCache<String, String> lruCache = C0MGX.LIZ;
                picturePath = C0MGX.LIZLLL(storyPictureContent, message, true);
            }
            return C0MGX.LJ(url2, picturePath);
        }
        if (str == null) {
            url = storyPictureContent.getUrl();
        } else {
            url = storyPictureContent.getUrl(str);
        }
        return C0MGX.LJ(url, null);
    }

    public static final void LIZIZ(final Message message, final String size, Function0<Unit> function0, final Function1<? super UrlModel, Unit> callback) {
        ShootTogetherImgInfo shootTogetherImgInfo;
        EncryptUrlModel url;
        UrlModel coverUrl;
        List<String> urlList;
        UrlModel coverUrl2;
        List<String> urlList2;
        IMUrlModel coverUrl3;
        List<String> urlList3;
        UrlModel coverUrl4;
        List<String> urlList4;
        UrlModel coverUrl5;
        List<String> urlList5;
        List<String> urlList6;
        UrlModel coverUrl6;
        List<String> urlList7;
        IMUrlModel coverUrl7;
        List<String> urlList8;
        boolean z;
        String oid;
        final EncryptUrlModel poster;
        UrlModel displayPoster;
        boolean z2;
        String oid2;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        UrlModel urlModelLJ = null;
        String localPoster = null;
        String str = null;
        coverUrl = null;
        coverUrl = null;
        coverUrl = null;
        UrlModel coverUrl8 = null;
        urlModelLJ = null;
        urlModelLJ = null;
        if (baseContentLJLIL instanceof StoryVideoContent) {
            final StoryVideoContent storyVideoContent = (StoryVideoContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(storyVideoContent, "<this>");
            StoryVideoContent.Companion.updateContentLocal(storyVideoContent, message);
            final EncryptUrlModel poster2 = storyVideoContent.getPoster();
            if (poster2 != null && poster2.hasUrlList()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (CommonExtKt.LJJJLL(message)) {
                callback.invoke(null);
                return;
            }
            if (!C0MGX.LJI(message, null, false, 6) && !z2) {
                if (poster2 != null && (oid2 = poster2.getOid()) != null && oid2.length() != 0) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                    if (poster2 == null) {
                        return;
                    }
                    poster2.fetchUrlList(size, new InterfaceC558320LoJ() { // from class: X.0MGJ
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            callback.invoke(C0MGX.LJ(storyVideoContent.getDisplayPoster(size), storyVideoContent.getLocalPoster()));
                            message.updateContent(storyVideoContent);
                            Message message2 = message;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            CommonExtKt.LJJLIIIJ(message2, UpdateMessageParam.LJIIJ);
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            callback.invoke(null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed fetching url_list! oid = ");
                            sb.append(poster2.getOid());
                            sb.append(", size = ");
                            sb.append(size);
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                    return;
                }
                callback.invoke(null);
                return;
            }
            callback.invoke(C0MGX.LJ(storyVideoContent.getDisplayPoster(null), storyVideoContent.getLocalPoster()));
            return;
        }
        if (baseContentLJLIL instanceof XPlanOeVideoContent) {
            final XPlanOeVideoContent xPlanOeVideoContent = (XPlanOeVideoContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(xPlanOeVideoContent, "<this>");
            StoryVideoContent storyVideoContent2 = xPlanOeVideoContent.getStoryVideoContent();
            if (storyVideoContent2 != null && (poster = storyVideoContent2.getPoster()) != null) {
                if (poster.hasUrlList("")) {
                    StoryVideoContent storyVideoContent3 = xPlanOeVideoContent.getStoryVideoContent();
                    if (storyVideoContent3 != null) {
                        displayPoster = storyVideoContent3.getDisplayPoster("");
                    } else {
                        displayPoster = null;
                    }
                    StoryVideoContent storyVideoContent4 = xPlanOeVideoContent.getStoryVideoContent();
                    if (storyVideoContent4 != null) {
                        localPoster = storyVideoContent4.getLocalPoster();
                    }
                    callback.invoke(C0MGX.LJ(displayPoster, localPoster));
                    return;
                }
                String oid3 = poster.getOid();
                if (oid3 != null && oid3.length() != 0) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                    if (poster == null) {
                        return;
                    }
                    poster.fetchUrlList("", new InterfaceC558320LoJ() { // from class: X.0MGI
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            UrlModel displayPoster2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            StoryVideoContent storyVideoContent5 = xPlanOeVideoContent.getStoryVideoContent();
                            String localPoster2 = null;
                            if (storyVideoContent5 != null) {
                                displayPoster2 = storyVideoContent5.getDisplayPoster("");
                            } else {
                                displayPoster2 = null;
                            }
                            StoryVideoContent storyVideoContent6 = xPlanOeVideoContent.getStoryVideoContent();
                            if (storyVideoContent6 != null) {
                                localPoster2 = storyVideoContent6.getLocalPoster();
                            }
                            callback.invoke(C0MGX.LJ(displayPoster2, localPoster2));
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            callback.invoke(null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed fetching url_list! oid = ");
                            sb.append(poster.getOid());
                            sb.append(", size = ");
                            sb.append("");
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                    return;
                }
            }
            callback.invoke(null);
            return;
        }
        if (baseContentLJLIL instanceof StoryPictureContent) {
            final StoryPictureContent storyPictureContent = (StoryPictureContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(storyPictureContent, "<this>");
            if (CommonExtKt.LJJJLL(message)) {
                callback.invoke(null);
                return;
            }
            String str2 = LongPictureLoadUtil.LIZ;
            final String strLJ = LongPictureLoadUtil.LJ(storyPictureContent, size);
            final EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
            if (originUrl != null && originUrl.hasUrlList(strLJ)) {
                z = true;
            } else {
                z = false;
            }
            if (!C0MGX.LJI(message, null, true, 2) && !z) {
                if (originUrl != null && (oid = originUrl.getOid()) != null && oid.length() != 0) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                    if (originUrl == null) {
                        return;
                    }
                    originUrl.fetchUrlList(strLJ, new InterfaceC558320LoJ() { // from class: X.0MG9
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            callback.invoke(C0MGT.LIZ(message, storyPictureContent, strLJ));
                            message.updateContent(storyPictureContent);
                            Message message2 = message;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            CommonExtKt.LJJLIIIJ(message2, UpdateMessageParam.LJIIJ);
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            callback.invoke(null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed batching fetching url_list! oid = ");
                            sb.append(originUrl.getOid());
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                    return;
                }
                callback.invoke(null);
                return;
            }
            if (C558560Loh.LIZ()) {
                str = strLJ;
            }
            callback.invoke(LIZ(message, storyPictureContent, str));
            return;
        }
        if (baseContentLJLIL instanceof CommentShareContent) {
            CommentShareContent commentShareContent = (CommentShareContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(commentShareContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl7 = commentShareContent.getCoverUrl()) != null && (urlList8 = coverUrl7.getUrlList()) != null && urlList8.size() > 0) {
                callback.invoke(commentShareContent.getCoverUrl());
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        if (baseContentLJLIL instanceof ChapterShareContent) {
            ChapterShareContent chapterShareContent = (ChapterShareContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(chapterShareContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl6 = chapterShareContent.getCoverUrl()) != null && (urlList7 = coverUrl6.getUrlList()) != null && urlList7.size() > 0) {
                callback.invoke(chapterShareContent.getCoverUrl());
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        if (baseContentLJLIL instanceof OnlyPictureContent) {
            OnlyPictureContent onlyPictureContent = (OnlyPictureContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(onlyPictureContent, "<this>");
            callback.invoke(C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath()));
            return;
        }
        if (baseContentLJLIL instanceof SharePhotosContent) {
            SharePhotosContent sharePhotosContent = (SharePhotosContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(sharePhotosContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message)) {
                UrlModel coverUrlV2 = sharePhotosContent.getCoverUrlV2();
                if (coverUrlV2 != null && (urlList6 = coverUrlV2.getUrlList()) != null && urlList6.size() > 0) {
                    callback.invoke(coverUrlV2);
                    return;
                } else {
                    callback.invoke(null);
                    return;
                }
            }
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl5 = sharePhotosContent.getCoverUrl()) != null && (urlList5 = coverUrl5.getUrlList()) != null && urlList5.size() > 0) {
                callback.invoke(sharePhotosContent.getCoverUrl());
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        if (baseContentLJLIL instanceof ShareAwemeContent) {
            ShareAwemeContent shareAwemeContent = (ShareAwemeContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(shareAwemeContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl4 = shareAwemeContent.getCoverUrl()) != null && (urlList4 = coverUrl4.getUrlList()) != null && urlList4.size() > 0) {
                callback.invoke(shareAwemeContent.getCoverUrl());
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        if (baseContentLJLIL instanceof RefContent) {
            RefContent refContent = (RefContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(refContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl3 = refContent.getCoverUrl()) != null && (urlList3 = coverUrl3.getUrlList()) != null && urlList3.size() > 0) {
                callback.invoke(refContent.getCoverUrl());
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        if (baseContentLJLIL instanceof ImBulletViewContent) {
            ImBulletViewContent imBulletViewContent = (ImBulletViewContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(imBulletViewContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl2 = imBulletViewContent.getCoverUrl()) != null && (urlList2 = coverUrl2.getUrlList()) != null && !urlList2.isEmpty()) {
                coverUrl8 = imBulletViewContent.getCoverUrl();
            }
            callback.invoke(coverUrl8);
            return;
        }
        if (baseContentLJLIL instanceof ShareCloseFriendContent) {
            ShareCloseFriendContent shareCloseFriendContent = (ShareCloseFriendContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(shareCloseFriendContent, "<this>");
            if (C1754270vdu.LIZIZ().LJJJJI(message) && (coverUrl = shareCloseFriendContent.getCoverUrl()) != null && (urlList = coverUrl.getUrlList()) != null && urlList.size() > 0) {
                callback.invoke(shareCloseFriendContent.getCoverUrl());
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        if (baseContentLJLIL instanceof ShootTogetherContent) {
            ShootTogetherContent shootTogetherContent = (ShootTogetherContent) baseContentLJLIL;
            Intrinsics.checkNotNullParameter(shootTogetherContent, "<this>");
            if (CommonExtKt.LJJJLL(message)) {
                callback.invoke(null);
                return;
            }
            List<ShootTogetherImgInfo> mixedImages = shootTogetherContent.getMixedImages();
            if (mixedImages != null) {
                if (mixedImages.size() > 0) {
                    shootTogetherImgInfo = mixedImages.get(0);
                } else {
                    shootTogetherImgInfo = null;
                }
                ShootTogetherImgInfo shootTogetherImgInfo2 = shootTogetherImgInfo;
                if (shootTogetherImgInfo2 != null && (url = shootTogetherImgInfo2.getUrl()) != null) {
                    urlModelLJ = C0MGX.LJ(EncryptUrlModel.convert(url, ""), "");
                }
            }
            callback.invoke(urlModelLJ);
            return;
        }
        callback.invoke(null);
    }
}
