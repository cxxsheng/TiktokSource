package Y;

import X.C0GHI;
import X.C0T98;
import X.C0TCX;
import X.C0TEW;
import X.C0TH7;
import X.C0TIK;
import X.C0TKI;
import X.C0TMS;
import X.C1G59;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C701580RXd;
import X.C746240T8x;
import X.C746350T9i;
import X.C747830TFa;
import X.C749010TJo;
import X.C749400TLb;
import X.C749730TMi;
import X.C759290Tjg;
import X.C769960U2d;
import Y.AObjectS309S0100000_18;
import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.CheckBox;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.services.AVCommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.GoodsPublishModel;
import com.ss.android.ugc.aweme.services.publish.HotSpotTagPublishModel;
import com.ss.android.ugc.aweme.services.publish.LiveRecordChannelPublishModel;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.model.ImShareContactListStruct;
import com.ss.android.ugc.aweme.shortvideo.model.ImShareContactStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishFlashStickerHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareManager;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S1200000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class AObjectS498S0100000_18 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$2(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return Boolean.valueOf(((VideoPublishEditModel) aObjectS498S0100000_18.l0).isMultiVideoEdit());
    }

    public static final Object invoke$3(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return Long.valueOf(((VideoPublishEditModel) aObjectS498S0100000_18.l0).getMultiEditVideoStartTime());
    }

    public static final Object invoke$4(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return Boolean.valueOf(((VideoPublishEditModel) aObjectS498S0100000_18.l0).hasInfoStickers());
    }

    public static final Object invoke$5(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return ((VideoPublishEditModel) aObjectS498S0100000_18.l0).getMediaModelList();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            default:
                return null;
        }
    }

    public static final Object invoke$8(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return ((C769960U2d) aObjectS498S0100000_18.l0).y;
    }

    public static final Object invoke$9(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return ((TitleModule) aObjectS498S0100000_18.l0).LJIILJJIL;
    }

    public static final Object invoke$10(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((C0TH7) aObjectS498S0100000_18.l0).vV();
        return null;
    }

    public static final Object invoke$17(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((C0TH7) aObjectS498S0100000_18.l0).YV();
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS498S0100000_18.l0;
        videoPublishActivity.X3(videoPublishActivity.n);
        return null;
    }

    public static final Object invoke$26(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return ((C0TH7) aObjectS498S0100000_18.l0).wV();
    }

    public static final Object invoke$27(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((C0TH7) aObjectS498S0100000_18.l0).LLLJL();
        return null;
    }

    public static final Object invoke$31(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((C0TH7) aObjectS498S0100000_18.l0).LLLJL();
        return null;
    }

    public static final Object invoke$32(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        return ((C0TH7) aObjectS498S0100000_18.l0).q.LJI();
    }

    public static final Object invoke$34(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((C0TH7) aObjectS498S0100000_18.l0).LLLJL();
        return null;
    }

    public static final Object invoke$35(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((AtomicBoolean) aObjectS498S0100000_18.l0).set(true);
        return null;
    }

    public static final Object invoke$36(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        throw new RuntimeException((Exception) aObjectS498S0100000_18.l0);
    }

    public static final Object invoke$37(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((Exception) aObjectS498S0100000_18.l0).getMessage();
        return null;
    }

    public static final Object invoke$38(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        throw new RuntimeException((Throwable) aObjectS498S0100000_18.l0);
    }

    public static final Object invoke$39(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((Throwable) aObjectS498S0100000_18.l0).getMessage();
        return null;
    }

    public static final Object invoke$6(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((TitleModule) aObjectS498S0100000_18.l0).LJIIIIZZ();
        return null;
    }

    public static final Object invoke$7(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        ((TitleModule) aObjectS498S0100000_18.l0).LJIIIZ();
        return null;
    }

    public static final Object invoke$1(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        boolean z;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS498S0100000_18.l0;
        if (!videoPublishEditModel.isMvThemeVideoType() && !videoPublishEditModel.isSmartMovieType()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$11(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.getClass();
        CreativeMonitorExperiment.LJII("tns_video_push_words_cancel_ck", new AObjectS309S0100000_18(c0th7, 17));
        return null;
    }

    public static final Object invoke$12(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.getClass();
        VideoSyncModel.INSTANCE.setCreationId(c0th7.F.getEditContextModel().getCreationId());
        return null;
    }

    public static final Object invoke$15(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.F.getShareModel().setSyncPlatForms(null);
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        xiguaVideoSyncHelper.getClass();
        XiguaVideoSyncHelper.LJIIIZ(videoPublishEditModel);
        return null;
    }

    public static final Object invoke$16(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.getClass();
        RuntimeBehaviorManager.LIZ("LG");
        c0th7.OV();
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS498S0100000_18.l0;
        int i = VideoPublishActivity.f12579t;
        videoPublishActivity.getWindow().setSoftInputMode(35);
        return Unit.INSTANCE;
    }

    public static final Object invoke$22(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS498S0100000_18.l0;
        int i = VideoPublishActivity.f12579t;
        videoPublishActivity.getClass();
        C2317371Fga.LJJIII.LJLJLLL().LJJIIZI(true);
        videoPublishActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    public static final Object invoke$24(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.KV(c0th7.getString(R.string.__res_0x7f117668), true);
        return null;
    }

    public static final Object invoke$25(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.F.getShareModel().setSyncPlatForms(null);
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        xiguaVideoSyncHelper.getClass();
        XiguaVideoSyncHelper.LJIIIZ(videoPublishEditModel);
        return null;
    }

    public static final Object invoke$28(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.KV(c0th7.getString(R.string.__res_0x7f117668), true);
        return null;
    }

    public static final Object invoke$30(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.getClass();
        CreativeLoginDSLKt.LIZ(new C0T98(c0th7, DraftSaveFrom.CLICK_SAVE));
        return null;
    }

    public static final Object invoke$0(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        boolean z;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS498S0100000_18.l0;
        if (videoPublishEditModel.getEditContextModel().getVideoType() != 7 && videoPublishEditModel.getEditContextModel().getVideoType() != 8 && videoPublishEditModel.getEditContextModel().getVideoType() != 9) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$13(Y.AObjectS498S0100000_18 r4) {
        /*
            java.lang.Object r4 = r4.l0
            X.0TH7 r4 = (X.C0TH7) r4
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r4.F
            if (r1 == 0) goto L2d
            com.ss.android.ugc.aweme.shortvideo.widget.AvDraftPublishView r0 = r4.p
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r1.getEditPermissionModel()
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.shortvideo.widget.AvDraftPublishView r3 = r4.p
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.F
            boolean r0 = r0.isRapidRedPacketVideo()
            r2 = 0
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r4.F
            X.0T5o r0 = X.C0TDB.LJIILIIL(r1)
            boolean r0 = X.C0TDB.LJFF(r1, r0)
            if (r0 != 0) goto L2f
            r0 = 1
        L2a:
            r3.LJFF(r2, r0)
        L2d:
            r0 = 0
            return r0
        L2f:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS498S0100000_18.invoke$13(Y.AObjectS498S0100000_18):java.lang.Object");
    }

    public static final Object invoke$14(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        C0TEW.LIZ(c0th7.getActivity(), new AObjectS498S0100000_18(c0th7, 23), new AObjectS498S0100000_18(c0th7, 24), new AObjectS498S0100000_18(c0th7, 27), new AObjectS498S0100000_18(c0th7, 30));
        return null;
    }

    public static final Object invoke$19(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        final C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.getClass();
        final ExtensionDataRepo extensionDataRepo = (ExtensionDataRepo) ViewModelProviders.of(c0th7).get(ExtensionDataRepo.class);
        extensionDataRepo.getPoiLandingCheck().observe(c0th7, new Observer() { // from class: X.0T9C
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C0TH7 c0th72 = c0th7;
                ExtensionDataRepo extensionDataRepo2 = extensionDataRepo;
                c0th72.getClass();
                if (((Boolean) obj).booleanValue()) {
                    extensionDataRepo2.getPoiLandingCheck().setValue(Boolean.FALSE);
                    c0th72.W.LJIIIIZZ(PoiPublishModel.class, new AObjectS309S0100000_18(c0th72, 26));
                    if (C0TII.LIZLLL(c0th72.F)) {
                        CreativeStyleToastFactory.LIZJ(c0th72.getContext(), c0th72.getString(R.string.__res_0x7f116a66));
                    } else {
                        CreativeStyleToastFactory.LIZJ(c0th72.getContext(), c0th72.getString(R.string.__res_0x7f116a65));
                    }
                }
            }
        });
        return null;
    }

    public static final Object invoke$20(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS498S0100000_18.l0;
        if (C749010TJo.LIZ[videoPublishActivity.n.ordinal()] != 1) {
            videoPublishActivity.c4();
            videoPublishActivity.finish();
            return null;
        }
        C2268221DjV.LIZ().getPoiService().LIZIZ();
        videoPublishActivity.d4();
        return null;
    }

    public static final Object invoke$29(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.F.getPublishSafeModel().setClickSaveDraftBtnTime(Long.valueOf(System.currentTimeMillis()));
        CreativeLoginDSLKt.LIZ(new C0T98(c0th7, DraftSaveFrom.CLICK_SAVE));
        PublishPerfMobHelper publishPerfMobHelper = c0th7.H2;
        if (publishPerfMobHelper != null) {
            publishPerfMobHelper.LIZ("save_draft");
            return null;
        }
        return null;
    }

    public static final Object invoke$23(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        PermissionWrapper first;
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        c0th7.getClass();
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJIILIIL(c0ghi, "TitleSensitivity SensitiveTitleCheck() ");
        if (c0th7.f2283m.getValue() != null && (first = c0th7.f2283m.getValue().getFirst()) != null) {
            TitleSensitivityChecker titleSensitivityCheckerLJII = c0th7.q.LJII(first.getPermission(), C2317371Fga.LJIJI.getCurrentUser().isSecret());
            if (titleSensitivityCheckerLJII == null) {
                c0th7.vV();
                C1G59.LJIILIIL(c0ghi, "TitleSensitivity SensitiveTitleCheck() checker is null");
                return null;
            }
            C1G59.LJIILIIL(c0ghi, "TitleSensitivity SensitiveTitleCheck() goes to sync  data");
            titleSensitivityCheckerLJII.LIZLLL(new AObjectS498S0100000_18(c0th7, 28), new AObjectS498S0100000_18(c0th7, 31), new AObjectS330S0200000_18(c0th7, titleSensitivityCheckerLJII, 5));
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v126, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v132, types: [T, java.lang.String] */
    public static final Object invoke$33(AObjectS498S0100000_18 aObjectS498S0100000_18) {
        List<TextExtraStruct> textExtraStructListWithHashTag;
        String city;
        Integer numValueOf;
        boolean z;
        Boolean boolRV;
        CheckBox checkBox;
        ArrayList<ImShareContactStruct> data;
        ArrayList<ImShareContactStruct> data2;
        C759290Tjg c759290Tjg;
        C0TH7 c0th7 = (C0TH7) aObjectS498S0100000_18.l0;
        C746350T9i.LIZIZ(c0th7.F, c0th7.v);
        C2317371Fga.LJJIII.LJJJJJ().clearCheckPoint();
        c0th7.p2 = true;
        c0th7.L1 = true;
        c0th7.R = SystemClock.uptimeMillis();
        c0th7.nW();
        if (c0th7.F.isDynamicRecorder() || c0th7.F.videoSyncStruct.getVideoSyncPermissionStruct() == null) {
            c0th7.F.getShareModel().setSyncPlatForms(null);
            XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
            VideoPublishEditModel videoPublishEditModel = c0th7.F;
            xiguaVideoSyncHelper.getClass();
            XiguaVideoSyncHelper.LJIIIZ(videoPublishEditModel);
        }
        CreativeMonitorExperiment.LJIIJ("aweme_publish_stay_time", new AObjectS309S0100000_18(c0th7, 8));
        c0th7.q.LJIJ();
        c0th7.F.getPublishModel().setText(c0th7.q.LJI());
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && (c759290Tjg = c0th7.r) != null && !TextUtils.isEmpty(c759290Tjg.LIZJ())) {
            c0th7.F.getPublishModel().setTitle(c0th7.r.LIZJ());
        }
        AVChallenge aVChallenge = C701580RXd.LIZ;
        if (aVChallenge != null) {
            ((C20844016ah) C2317371Fga.LJIILLIIL).LIZLLL(aVChallenge.cid, aVChallenge.challengeName);
        } else if (c0th7.s.h != null && (textExtraStructListWithHashTag = c0th7.v.getTextExtraStructListWithHashTag()) != null && textExtraStructListWithHashTag.size() > 0) {
            ((C20844016ah) C2317371Fga.LJIILLIIL).LIZLLL(textExtraStructListWithHashTag.get(0).getCid(), textExtraStructListWithHashTag.get(0).getHashTagName());
        }
        List<TextExtraStruct> listLJFF = c0th7.q.LJFF();
        if (listLJFF != null) {
            c0th7.F.getPublishModel().setTextExtra(listLJFF);
        } else {
            c0th7.F.getPublishModel().setTextExtra(new ArrayList());
        }
        c0th7.W.LJIIIIZZ(LiveRecordChannelPublishModel.class, new AObjectS309S0100000_18(c0th7, 9));
        VideoPublishEditModel videoPublishEditModel2 = c0th7.F;
        if (videoPublishEditModel2 != null && videoPublishEditModel2.livePublishModel != null && !videoPublishEditModel2.fromDraft() && c0th7.F.livePublishModel.getPublishChannel() == 2) {
            C2268221DjV.LIZ().LJIIZILJ().LJJJJZI(c0th7.F);
        }
        c0th7.W.LJIIIIZZ(GoodsPublishModel.class, new AObjectS309S0100000_18(c0th7, 13));
        c0th7.W.LJIIIIZZ(HotSpotTagPublishModel.class, new AObjectS309S0100000_18(c0th7, 14));
        c0th7.W.LJIIIIZZ(PoiPublishModel.class, new AObjectS309S0100000_18(c0th7, 26));
        if (c0th7.f2283m.getValue() != null) {
            C747830TFa.LIZ(c0th7.f2283m.getValue().getFirst().getPermission());
            c0th7.F.getEditPermissionModel().update(c0th7.f2283m.getValue().getFirst(), c0th7.f2283m.getValue().getSecond());
        }
        if (TextUtils.isEmpty(c0th7.F.mOutputFile)) {
            c0th7.F.mOutputFile = C749730TMi.LIZ(c0th7.F).NR().getPath();
        }
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        VideoPublishEditModel videoPublishEditModel3 = c0th7.F;
        if (currentUser == null) {
            city = "";
        } else {
            city = currentUser.getCity();
        }
        videoPublishEditModel3.city = city;
        c0th7.F.setChallenges(null);
        c0th7.F.getPublishModel().setSaveModel(C749400TLb.LIZ(c0th7.F.getPublishModel().getSaveModel(), 0, false));
        if (c0th7.F.getPublishModel().getSaveModel() != null) {
            boolean zLIZIZ = C0TCX.LIZIZ(c0th7.getContext(), c0th7.F);
            c0th7.F.getPublishModel().getSaveModel().setSaveToAlbum(zLIZIZ);
            c0th7.F.getPublishModel().getSaveModel().setSaveLocal(zLIZIZ);
        }
        XiguaVideoSyncHelper xiguaVideoSyncHelper2 = XiguaVideoSyncHelper.LIZ;
        VideoPublishEditModel videoPublishEditModel4 = c0th7.F;
        xiguaVideoSyncHelper2.getClass();
        if (XiguaVideoSyncHelper.LJI(videoPublishEditModel4)) {
            c0th7.F.getShareModel().setSyncPlatForms(null);
            XiguaVideoSyncHelper.LJIIIZ(c0th7.F);
        }
        AwemePaasTargetUtilsKt.call(new AObjectS309S0100000_18(c0th7, 15));
        IPublishService iPublishService = C2317371Fga.LJIILLIIL;
        String creationId = c0th7.F.getEditContextModel().getCreationId();
        ImShareContactListStruct selectedContactList = c0th7.k.getSelectedContactList();
        iPublishService.getClass();
        PublishImShare publishImShare = PublishImShare.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savePublishShareContact: ");
        sb.append(creationId);
        sb.append(", ");
        if (selectedContactList != null && (data2 = selectedContactList.getData()) != null) {
            numValueOf = Integer.valueOf(data2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i("publish_im_share", StringBuilderCache.release(sb));
        if (creationId != null && creationId.length() != 0 && selectedContactList != null && (data = selectedContactList.getData()) != null && !data.isEmpty()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) PublishImShare.LIZIZ.getValue();
            Intrinsics.checkNotNull(selectedContactList);
            concurrentHashMap.put(creationId, selectedContactList);
        }
        PublishImShareSettingItem publishImShareSettingItem = c0th7.k;
        VideoPublishEditModel model = c0th7.F;
        publishImShareSettingItem.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        if (publishImShareSettingItem.e != 1 && (!publishImShareSettingItem.m973getSelectedContactList().isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        ((Keva) PublishImShareManager.LIZ.getValue()).storeBoolean("ips_last_select_state_by_user", z);
        if (z) {
            List contactList = CollectionsKt___CollectionsKt.toMutableList((Collection) publishImShareSettingItem.m973getSelectedContactList());
            Intrinsics.checkNotNullParameter(contactList, "contactList");
            if (!contactList.isEmpty()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                int size = contactList.size();
                for (int i = 0; i < size; i++) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) objectRef.element);
                    sb2.append(((ImShareContactStruct) contactList.get(i)).getConversationId());
                    objectRef.element = StringBuilderCache.release(sb2);
                    if (i != contactList.size() - 1) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append((String) objectRef.element);
                        sb3.append(',');
                        objectRef.element = StringBuilderCache.release(sb3);
                    }
                }
                CreativeMonitorExperiment.LJII("share_video_to_chat", new ALambdaS491S0200000_18(objectRef, (Ref.ObjectRef<String>) contactList, (List<ImShareContactStruct>) 55));
            }
            for (ImShareContactStruct contact : publishImShareSettingItem.m973getSelectedContactList()) {
                ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(model, 665);
                Intrinsics.checkNotNullParameter(contact, "contact");
                CreativeMonitorExperiment.LJII("share_video_success", new ALambdaS100S1200000_18("video_post_page", (String) contact, (ImShareContactStruct) aLambdaS900S0100000_16, (Function1<? super EventMapBuilder, Unit>) 2));
            }
        }
        if (!AVCommerceMediaServiceImpl.createICommerceMediaServicebyMonsterPlugin(false).isCommerceUser()) {
            boolRV = Boolean.FALSE;
        } else {
            boolRV = c0th7.RV();
        }
        if (boolRV.booleanValue() && (checkBox = c0th7.D) != null) {
            if (checkBox.isChecked()) {
                c0th7.F.getEditMusicModel().setMusicUsageConfirmation(1);
            } else {
                c0th7.F.getEditMusicModel().setMusicUsageConfirmation(2);
            }
        }
        for (Activity activity : ActivityStack.getActivityStack()) {
            Class<?> cls = activity.getClass();
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
            if (cls.equals(MainActivity.class)) {
                break;
            }
        }
        C0TKI.LIZIZ(c0th7.F, AnchorStage.EXIT_PUBLISH, "mix", null);
        PublishFlashStickerHelper publishFlashStickerHelper = PublishFlashStickerHelper.LIZ;
        VideoPublishEditModel data3 = c0th7.F;
        publishFlashStickerHelper.getClass();
        Intrinsics.checkNotNullParameter(data3, "data");
        if (!PublishFlashStickerHelper.LIZJ) {
            PublishFlashStickerHelper.LJI("saveFlashStickersBeforePublish enableFlashStickerBtn false");
        } else {
            AVChallenge aVChallenge2 = PublishFlashStickerHelper.LIZIZ;
            if (aVChallenge2 != null && aVChallenge2.challengeName != null) {
                MainBusinessContext mainBusinessContext = data3.getMainBusinessContext();
                InteractStickerStruct interactStickerStructLJ = PublishFlashStickerHelper.LJ(data3);
                InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
                List listLIZLLL = C0TMS.LIZLLL(mainBusinessContext, interactTrackPage);
                if (listLIZLLL == null) {
                    listLIZLLL = new ArrayList();
                }
                listLIZLLL.add(interactStickerStructLJ);
                String strLJIJI = C0TMS.LJIJI(mainBusinessContext, listLIZLLL, interactTrackPage);
                Intrinsics.checkNotNullExpressionValue(strLJIJI, "updateTracks(...)");
                data3.getEditReportModel().setFlashMobStruct(interactStickerStructLJ);
                data3.setMainBusinessData(strLJIJI);
            }
        }
        PublishFlashStickerHelper.LIZ();
        IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
        String creationId2 = c0th7.F.getEditContextModel().getCreationId();
        String enterFrom = c0th7.F.getEditReportModel().getEnterFrom();
        String shootWay = c0th7.F.getEditReportModel().getShootWay();
        CommerceModel commerceModel = c0th7.F.getCommerceModel();
        VideoPublishEditModel videoPublishEditModel5 = c0th7.F;
        iAVPublishServicePublishService.anchorMonitoringMob(creationId2, enterFrom, shootWay, commerceModel, videoPublishEditModel5.microAppModel, videoPublishEditModel5.getPOIModel(), c0th7.F.getEditReportModel().getNonCommerceAnchor(), "click_publish");
        new C746240T8x(c0th7, c0th7.getActivity(), c0th7.F).realPublish();
        return null;
    }

    public AObjectS498S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS498S0100000_18(C0TH7 c0th7, int i) {
        this.$t = i;
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 19:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case 24:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 26:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 28:
            case 29:
            case 30:
            case 31:
                this.l0 = c0th7;
                break;
            case 18:
            case 20:
            case 21:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            default:
                this.l0 = c0th7;
                break;
        }
    }
}
