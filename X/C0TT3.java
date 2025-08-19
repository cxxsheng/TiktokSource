package X;

import X.C0TTD;
import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleSnackBarType;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleSnackBarFactory;
import com.ss.android.ugc.aweme.social.camera.service.InfiniDraftFlavorService;
import com.ss.android.ugc.aweme.tools.draft.service.DefaultInfiniDraftFlavorService;
import com.ss.android.ugc.aweme.tools.draft.service.GuideToReShootAfterPublish;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.TmpChunJieConfig;
import com.ss.ugc.aweme.creation.ToastTypeAfterPublish;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS53S1000000_2;
import kotlin.jvm.internal.ALambdaS87S1300000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TT3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TT3 {
    public static final C0TT3 LIZ = new C0TT3();
    public static C0TTA LIZIZ;
    public static C0TT5 LIZJ;

    public static void LIZLLL(String str) {
        C1G59.LJII(C0GFS.LIZIZ, "ReShootGuide", str);
    }

    public static C0TT5 LIZIZ(int i, Object obj) {
        InterfaceC744940T3x interfaceC744940T3xD0;
        C426430Gh4.LIZIZ("ReShootGuide", "try getReShootAction");
        if (obj != null && (interfaceC744940T3xD0 = CreationReviewerExtKt.D0(obj)) != null) {
            if (!LIZ(interfaceC744940T3xD0, i)) {
                LIZLLL("[getReShootAction]: fail!");
                return null;
            }
            C426430Gh4.LIZIZ("ReShootGuide", "[getReShootAction]: success!");
            return new C0TT5(interfaceC744940T3xD0, i);
        }
        return null;
    }

    public static boolean LIZ(InterfaceC744940T3x interfaceC744940T3x, int i) {
        ToastTypeAfterPublish toastTypeAfterPublish;
        InfiniDraftFlavorService infiniDraftFlavorServiceLIZJ;
        PublishComposer publish;
        LandingStrategy landingStrategy;
        PublishComposer publish2;
        LandingStrategy landingStrategy2;
        BizData bizData;
        TmpChunJieConfig chunJieConfig;
        if (i != 2) {
            if (i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[checkValid]: unknown IRecordFromType: ");
                sb.append(i);
                sb.append(", not supported yet");
                LIZLLL(StringBuilderCache.release(sb));
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[checkValid]: from save draft, draftSaveFrom: ");
            sb2.append(interfaceC744940T3x.or());
            sb2.append(", isFromShoot: ");
            sb2.append(interfaceC744940T3x.isFromShoot());
            sb2.append(" not supported");
            LIZLLL(StringBuilderCache.release(sb2));
            return false;
        }
        if (interfaceC744940T3x.km()) {
            return false;
        }
        Boolean boolWj = interfaceC744940T3x.Wj();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolWj, bool)) {
            return false;
        }
        Lazy lazy = GuideToReShootAfterPublish.LIZ;
        if (((Number) lazy.getValue()).intValue() != 0 && (C744870T3q.LIZ(interfaceC744940T3x.getPublishModel()) || ((Number) lazy.getValue()).intValue() == 2)) {
            if (interfaceC744940T3x.getCommentVideoModel() != null || interfaceC744940T3x.Hk()) {
                return false;
            }
            if (interfaceC744940T3x.LJIL()) {
                LIZLLL("[checkValid]: isFromCommerce");
                return false;
            }
            if (interfaceC744940T3x.hm()) {
                LIZLLL("[checkValid]: has businessSticker");
                return false;
            }
            if (!interfaceC744940T3x.Fm() && !interfaceC744940T3x.Cm()) {
                Creation creationSr = interfaceC744940T3x.sr();
                if (creationSr != null && (bizData = creationSr.getBizData()) != null && (chunJieConfig = bizData.getChunJieConfig()) != null && Intrinsics.areEqual(chunJieConfig.getDisableToastAfterPublish(), bool)) {
                    return false;
                }
                Creation creationSr2 = interfaceC744940T3x.sr();
                ToastTypeAfterPublish toastTypeAfterPublish2 = null;
                if (creationSr2 != null && (publish2 = creationSr2.getPublish()) != null && (landingStrategy2 = publish2.getLandingStrategy()) != null) {
                    toastTypeAfterPublish = landingStrategy2.getToastTypeAfterPublish();
                } else {
                    toastTypeAfterPublish = null;
                }
                if (toastTypeAfterPublish != ToastTypeAfterPublish.DisableSnackbar) {
                    Creation creationSr3 = interfaceC744940T3x.sr();
                    if (creationSr3 != null && (publish = creationSr3.getPublish()) != null && (landingStrategy = publish.getLandingStrategy()) != null) {
                        toastTypeAfterPublish2 = landingStrategy.getToastTypeAfterPublish();
                    }
                    if (toastTypeAfterPublish2 != ToastTypeAfterPublish.DisableALL) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InfiniDraftFlavorService.class, false);
                        if (serviceFromMap != null) {
                            infiniDraftFlavorServiceLIZJ = (InfiniDraftFlavorService) serviceFromMap;
                        } else {
                            infiniDraftFlavorServiceLIZJ = DefaultInfiniDraftFlavorService.LIZJ();
                        }
                        if (infiniDraftFlavorServiceLIZJ != null) {
                            infiniDraftFlavorServiceLIZJ.LIZIZ();
                        }
                        C426430Gh4.LIZIZ("ReShootGuide", "[checkValid]: pass!");
                        return true;
                    }
                }
                return false;
            }
            LIZLLL("[checkValid]: isDynamicRecorder or isSmartScan");
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[checkValid]: from publish, isStoryOrMoment: ");
        sb3.append(interfaceC744940T3x.getPublishModel().isFromShortCutPublish());
        sb3.append(", not hit exp");
        LIZLLL(StringBuilderCache.release(sb3));
        return false;
    }

    public static C0TTA LIZJ(Activity activity, String str, final String str2, C0TT5 c0tt5, Map map, final C751380TSr c751380TSr) {
        List<String> urlList = null;
        if (activity == null) {
            CreativeMonitorExperiment.LJ("reshoot_snackbar_activity_null");
            return null;
        }
        C0TT6 c0tt6 = new C0TT6();
        c0tt6.LIZ = true;
        c0tt6.LIZLLL = str;
        c0tt6.LJ = "再拍一个";
        c0tt6.LJFF = new ALambdaS87S1300000_18(c0tt5, (C0TT5) activity, (Activity) map, (Map<String, String>) str2, (String) 0);
        c0tt6.LJI = new C0TTD() { // from class: com.ss.android.ugc.aweme.tools.draft.service.DraftReshootHelper$getReShootSnackBar$snackBarConfig$1$2
            @Override // X.C0TTD
            public final void onHide() {
                C0TTD c0ttd = c751380TSr;
                if (c0ttd != null) {
                    c0ttd.onHide();
                }
            }

            @Override // X.C0TTD
            public final void onShow() {
                CreativeMonitorExperiment.LJII("save_draft_notice_show", new ALambdaS53S1000000_2(str2, 6));
                C0TTD c0ttd = c751380TSr;
                if (c0ttd != null) {
                    c0ttd.onShow();
                }
            }
        };
        final C0TTA c0ttaLIZ = CreativeStyleSnackBarFactory.LIZ(activity, c0tt6.LIZ(activity, CreativeStyleSnackBarType.RESHOOT));
        if (c0ttaLIZ == null) {
            return null;
        }
        UrlModel avatarThumb = C2268221DjV.LIZ().getAccountService().getCurUser().getAvatarThumb();
        if (avatarThumb != null) {
            urlList = avatarThumb.getUrlList();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0TTC
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                ImageView imageViewLIZ;
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null && (imageViewLIZ = c0ttaLIZ.LIZ()) != null) {
                    imageViewLIZ.setImageBitmap(bitmap);
                }
            }
        });
        return c0ttaLIZ;
    }
}
