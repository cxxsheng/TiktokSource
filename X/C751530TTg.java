package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContextV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.ShareContentType;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShareToStoryType;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751530TTg extends AbstractC429590GmA<ShareToStoryModel> {
    public final Function1<ShareToStoryModel, Object> LIZ;
    public final CreationData LIZIZ;

    @Override // X.AbstractC429590GmA
    public final Function1<ShareToStoryModel, Object> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC429590GmA
    public final ShareToStoryModel LIZ(AwemeDraft draft) {
        Integer numValueOf;
        Boolean boolValueOf;
        VideoShareInfoStruct videoShareInfo;
        LayoutVersion layoutVersion;
        LayoutVersion layoutVersion2;
        String customLayout;
        String canvasNewStyleArray;
        ShareContentType shareContentType;
        ShareToStoryType shareToStoryType;
        CanvasInteractContextV2 interactContextV2;
        VideoShareInfoStruct videoShareInfo2;
        String str;
        CanvasFilterParam canvasFilterParam;
        String customLayout2;
        HashMap map;
        CanvasInteractContextV2 interactContextV22;
        VideoShareInfoStruct videoShareInfo3;
        CanvasInteractContextV2 interactContextV23;
        Intrinsics.checkNotNullParameter(draft, "draft");
        CanvasVideoData canvasVideoDataLJIJJ = draft.LJIJJ();
        if (canvasVideoDataLJIJJ != null && Intrinsics.areEqual(CreationReviewerExtKt.LJJIL(this.LIZIZ), "share")) {
            Integer numValueOf2 = null;
            String str2 = null;
            String str3 = null;
            String canvasNewStyleNick = null;
            ShareToStoryModel shareToStoryModel = new ShareToStoryModel(ShareToStoryType.NONE, ShareContentType.VIDEO, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            CanvasExtra extra = canvasVideoDataLJIJJ.getExtra();
            String canvasNewStyleTitle = null;
            if (extra != null) {
                numValueOf2 = Integer.valueOf(extra.getWidth());
            }
            shareToStoryModel.setOriginWidth(numValueOf2);
            CanvasExtra extra2 = canvasVideoDataLJIJJ.getExtra();
            if (extra2 != null) {
                numValueOf = Integer.valueOf(extra2.getHeight());
            } else {
                numValueOf = null;
            }
            shareToStoryModel.setOriginHeight(numValueOf);
            CanvasExtra extra3 = canvasVideoDataLJIJJ.getExtra();
            if (extra3 != null) {
                boolValueOf = Boolean.valueOf(extra3.getEnableInteract());
            } else {
                boolValueOf = Boolean.FALSE;
            }
            shareToStoryModel.setEnableInteract(boolValueOf);
            CanvasExtra extra4 = canvasVideoDataLJIJJ.getExtra();
            if (extra4 != null && (interactContextV23 = extra4.getInteractContextV2()) != null) {
                videoShareInfo = interactContextV23.getVideoShareInfo();
            } else {
                videoShareInfo = null;
            }
            shareToStoryModel.setVideoShareInfoStruct(videoShareInfo);
            try {
                CanvasExtra extra5 = canvasVideoDataLJIJJ.getExtra();
                if (extra5 != null && (interactContextV22 = extra5.getInteractContextV2()) != null && (videoShareInfo3 = interactContextV22.getVideoShareInfo()) != null) {
                    str2 = videoShareInfo3.extra;
                }
                Object objFromJson = GsonUtil.fromJson(str2, (Class<Object>) HashMap.class);
                if ((objFromJson instanceof HashMap) && (map = (HashMap) objFromJson) != null) {
                    str3 = (String) map.get("open_platform_client_key");
                }
                shareToStoryModel.setOpenPlatformKey(str3);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ser3.res3.vi.leg16", "budfdr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            CanvasExtra extra6 = canvasVideoDataLJIJJ.getExtra();
            if (extra6 != null) {
                layoutVersion = extra6.getLayoutVersion();
            } else {
                layoutVersion = null;
            }
            if (layoutVersion == LayoutVersion.CUSTOM_LAYOUT) {
                CanvasExtra extra7 = canvasVideoDataLJIJJ.getExtra();
                if (extra7 != null) {
                    customLayout2 = extra7.getCustomLayout();
                } else {
                    customLayout2 = null;
                }
                shareToStoryModel.setCustomLayout(customLayout2);
            } else {
                CanvasExtra extra8 = canvasVideoDataLJIJJ.getExtra();
                if (extra8 != null) {
                    layoutVersion2 = extra8.getLayoutVersion();
                } else {
                    layoutVersion2 = null;
                }
                if (layoutVersion2 == LayoutVersion.DYNAMIC_LAYOUT) {
                    CanvasExtra extra9 = canvasVideoDataLJIJJ.getExtra();
                    if (extra9 != null) {
                        customLayout = extra9.getCustomLayout();
                    } else {
                        customLayout = null;
                    }
                    shareToStoryModel.setDynamicLayout(customLayout);
                }
            }
            List<CanvasFilterParam> transformInfo = canvasVideoDataLJIJJ.getTransformInfo();
            if (transformInfo != null && (canvasFilterParam = (CanvasFilterParam) CollectionsKt___CollectionsKt.firstOrNull((List) transformInfo)) != null) {
                shareToStoryModel.setAnimPath(canvasFilterParam.getAnimPath());
                shareToStoryModel.setEffectId(canvasFilterParam.getEffectId());
                shareToStoryModel.setAnimationJson(canvasFilterParam.getAnimJsonParam());
                shareToStoryModel.setAnimStartTime(Integer.valueOf(canvasFilterParam.getAnimStartTime()));
                shareToStoryModel.setAnimEndTime(Integer.valueOf(canvasFilterParam.getAnimEndTime()));
                shareToStoryModel.setCanvasParam(new CanvasParam(Float.valueOf(canvasFilterParam.getScaleFactor()), Float.valueOf(canvasFilterParam.getTransX()), Float.valueOf(canvasFilterParam.getTransY()), Float.valueOf(canvasFilterParam.getDegree())));
            }
            CanvasExtra extra10 = canvasVideoDataLJIJJ.getExtra();
            if (extra10 != null) {
                canvasNewStyleArray = extra10.getCanvasNewStyleArray();
            } else {
                canvasNewStyleArray = null;
            }
            shareToStoryModel.setCanvasNewStyleArray(canvasNewStyleArray);
            CanvasExtra extra11 = canvasVideoDataLJIJJ.getExtra();
            if (extra11 != null) {
                canvasNewStyleNick = extra11.getCanvasNewStyleNick();
            }
            shareToStoryModel.setTitle1(canvasNewStyleNick);
            CanvasExtra extra12 = canvasVideoDataLJIJJ.getExtra();
            if (extra12 != null) {
                canvasNewStyleTitle = extra12.getCanvasNewStyleTitle();
            }
            shareToStoryModel.setTitle2(canvasNewStyleTitle);
            CanvasExtra extra13 = canvasVideoDataLJIJJ.getExtra();
            if (extra13 != null && extra13.getSocialExpressType() == 11) {
                shareContentType = ShareContentType.IMAGE;
            } else {
                shareContentType = ShareContentType.VIDEO;
            }
            shareToStoryModel.setShareContentType(shareContentType);
            CanvasExtra extra14 = canvasVideoDataLJIJJ.getExtra();
            if (extra14 != null && (interactContextV2 = extra14.getInteractContextV2()) != null && (videoShareInfo2 = interactContextV2.getVideoShareInfo()) != null && (str = videoShareInfo2.shareFromType) != null && DataTransferHelperKt.toIntSafely(str) == 0) {
                shareToStoryType = ShareToStoryType.FEED_SHARE;
            } else {
                CanvasExtra extra15 = canvasVideoDataLJIJJ.getExtra();
                if (extra15 != null && extra15.getSocialExpressType() == 5) {
                    shareToStoryType = ShareToStoryType.MUSIC_SHARE;
                } else {
                    shareToStoryType = ShareToStoryType.OTHER_SHARE;
                }
            }
            shareToStoryModel.setShareType(shareToStoryType);
            this.LIZIZ.getEditContextModel().setNeedShowChooseMusicScene(Boolean.FALSE);
            return shareToStoryModel;
        }
        return this.LIZIZ.getShareToStoryModel();
    }

    public C751530TTg(CreationData creationData, Function1 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = impl;
        this.LIZIZ = creationData;
    }
}
