package X;

import X.C0LFF;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.handler.to.ShareToDailyHandler$createTransparentPic$1;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import io.reactivex.Single;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1700000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LD6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LD6 implements C0LDA {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C0LDA LIZ;

    @Override // X.C0LDA
    public final Single<Boolean> LIZ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZ(wrap);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LIZIZ(ShareDataWrapService wrap, InterfaceC544500LGz interfaceC544500LGz) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZIZ(wrap, interfaceC544500LGz);
    }

    @Override // X.C0LDA
    public final void LIZJ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ.LIZJ(shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJ(wrap);
    }

    @Override // X.C0LDA
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C0LDA
    public final Single<C543730LEa> LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJI(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJII(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIIIIZZ(shareData);
    }

    @Override // X.C0LDA
    public final void LJIIIZ(int i, VideoComposer videoComposer, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIIIZ(i, videoComposer, wrap);
    }

    @Override // X.C0LDA
    public final void LJIIJJI(Bundle extra, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ.LJIIJJI(extra, shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIL(wrap);
    }

    @Override // X.C0LDA
    public final Single<Boolean> LJIILIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIILIIL(wrap);
    }

    @Override // X.C0LDA
    public final void LJIILJJIL(int i, Creation creation, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIILJJIL(i, creation, wrap);
    }

    @Override // X.C0LDA
    public final C0LG1 LJIILLIIL(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIILLIIL(shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIZILJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIZILJ(wrap);
    }

    @Override // X.C0LDA
    public final boolean LJIIJ() {
        if (this.LIZ.LJIIJ() && C0LEE.LJIIJ().getOpen() == 1) {
            return true;
        }
        return false;
    }

    public C0LD6(C0LDA delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.C0LDA
    public final boolean LJIILL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if (((ArrayList) wrap.LIZIZ.LJIIIIZZ).size() == 1 || (((wrap.LIZIZ.LJFF & 255) == 5 && this.LIZ.LJIILL(wrap)) || ((wrap.LIZIZ.LJFF & 255) == 7 && this.LIZ.LJIILL(wrap)))) {
            return true;
        }
        wrap.LIZIZ.LJJIZ = BrandService.INSTANCE.getString("目前仅支持单个图片/视频数量转发到{social_brand}");
        return false;
    }

    public static List LJIJJLI(C0LFF c0lff) {
        C543710LDy c543710LDy;
        ArrayList<C543650LDs> arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (C0LEE.LJIIJ().getHashtagStickerOpen() == 1 && (c543710LDy = c0lff.LJJJI) != null && (arrayList = c543710LDy.LIZ) != null) {
            Iterator<C543650LDs> it = arrayList.iterator();
            while (it.hasNext()) {
                C543650LDs next = it.next();
                if (next.LIZIZ()) {
                    BasicConfig basicConfig = new BasicConfig(new NormalizedLocation(next.LJFF, next.LJI, next.LIZLLL, next.LJ, null, null, null), new GestureSupport(true, true, true, true, 1, null, null), true, true, "", 0.0f, 0, null, null, null, null);
                    String str = next.LJIIIZ;
                    if (str == null) {
                        str = "";
                    }
                    arrayList2.add(new HashtagStickerConfig(basicConfig, str));
                }
            }
        }
        return arrayList2;
    }

    public static Anchor LJIL(ShareDataWrapService shareDataWrapService) throws JSONException {
        String str;
        String poiId;
        String poiName;
        PoiDetail poiDetail;
        InterfaceC497700JWz interfaceC497700JWzCommerceService = shareDataWrapService.LIZ.commerceService();
        ShareContext shareContextLJII = shareDataWrapService.LIZIZ.LJII();
        if (shareContextLJII != null) {
            str = shareContextLJII.mMicroAppInfo;
        } else {
            str = null;
        }
        CommerceModel commerceModelMicroAppModelConvert2CommerceData = interfaceC497700JWzCommerceService.microAppModelConvert2CommerceData(str);
        if (commerceModelMicroAppModelConvert2CommerceData != null) {
            com.ss.ugc.aweme.commerce.Anchor anchor = commerceModelMicroAppModelConvert2CommerceData.getAnchor();
            if (anchor != null) {
                Anchor anchor2 = new Anchor(-1, null, null, null, null, null, null, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap());
                anchor2.setTitle(anchor.getTitle());
                anchor2.setType(anchor.getType());
                anchor2.setContent(anchor.getContent());
                anchor2.setSource(Integer.valueOf(anchor.getSource()));
                anchor2.setTag(anchor.getTag());
                anchor2.setId(anchor.getId());
                if (anchor.getIcon() != null) {
                    anchor2.setIcon(GsonUtil.toJson(anchor.getIcon()));
                }
                anchor2.setCommerceAnchor(false);
                return anchor2;
            }
        } else {
            PoiDetail poiDetail2 = shareDataWrapService.LIZIZ.LJJIIZ;
            if (poiDetail2 != null) {
                poiId = poiDetail2.getPoiId();
            } else {
                poiId = null;
            }
            if (!TextUtils.isEmpty(poiId)) {
                PoiDetail poiDetail3 = shareDataWrapService.LIZIZ.LJJIIZ;
                if (poiDetail3 != null) {
                    poiName = poiDetail3.getPoiName();
                } else {
                    poiName = null;
                }
                if (!TextUtils.isEmpty(poiName) && (poiDetail = shareDataWrapService.LIZIZ.LJJIIZ) != null) {
                    Anchor anchor3 = new Anchor(-1, null, null, null, null, null, null, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap());
                    anchor3.setType(2);
                    anchor3.setSource(4);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("poi_id", poiDetail.getPoiId());
                        jSONObject.put("poi_name", poiDetail.getPoiName());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.to.sha123", "trbuanc", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZLLL("OpenPlatform_SHARE_ShareToDailyHandler", e);
                    }
                    anchor3.setContent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return anchor3;
                }
            }
        }
        return null;
    }

    public static StoryContentModel LJIJ(C0LFF c0lff, boolean z) {
        int iIntValue;
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (!C0LE3.LIZIZ(c0lff)) {
            return null;
        }
        StoryContentModel storyContentModel = new StoryContentModel(0, null, null, "", "", false);
        Integer num = c0lff.LJJJJZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        storyContentModel.setContentType(iIntValue);
        String str5 = "";
        if (z) {
            C0LDH c0ldh = c0lff.LJIIJ;
            if (c0ldh == null || (str = c0ldh.LIZ) == null) {
                str = "";
            }
        } else {
            C543700LDx c543700LDx = c0lff.LJJJ;
            if (c543700LDx != null) {
                str = c543700LDx.LIZJ;
            } else {
                str = null;
            }
        }
        storyContentModel.setTitle(str);
        C543700LDx c543700LDx2 = c0lff.LJJJ;
        if (c543700LDx2 != null) {
            str2 = c543700LDx2.LIZ;
        } else {
            str2 = null;
        }
        storyContentModel.setSubtitle(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("来自 ");
        ShareContext shareContextLJII = c0lff.LJII();
        if (shareContextLJII != null) {
            str4 = shareContextLJII.mAppName;
        }
        sb.append(str4);
        storyContentModel.setSourceFrom(StringBuilderCache.release(sb));
        ShareContext shareContextLJII2 = c0lff.LJII();
        if (shareContextLJII2 != null && (str3 = shareContextLJII2.mClientKey) != null) {
            str5 = str3;
        }
        storyContentModel.setAppId(str5);
        storyContentModel.setTextMode(z);
        return storyContentModel;
    }

    public final void LJJ(FragmentActivity fragmentActivity, final ShareContext shareContext, final ShareDataWrapService shareDataWrapService, InterfaceC544500LGz interfaceC544500LGz, String str, Function1 function1, final Function1 function12) {
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String string;
        String nickname;
        String strRelease;
        String str3;
        String str4;
        String nickname2;
        String nickname3;
        final ALambdaS0S1700000_12 aLambdaS0S1700000_12 = new ALambdaS0S1700000_12(shareDataWrapService, (ShareDataWrapService) fragmentActivity, (FragmentActivity) shareContext, (BaseShareContext) this, (C0LD6) function12, (Function1<? super C0LFF, Unit>) interfaceC544500LGz, (InterfaceC544500LGz) str, (String) function1, (Function1<? super C0LFF, Unit>) 2);
        C0LFF c0lff = shareDataWrapService.LIZIZ;
        String str5 = "";
        if ((c0lff.LJFF & 255) == 5) {
            Aweme aweme = c0lff.LJJJLIIL;
            if (aweme == null) {
                c0lff.LJJIL = 20002;
                c0lff.LJJIZ = "fetch video fail";
                function12.invoke(c0lff);
                return;
            }
            String nickname4 = null;
            ShareVideoToStoryModel shareVideoToStoryModel = new ShareVideoToStoryModel(new ArrayList(), new ArrayList(), "", "", "", "", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, new LinkedHashMap(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList());
            Video video = aweme.getVideo();
            if (video != null) {
                numValueOf = Integer.valueOf(video.getWidth());
            } else {
                numValueOf = null;
            }
            shareVideoToStoryModel.setWidth(C0G0D.LJI(numValueOf));
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                numValueOf2 = Integer.valueOf(video2.getHeight());
            } else {
                numValueOf2 = null;
            }
            shareVideoToStoryModel.setHeight(C0G0D.LJI(numValueOf2));
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            shareVideoToStoryModel.setShareFromKey(aid);
            shareVideoToStoryModel.setShareFromType("15");
            Video video3 = aweme.getVideo();
            if (video3 != null) {
                numValueOf3 = Integer.valueOf(video3.getDuration());
            } else {
                numValueOf3 = null;
            }
            shareVideoToStoryModel.setDuration(C0G0D.LJI(numValueOf3));
            Music music = aweme.getMusic();
            if (music != null) {
                string = Long.valueOf(music.getId()).toString();
            } else {
                string = null;
            }
            shareVideoToStoryModel.setMusicId(string);
            User author = aweme.getAuthor();
            if (author != null && (nickname3 = author.getNickname()) != null) {
                str5 = nickname3;
            }
            shareVideoToStoryModel.setRelatedReviewContent(str5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            shareVideoToStoryModel.setTitle1(StringBuilderCache.release(sb));
            shareVideoToStoryModel.setTitle2(aweme.getDesc());
            shareVideoToStoryModel.setExtraInfo(new HashMap());
            shareVideoToStoryModel.getExtraInfo().put("secAuthorUid", aweme.getSecAuthorUid());
            shareVideoToStoryModel.getExtraInfo().put("authorUid", aweme.getAuthorUid());
            shareVideoToStoryModel.getExtraInfo().put("creativeTime", String.valueOf(aweme.getCreateTime()));
            Map<String, String> extraInfo = shareVideoToStoryModel.getExtraInfo();
            User author3 = aweme.getAuthor();
            if (author3 != null && (nickname2 = author3.getNickname()) != null && StringUtilsKt.isNonNullOrEmpty(nickname2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                User author4 = aweme.getAuthor();
                if (author4 != null) {
                    nickname4 = author4.getNickname();
                }
                sb2.append(nickname4);
                sb2.append(" 的作品");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "作者不详";
            }
            extraInfo.put("jumpTitle", strRelease);
            Map<String, String> extraInfo2 = shareVideoToStoryModel.getExtraInfo();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("aweme://aweme/detail/?id=");
            sb3.append(aweme.getAid());
            extraInfo2.put("jumpUrl", StringBuilderCache.release(sb3));
            if (MemoriesAweme.Companion.isSubStory(aweme)) {
                shareVideoToStoryModel.setEnterFrom("flashback");
            }
            C0LFG c0lfg = shareDataWrapService.LIZIZ.LJJJIL;
            if (c0lfg != null && (str3 = c0lfg.LIZ) != null && str3.length() > 0 && C0LEE.LJIIJ().getVideoIdUseBgMusic() == 1) {
                shareVideoToStoryModel.setMusic(new com.ss.ugc.aweme.music.Music(MusicConfigStrategy.NoneMusic, null, null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT));
                com.ss.ugc.aweme.music.Music music2 = shareVideoToStoryModel.getMusic();
                if (music2 != null) {
                    music2.setStrategy(MusicConfigStrategy.Specify);
                }
                com.ss.ugc.aweme.music.Music music3 = shareVideoToStoryModel.getMusic();
                if (music3 != null) {
                    C0LFG c0lfg2 = shareDataWrapService.LIZIZ.LJJJIL;
                    if (c0lfg2 != null) {
                        str4 = c0lfg2.LIZ;
                    } else {
                        str4 = null;
                    }
                    music3.setMusicId(str4);
                }
                com.ss.ugc.aweme.music.Music music4 = shareVideoToStoryModel.getMusic();
                if (music4 != null) {
                    music4.setShowMusicCapsule(Boolean.TRUE);
                }
            }
            StoryContentModel storyContentModelLJIJ = LJIJ(shareDataWrapService.LIZIZ, false);
            if (storyContentModelLJIJ != null) {
                shareVideoToStoryModel.setContentModel(storyContentModelLJIJ);
            }
            aLambdaS0S1700000_12.invoke(shareVideoToStoryModel);
            return;
        }
        C0LF9 c0lf9 = (C0LF9) CollectionsKt___CollectionsKt.getOrNull(c0lff.LJ(), 0);
        if (c0lf9 != null && (str2 = c0lf9.LIZJ) != null) {
            str5 = str2;
        }
        final String str6 = str5;
        shareDataWrapService.LIZ.abilityService().infoService().videoInfo(str5, true, new IAVInfoService.IGetInfoCallback<int[]>() { // from class: X.0LCX
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.IGetInfoCallback
            public final void finish(int[] iArr) {
                float fIntValue;
                float fIntValue2;
                float fIntValue3;
                float fIntValue4;
                String title;
                String str7;
                String str8;
                String str9;
                int[] iArr2 = iArr;
                if (iArr2 == null) {
                    C0LFF c0lff2 = shareDataWrapService.LIZIZ;
                    c0lff2.LJJIL = 20023;
                    function12.invoke(c0lff2);
                    ALog.e("OpenPlatform_SHARE_ShareToDailyHandler", "get video info fail");
                    return;
                }
                ShareVideoToStoryModel shareVideoToStoryModel2 = new ShareVideoToStoryModel(new ArrayList(), new ArrayList(), "", "", "", "", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, new LinkedHashMap(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList());
                String string2 = str6;
                BaseShareContext baseShareContext = shareContext;
                ShareDataWrapService shareDataWrapService2 = shareDataWrapService;
                C0LD6 c0ld6 = this;
                shareVideoToStoryModel2.setVideoUrlList(CollectionsKt__CollectionsKt.mutableListOf(string2));
                if (StringsKt__StringsKt.isBlank(string2)) {
                    string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                }
                shareVideoToStoryModel2.setShareFromKey(string2);
                String str10 = baseShareContext.mAppName;
                String str11 = "";
                if (str10 == null) {
                    str10 = "";
                }
                shareVideoToStoryModel2.setTitle1(str10);
                C543700LDx c543700LDx = shareDataWrapService2.LIZIZ.LJJJ;
                if (c543700LDx != null && (str9 = c543700LDx.LIZIZ) != null) {
                    str11 = str9;
                }
                shareVideoToStoryModel2.setTitle2(str11);
                Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr2, 0);
                float fIntValue5 = 0.0f;
                if (orNull != null) {
                    fIntValue = orNull.intValue();
                } else {
                    fIntValue = 0.0f;
                }
                shareVideoToStoryModel2.setWidth(fIntValue);
                Integer orNull2 = ArraysKt___ArraysKt.getOrNull(iArr2, 1);
                if (orNull2 != null) {
                    fIntValue2 = orNull2.intValue();
                } else {
                    fIntValue2 = 0.0f;
                }
                shareVideoToStoryModel2.setHeight(fIntValue2);
                Integer orNull3 = ArraysKt___ArraysKt.getOrNull(iArr2, 4);
                if (orNull3 != null) {
                    fIntValue3 = orNull3.intValue();
                } else {
                    fIntValue3 = 0.0f;
                }
                shareVideoToStoryModel2.setBitrate(fIntValue3);
                Integer orNull4 = ArraysKt___ArraysKt.getOrNull(iArr2, 5);
                if (orNull4 != null) {
                    fIntValue4 = orNull4.intValue();
                } else {
                    fIntValue4 = 0.0f;
                }
                shareVideoToStoryModel2.setFps(fIntValue4);
                Integer orNull5 = ArraysKt___ArraysKt.getOrNull(iArr2, 3);
                if (orNull5 != null) {
                    fIntValue5 = orNull5.intValue();
                }
                shareVideoToStoryModel2.setDuration(fIntValue5);
                HashMap map = new HashMap();
                C0LE3.LIZ(shareDataWrapService2, baseShareContext, map);
                shareVideoToStoryModel2.setExtraInfo(map);
                C0LFG c0lfg3 = shareDataWrapService2.LIZIZ.LJJJIL;
                if (c0lfg3 != null && (str7 = c0lfg3.LIZ) != null && str7.length() > 0) {
                    shareVideoToStoryModel2.setMusic(new com.ss.ugc.aweme.music.Music(MusicConfigStrategy.NoneMusic, null, null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT));
                    com.ss.ugc.aweme.music.Music music5 = shareVideoToStoryModel2.getMusic();
                    if (music5 != null) {
                        music5.setStrategy(MusicConfigStrategy.Specify);
                    }
                    com.ss.ugc.aweme.music.Music music6 = shareVideoToStoryModel2.getMusic();
                    if (music6 != null) {
                        C0LFG c0lfg4 = shareDataWrapService2.LIZIZ.LJJJIL;
                        if (c0lfg4 != null) {
                            str8 = c0lfg4.LIZ;
                        } else {
                            str8 = null;
                        }
                        music6.setMusicId(str8);
                    }
                    com.ss.ugc.aweme.music.Music music7 = shareVideoToStoryModel2.getMusic();
                    if (music7 != null) {
                        music7.setShowMusicCapsule(Boolean.TRUE);
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ShareStoryDynamicLayout. video share. isUseNewStyle = ");
                sb4.append(C0LE3.LIZIZ(shareDataWrapService2.LIZIZ));
                ALog.i("OpenPlatform_SHARE_ShareToDailyHandler", StringBuilderCache.release(sb4));
                C0LFF c0lff3 = shareDataWrapService2.LIZIZ;
                c0ld6.getClass();
                StoryContentModel storyContentModelLJIJ2 = C0LD6.LJIJ(c0lff3, false);
                if (storyContentModelLJIJ2 != null) {
                    shareVideoToStoryModel2.setContentModel(storyContentModelLJIJ2);
                }
                StoryContentModel contentModel = shareVideoToStoryModel2.getContentModel();
                if (contentModel != null && (((title = contentModel.getTitle()) == null || StringsKt__StringsKt.isBlank(title)) && StringsKt__StringsKt.isBlank(str6))) {
                    C0LFF c0lff4 = shareDataWrapService.LIZIZ;
                    c0lff4.LJJIL = 20010;
                    c0lff4.LJJIZ = "parameters invalid";
                    function12.invoke(c0lff4);
                    return;
                }
                String str12 = shareDataWrapService.LIZIZ.LJJJJL;
                if (str12 == null || str12.length() == 0) {
                    final ShareDataWrapService shareDataWrapService3 = shareDataWrapService;
                    if (shareDataWrapService3.LIZIZ.LJJJJLI == 0) {
                        C0LD6 c0ld62 = this;
                        final String str13 = str6;
                        final ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(shareVideoToStoryModel2, (ShareVideoToStoryModel) aLambdaS0S1700000_12, (Function1<? super ShareVideoToStoryModel, Unit>) 222);
                        c0ld62.getClass();
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0LCY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IAVVeSdkService iAVVeSdkServiceVeSdkService = shareDataWrapService3.LIZ.abilityService().veSdkService();
                                String str14 = str13;
                                int[] intArray = ArraysKt___ArraysKt.toIntArray(new Integer[]{0});
                                final ShareDataWrapService shareDataWrapService4 = shareDataWrapService3;
                                final Function1<String, Unit> function13 = aLambdaS485S0200000_12;
                                iAVVeSdkServiceVeSdkService.getVideoFrames(str14, intArray, 256, 256, false, new IAVInfoService.VEFrameAvailableListener() { // from class: X.0LCZ
                                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.VEFrameAvailableListener
                                    public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                                        if (byteBuffer != null) {
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                                            final String strValueOf = String.valueOf(System.currentTimeMillis());
                                            BitmapUtils.saveBitmapToSD(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (String) shareDataWrapService4.LJ.getValue(), strValueOf);
                                            final ShareDataWrapService shareDataWrapService5 = shareDataWrapService4;
                                            final Function1<String, Unit> function14 = function13;
                                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LCa
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String string3;
                                                    try {
                                                        string3 = new File((String) shareDataWrapService5.LJ.getValue(), strValueOf).toURI().toString();
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.to.ShareToDailyHandler$extractCoverImage$1$1$processFrame$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                        string3 = null;
                                                    }
                                                    function14.invoke(string3);
                                                }
                                            });
                                            return true;
                                        }
                                        final Function1<String, Unit> function15 = function13;
                                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.01cs
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                function15.invoke(null);
                                            }
                                        });
                                        return true;
                                    }
                                });
                            }
                        });
                        return;
                    }
                }
                aLambdaS0S1700000_12.invoke(shareVideoToStoryModel2);
            }
        });
    }

    @Override // X.C0LDA
    public final void LIZLLL(final FragmentActivity activity, final ShareDataWrapService wrap, final ShareContext shareModel, final String creationId, final AsyncAVService service, final InterfaceC544500LGz interfaceC544500LGz, final Function1 next, final Function1 failedCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        if (C0LEE.LJIIJ().getFilterBusinessAccount() == 1 && (AccountProxyService.userService().isBusinessAccount() || AccountProxyService.userService().getCurUser().isBusinessAccount())) {
            C0LFF c0lff = wrap.LIZIZ;
            c0lff.LJJIL = 21003;
            c0lff.LJJIZ = BrandService.INSTANCE.getString("B号不支持转发到{social_brand}");
            failedCallback.invoke(wrap.LIZIZ);
            return;
        }
        C0LFF c0lff2 = wrap.LIZIZ;
        int i = c0lff2.LJFF & 255;
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 7) {
                        c0lff2.LJJIL = 20002;
                        c0lff2.LJJIZ = "无效的类型";
                        failedCallback.invoke(c0lff2);
                        return;
                    }
                    if (C0LE3.LIZIZ(c0lff2)) {
                        Function1<File, Unit> function1 = new Function1<File, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.to.ShareToDailyHandler$doShare$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(File file) {
                                File file2 = file;
                                if (file2 == null) {
                                    C0LFF c0lff3 = wrap.LIZIZ;
                                    c0lff3.LJJIL = 20042;
                                    c0lff3.LJJIZ = "capability unavailable";
                                    failedCallback.invoke(c0lff3);
                                } else {
                                    this.LJIJI(activity, wrap, shareModel, creationId, interfaceC544500LGz, next, failedCallback, true, file2.getAbsolutePath());
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()).getPath());
                        sb.append("/picture/memory_cache");
                        sb.append(File.separator);
                        sb.append("share_text_place_holder.png");
                        File file = new File(StringBuilderCache.release(sb));
                        if (!file.exists()) {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ShareToDailyHandler$createTransparentPic$1(50, 50, file, function1, null), 2, null);
                            return;
                        } else {
                            function1.invoke(file);
                            return;
                        }
                    }
                    C0LFF c0lff3 = wrap.LIZIZ;
                    c0lff3.LJJIL = 20025;
                    c0lff3.LJJIZ = "capability unavailable";
                    failedCallback.invoke(c0lff3);
                    return;
                }
                Aweme aweme = c0lff2.LJJJLIIL;
                if (aweme == null) {
                    c0lff2.LJJIL = 20002;
                    c0lff2.LJJIZ = "fetch video fail";
                    failedCallback.invoke(c0lff2);
                    return;
                } else if (aweme.isMultiImage()) {
                    LJIJI(activity, wrap, shareModel, creationId, interfaceC544500LGz, next, failedCallback, false, null);
                    return;
                } else {
                    LJJ(activity, shareModel, wrap, interfaceC544500LGz, creationId, next, failedCallback);
                    return;
                }
            }
            LJJ(activity, shareModel, wrap, interfaceC544500LGz, creationId, next, failedCallback);
            return;
        }
        LJIJI(activity, wrap, shareModel, creationId, interfaceC544500LGz, next, failedCallback, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0420 A[PHI: r8
      0x0420: PHI (r8v44 com.ss.ugc.aweme.ImageUrlStruct) = (r8v43 com.ss.ugc.aweme.ImageUrlStruct), (r8v50 com.ss.ugc.aweme.ImageUrlStruct) binds: [B:146:0x041f, B:83:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0357  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(androidx.fragment.app.FragmentActivity r80, final com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r81, com.ss.android.ugc.aweme.common.BaseShareContext r82, java.lang.String r83, X.InterfaceC544500LGz r84, kotlin.jvm.functions.Function1 r85, final kotlin.jvm.functions.Function1 r86, boolean r87, java.lang.String r88) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LD6.LJIJI(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService, com.ss.android.ugc.aweme.common.BaseShareContext, java.lang.String, X.0LGz, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, java.lang.String):void");
    }
}
