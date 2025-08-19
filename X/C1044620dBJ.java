package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageLiveVideoStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentQualityTag;
import com.ss.android.ugc.aweme.comment.model.CommentVideoStruct;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForHunterOpenCommentPanel;
import com.ss.android.ugc.aweme.experiment.CommentMultiImagesBugfixSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044620dBJ {
    public static final String LIZJ(Aweme aweme) {
        Comment comment;
        if (aweme != null && (comment = aweme.commentFeedOuterComment) != null) {
            return comment.getCid();
        }
        return null;
    }

    public static final String LIZLLL(Comment comment) {
        if (LJJIJIIJI(comment)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final int LJ(Comment comment) {
        if (comment != null && comment.getCommentAudio() != null) {
            return 1;
        }
        return 0;
    }

    public static final int LJIIJJI(Comment comment) {
        if (comment == null || comment.getCommentType() != 2) {
            return 1;
        }
        return 3;
    }

    public static final String LJIILJJIL(CommentRoot commentRoot) {
        if (commentRoot != null && commentRoot.LJ()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final int LJIILL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            return layoutParams.height;
        }
        return 0;
    }

    public static final boolean LJJI(Comment comment) {
        if (comment != null && comment.getCommentAudio() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIIJ(Comment comment) {
        if (!LJJIII(comment) && !LJJIIJZLJL(comment)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIIJI(Comment comment) {
        if (!LJJJJ(comment) && !LJJIII(comment)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJL(Comment comment) {
        if (comment == null || comment.getVideoPublishProgress() != 100) {
            return false;
        }
        return true;
    }

    public static final String LJJJJZ(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String LJFF(String str) {
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            return Uri.fromFile(new File(str)).toString();
        }
        return str;
    }

    public static final int LJII(Comment comment) {
        String uid;
        if (comment != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            User user = comment.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            return Intrinsics.areEqual(curUserId, uid) ? 1 : 0;
        }
        return 0;
    }

    public static final String LJIIIIZZ(Comment comment) {
        User user;
        String uid;
        if (comment == null || (user = comment.getUser()) == null || (uid = user.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public static final Aweme LJIJJ(Comment comment) {
        CommentVideoStruct commentVideoStruct;
        if (comment != null) {
            Aweme aliasAweme = comment.getAliasAweme();
            if (aliasAweme == null) {
                List<CommentVideoStruct> videoList = comment.getVideoList();
                if (videoList != null && (commentVideoStruct = (CommentVideoStruct) CollectionsKt___CollectionsKt.getOrNull(videoList, 0)) != null) {
                    return commentVideoStruct.getAliasAweme();
                }
                return null;
            }
            return aliasAweme;
        }
        return null;
    }

    public static final int LJJIFFI(Comment comment) {
        String uid;
        if (comment != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            User user = comment.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            return Intrinsics.areEqual(curUserId, uid) ? 1 : 0;
        }
        return 0;
    }

    public static final boolean LJJII(Comment comment) {
        String uid;
        if (comment != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            User user = comment.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            return Intrinsics.areEqual(curUserId, uid);
        }
        return false;
    }

    public static final boolean LJJIII(Comment comment) {
        Aweme aliasAweme;
        if (comment == null || (aliasAweme = comment.getAliasAweme()) == null || aliasAweme.getAwemeType() != 134) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIJZLJL(Comment comment) {
        Aweme aliasAweme;
        if (comment == null || (aliasAweme = comment.getAliasAweme()) == null || aliasAweme.getAwemeType() != 133) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIZI(Comment comment) {
        CommentStruct commentStruct;
        if (comment instanceof CommentStruct) {
            commentStruct = (CommentStruct) comment;
        } else {
            commentStruct = null;
        }
        if (commentStruct == null || commentStruct.getAdType() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIL(Comment comment) {
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        if (comment == null || (imageList = comment.getImageList()) == null || (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0)) == null || !commentImageStruct.isStatic()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIZ(Comment comment) {
        List<CommentImageStruct> imageList;
        if (comment == null || (imageList = comment.getImageList()) == null || imageList.size() <= 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJI(Comment comment) {
        if (comment != null && LJII(comment) == 1 && LJJIJIIJI(comment)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJ(Comment comment) {
        boolean z;
        List<CommentImageStruct> imageList;
        if (comment != null && (imageList = comment.getImageList()) != null && !imageList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LJJJJI(Comment comment) {
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        if (comment == null || (imageList = comment.getImageList()) == null || (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0)) == null || commentImageStruct.getUploadProgress() != 100) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJ(Fragment fragment) {
        if (fragment != null && fragment.isAdded() && !fragment.isDetached() && fragment.getActivity() != null) {
            return true;
        }
        return false;
    }

    public static final int LJJJJLL(int i) {
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, i);
    }

    public static final String LJIIJ(Comment comment) {
        if (comment != null) {
            if (comment.getCommentType() != 2 && comment.getCommentType() != 305) {
                if (comment.getCommentType() == 306) {
                }
            } else if (comment.getReplyToReplyId() != null && Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                return "reply";
            }
            return "reply_to_reply";
        }
        return "original";
    }

    public static final Integer LJIILIIL(Comment comment) {
        Integer tagType;
        if (comment == null) {
            return null;
        }
        CommentQualityTag commentQualityTag = comment.getCommentQualityTag();
        if (commentQualityTag != null && (tagType = commentQualityTag.getTagType()) != null) {
            if (tagType.intValue() != 1) {
                if (tagType != null) {
                    if (tagType.intValue() != 2) {
                        if (tagType.intValue() == 3) {
                            return 2;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public static final Comment LJIILLIIL(Comment comment) {
        String uid;
        User user;
        if (comment != null && (user = comment.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUser().getUid())) {
            return null;
        }
        return comment;
    }

    public static final String LJIIZILJ(Comment comment) {
        String cid;
        if (comment != null) {
            if (StringUtilsKt.isNonNullOrEmpty(comment.getReplyId()) && !Intrinsics.areEqual(comment.getReplyId(), "0")) {
                cid = comment.getReplyId();
            } else {
                cid = comment.getCid();
            }
            if (cid != null) {
                return cid;
            }
        }
        return "";
    }

    public static final String LJIJ(Comment comment) {
        String replyId;
        if (comment != null) {
            if (StringUtilsKt.isNonNullOrEmpty(comment.getReplyToReplyId()) && !Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                replyId = comment.getReplyToReplyId();
            } else {
                if (!StringUtilsKt.isNonNullOrEmpty(comment.getReplyId()) || Intrinsics.areEqual(comment.getReplyId(), "0")) {
                    return "";
                }
                replyId = comment.getReplyId();
            }
            if (replyId != null) {
                return replyId;
            }
        }
        return "";
    }

    public static final boolean LJIJJLI(Comment comment) {
        List<CommentImageStruct> imageList;
        if (comment == null) {
            return false;
        }
        if (comment.getEmoji() == null && (((imageList = comment.getImageList()) == null || imageList.isEmpty()) && !LJJJJIZL(comment) && !LJJI(comment))) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJ(Comment comment) {
        List<TextExtraStruct> textExtra;
        if (comment != null && (textExtra = comment.getTextExtra()) != null) {
            for (Object obj : textExtra) {
                if (((TextExtraStruct) obj).getType() == 16) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJIJIIJIL(Comment comment) {
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        if (comment == null || (imageList = comment.getImageList()) == null || (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0)) == null || (originUrl = commentImageStruct.getOriginUrl()) == null) {
            return false;
        }
        String uri = originUrl.getUri();
        if (uri != null && uri.length() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJ(Aweme aweme) {
        if (CommentFeatureSettingsForHunterOpenCommentPanel.LIZ()) {
            if (aweme.getCreateTime() > 0 && aweme.getCreateTime() < 1540324800) {
                return true;
            }
            return false;
        }
        if (aweme.getCreateTime() < 1540324800) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJIZL(Comment comment) {
        CommentVideoStruct commentVideoStruct;
        CommentVideoStruct commentVideoStruct2;
        Aweme aliasAweme;
        if (comment != null) {
            List<CommentVideoStruct> videoList = comment.getVideoList();
            if (videoList != null && (commentVideoStruct2 = (CommentVideoStruct) CollectionsKt___CollectionsKt.getOrNull(videoList, 0)) != null && (aliasAweme = commentVideoStruct2.getAliasAweme()) != null && aliasAweme.getAwemeType() == 136) {
                return true;
            }
            List<CommentVideoStruct> videoList2 = comment.getVideoList();
            if (videoList2 != null && (commentVideoStruct = (CommentVideoStruct) CollectionsKt___CollectionsKt.getOrNull(videoList2, 0)) != null && commentVideoStruct.getVideoType() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJJJL(Comment comment) {
        Aweme aliasAweme;
        if (LJJJJIZL(comment) || LJJIIJZLJL(comment) || (!LJJIIJ(comment) && comment != null && (aliasAweme = comment.getAliasAweme()) != null && aliasAweme.getVideoReplyStruct() != null)) {
            return true;
        }
        return false;
    }

    public static final List<CommentImageStruct> LJI(List<ImageModel> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (ImageModel imageModel : list) {
            Intrinsics.checkNotNullParameter(imageModel, "<this>");
            CommentImageStruct commentImageStruct = new CommentImageStruct();
            commentImageStruct.setOriginUrl(imageModel);
            commentImageStruct.setCropUrl(imageModel);
            commentImageStruct.setMediumUrl(imageModel);
            commentImageStruct.setThumbUrl(imageModel);
            UrlModel liveVideo = imageModel.getLiveVideo();
            if (liveVideo != null) {
                CommentImageLiveVideoStruct commentImageLiveVideoStruct = new CommentImageLiveVideoStruct();
                commentImageLiveVideoStruct.setUrlList(liveVideo.getUrlList());
                commentImageStruct.setLiveVideo(commentImageLiveVideoStruct);
            }
            String uri = imageModel.getUri();
            if (uri != null && uri.length() != 0) {
                commentImageStruct.setUploadProgress(100);
            } else {
                commentImageStruct.setUploadProgress(0);
            }
            arrayList.add(commentImageStruct);
        }
        return arrayList;
    }

    public static final String LJIIIZ(Comment comment) {
        String replyToReplyId;
        String replyId;
        String replyToReplyId2;
        String replyId2 = null;
        if (comment != null) {
            replyToReplyId = comment.getReplyToReplyId();
        } else {
            replyToReplyId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(replyToReplyId)) {
            if (comment != null) {
                replyToReplyId2 = comment.getReplyToReplyId();
            } else {
                replyToReplyId2 = null;
            }
            if (!Intrinsics.areEqual(replyToReplyId2, "0")) {
                return "reply_to_reply";
            }
        }
        if (comment != null) {
            replyId = comment.getReplyId();
        } else {
            replyId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(replyId)) {
            if (comment != null) {
                replyId2 = comment.getReplyId();
            }
            if (!Intrinsics.areEqual(replyId2, "0")) {
                return "reply";
            }
            return "original";
        }
        return "original";
    }

    public static final String LJIJI(Comment comment) {
        String replyId;
        String cid;
        String replyId2;
        boolean z = false;
        if (comment != null && comment.getCommentType() == 2) {
            z = true;
        }
        if (z) {
            return "reply";
        }
        String cid2 = null;
        if (comment != null) {
            replyId = comment.getReplyId();
        } else {
            replyId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(replyId)) {
            if (comment != null) {
                replyId2 = comment.getReplyId();
            } else {
                replyId2 = null;
            }
            if (!Intrinsics.areEqual(replyId2, "0")) {
                return "reply_to_reply";
            }
        }
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(cid)) {
            if (comment != null) {
                cid2 = comment.getCid();
            }
            if (!Intrinsics.areEqual(cid2, "0")) {
                return "reply";
            }
            return "original";
        }
        return "original";
    }

    public static final Uri LJJ(UrlModel urlModel) {
        String str;
        List<String> urlList;
        boolean z = false;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str = null;
        }
        if (str != null) {
            try {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.com173", "imurturi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#imageUrlToUri : ");
                sb.append(e);
                C1053000dOp.LJFF(StringBuilderCache.release(sb));
                return null;
            }
        }
        if (z) {
            return Uri.fromFile(new File(str));
        }
        return Uri.parse(str);
    }

    public static final boolean LJJIIZ(Aweme aweme) {
        boolean zAreEqual;
        AwemeStatus status;
        AwemeStatus status2;
        AwemeStatus status3;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeStatus status4 = aweme.getStatus();
        if (status4 != null) {
            zAreEqual = Intrinsics.areEqual(status4.isPrivate, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual && (((status = aweme.getStatus()) == null || status.getPrivateStatus() != 1) && (((status2 = aweme.getStatus()) == null || !status2.isDelete()) && ((status3 = aweme.getStatus()) == null || !status3.isSelfSee())))) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIL(Comment comment) {
        List<CommentImageStruct> imageList;
        List<CommentImageStruct> imageList2;
        CommentImageStruct commentImageStruct;
        if (!C1037030cz4.LIZJ()) {
            if (comment != null && (imageList2 = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, 0)) != null && commentImageStruct.getLiveVideo() != null) {
                return true;
            }
            return false;
        }
        if (comment != null && (imageList = comment.getImageList()) != null) {
            Iterator<T> it = imageList.iterator();
            while (it.hasNext()) {
                if (((CommentImageStruct) it.next()).getLiveVideo() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJJJIL(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 225, 229, 305, 306}).contains(Integer.valueOf(comment.getCommentType()));
    }

    public static final boolean LJJJJLI(Comment comment) {
        String text;
        List<TextExtraStruct> textExtra;
        Object next;
        if (comment == null || (text = comment.getText()) == null || (textExtra = comment.getTextExtra()) == null) {
            return false;
        }
        Iterator<T> it = textExtra.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((TextExtraStruct) next).getType() == 16) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TextExtraStruct textExtraStruct = (TextExtraStruct) next;
        if (textExtraStruct == null) {
            return false;
        }
        if (text.length() != textExtraStruct.getEnd() - textExtraStruct.getStart()) {
            return false;
        }
        return true;
    }

    public static final void LJJJLL(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            view.requestLayout();
        }
    }

    public static final void LJJJZ(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            view.requestLayout();
        }
    }

    public static final void LIZIZ(final String str, final EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Observable.create(new ObservableOnSubscribe() { // from class: X.05b9
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Void> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, builder.builder(), "com.ss.android.ugc.aweme.comment.util.CommentExtensionsKt", "com.ss.android.ugc.aweme.comment.util.CommentExtensionsKt$asyncSendMobEvent$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    public static final boolean LJIL(int i, Comment comment) {
        CommentImageStruct commentImageStruct;
        List<CommentImageStruct> imageList = null;
        if (comment != null) {
            imageList = comment.getImageList();
        }
        if (CommentMultiImagesBugfixSettings.LIZ()) {
            if (imageList != null && !imageList.isEmpty() && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, i)) != null && commentImageStruct.getDownloadUrl() != null) {
                return true;
            }
            return false;
        }
        if (imageList != null && !imageList.isEmpty() && imageList.get(0).getDownloadUrl() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJL(int i, Comment comment) {
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        if (C1037030cz4.LIZJ()) {
            if (comment != null && (imageList = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, i)) != null && commentImageStruct.getLiveVideo() != null) {
                return true;
            }
            return false;
        }
        return LJJIJIL(comment);
    }

    public static final boolean LJJIJLIJ(int i, Aweme aweme) {
        ImageUrlStruct imageUrlStruct;
        if (C1037030cz4.LIZJ()) {
            List<ImageUrlStruct> list = aweme.images;
            if (list != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && imageUrlStruct.video != null) {
                return true;
            }
            return false;
        }
        return LJJIJIL(aweme.commentFeedOuterComment);
    }

    public static final String LJIIL(int i, Comment comment) {
        String cid;
        boolean z;
        String cid2;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        List<String> urlList;
        List<CommentImageStruct> imageList2;
        CommentImageStruct commentImageStruct2;
        UrlModel originUrl2;
        List<String> urlList2;
        String str = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        if (cid != null && cid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("comment_");
            if (comment != null && (imageList2 = comment.getImageList()) != null && (commentImageStruct2 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, i)) != null && (originUrl2 = commentImageStruct2.getOriginUrl()) != null && (urlList2 = originUrl2.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0);
            }
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("comment_");
        if (comment != null) {
            cid2 = comment.getCid();
        } else {
            cid2 = null;
        }
        sb2.append(cid2);
        if (comment != null && (imageList = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, i)) != null && (originUrl = commentImageStruct.getOriginUrl()) != null && (urlList = originUrl.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        }
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public static final void LIZ(String str, String str2, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            eventMapBuilder.appendParam(str, str2);
        }
    }

    public static final void LJJJLZIJ(int i, int i2, View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i2;
            }
            view.requestLayout();
        }
    }

    public static final void LJJJJZI(View view, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (num != null) {
                num.intValue();
                marginLayoutParams.width = num.intValue();
            }
            if (num2 != null) {
                num2.intValue();
                marginLayoutParams.height = num2.intValue();
            }
            if (num3 != null) {
                num3.intValue();
                marginLayoutParams.leftMargin = num3.intValue();
                marginLayoutParams.setMarginStart(num3.intValue());
            }
            if (num5 != null) {
                num5.intValue();
                marginLayoutParams.rightMargin = num5.intValue();
                marginLayoutParams.setMarginEnd(num5.intValue());
            }
            if (num4 != null) {
                num4.intValue();
                marginLayoutParams.topMargin = num4.intValue();
            }
            if (num6 != null) {
                num6.intValue();
                marginLayoutParams.bottomMargin = num6.intValue();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
