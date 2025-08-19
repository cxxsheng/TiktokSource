package Y;

import X.C0R8G;
import X.C1180390giI;
import X.C1339120kqJ;
import X.C1496380ovx;
import X.C1DRD;
import X.C1G59;
import X.C2268221DjV;
import X.C683740Ql7;
import X.C694510R5y;
import X.C695070R8c;
import X.C695600RAd;
import X.C701330RWe;
import X.C703670RcA;
import X.C703680RcB;
import X.C703870RcU;
import X.C703880RcV;
import X.C704140Rcv;
import X.C705740RfV;
import X.InterfaceC685810QoS;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.modeo.IModeoInit;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi.RecordMusicRootComponent;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEARCoreParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS496S0100000_16 implements Function0 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static final Object invoke$11(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((C704140Rcv) aObjectS496S0100000_16.l0).LIZ.T0();
        return null;
    }

    public static final Object invoke$12(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((C703870RcU) aObjectS496S0100000_16.l0).getClass();
        return Boolean.FALSE;
    }

    public static final Object invoke$17(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        return Integer.valueOf(((C703670RcA) aObjectS496S0100000_16.l0).D4.N6);
    }

    public static final Object invoke$23(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((VideoRecordPermissionActivity) aObjectS496S0100000_16.l0).j4();
        return Unit.INSTANCE;
    }

    public static final Object invoke$25(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((C703680RcB) aObjectS496S0100000_16.l0).f2082O.finish();
        return null;
    }

    public static final Object invoke$27(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((C703680RcB) aObjectS496S0100000_16.l0).f2082O.finish();
        return null;
    }

    public static final Object invoke$28(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((VideoRecordPermissionActivity) aObjectS496S0100000_16.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$30(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        DynamicRecordPermissionActivity dynamicRecordPermissionActivity = (DynamicRecordPermissionActivity) aObjectS496S0100000_16.l0;
        dynamicRecordPermissionActivity.v4(dynamicRecordPermissionActivity);
        return Unit.INSTANCE;
    }

    public static final Object invoke$31(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((DynamicRecordPermissionActivity) aObjectS496S0100000_16.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        return ((C703870RcU) aObjectS496S0100000_16.l0).Q.j;
    }

    public static final Object invoke$5(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ((C703870RcU) aObjectS496S0100000_16.l0).f.LJI(Unit.INSTANCE);
        return null;
    }

    public static final Object invoke$1(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS496S0100000_16.l0;
        VideoPublishEditModel mModel = vEVideoPublishEditActivity.r;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        CreativeMonitorExperiment.LJII("content_clean_click", new ALambdaS141S1100000_16("content_clean_click", mModel, 22));
        vEVideoPublishEditActivity.F4(false, false);
        return null;
    }

    public static final Object invoke$10(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703880RcV c703880RcV = (C703880RcV) aObjectS496S0100000_16.l0;
        c703880RcV.getClass();
        c703880RcV.H1(C1496380ovx.LIZ("bpea-camera_tools_enter_background_delayed_release"), false);
        return null;
    }

    public static final Object invoke$13(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        ObjectContainer objectContainer = (ObjectContainer) aObjectS496S0100000_16.l0;
        return C695600RAd.LIZ(objectContainer, C703670RcA.K1(objectContainer).booleanValue());
    }

    public static final Object invoke$14(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703670RcA c703670RcA = (C703670RcA) aObjectS496S0100000_16.l0;
        c703670RcA.getClass();
        C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(c703670RcA.f2082O);
        return null;
    }

    public static final Object invoke$15(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703670RcA c703670RcA = (C703670RcA) aObjectS496S0100000_16.l0;
        c703670RcA.getClass();
        C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(c703670RcA.f2082O);
        return null;
    }

    public static final Object invoke$21(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        VideoRecordPermissionActivity videoRecordPermissionActivity = (VideoRecordPermissionActivity) aObjectS496S0100000_16.l0;
        videoRecordPermissionActivity.getClass();
        VideoRecordPermissionActivity.l4(videoRecordPermissionActivity, videoRecordPermissionActivity.getIntent(), new AObjectS496S0100000_16(videoRecordPermissionActivity, 23), new AObjectS496S0100000_16(videoRecordPermissionActivity, 28));
        return Unit.INSTANCE;
    }

    public static final Object invoke$29(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS496S0100000_16.l0;
        int i = VideoPublishActivity.f12579t;
        videoPublishActivity.getClass();
        videoPublishActivity.s = C1180390giI.LIZIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, videoPublishActivity, videoPublishActivity.getLifecycle());
        return null;
    }

    public static final Object invoke$3(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) ((C695070R8c) aObjectS496S0100000_16.l0).k.LJIILIIL(null, RecordMusicRootComponent.class);
        if (interfaceC685810QoS == null) {
            return null;
        }
        return interfaceC685810QoS.H6();
    }

    public static final Object invoke$6(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703870RcU c703870RcU = (C703870RcU) aObjectS496S0100000_16.l0;
        C694510R5y<Boolean> c694510R5y = c703870RcU.i;
        if (c694510R5y.LIZLLL() != null && !c694510R5y.LIZLLL().booleanValue()) {
            c703870RcU.Ah1(true);
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703880RcV c703880RcV = (C703880RcV) aObjectS496S0100000_16.l0;
        c703880RcV.getClass();
        c703880RcV.H1(C1496380ovx.LIZ("bpea-camera_tools_enter_background_release"), false);
        return null;
    }

    public static final Object invoke$8(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703880RcV c703880RcV = (C703880RcV) aObjectS496S0100000_16.l0;
        c703880RcV.l0().getMediaController().LJ(new AObjectS103S0000000_6(2), c703880RcV.V0);
        c703880RcV.J1();
        return null;
    }

    public static final Object invoke$0(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aObjectS496S0100000_16.l0;
        mvImageChooseAdapter.getClass();
        ImageThumbnailMob.LIZ.getClass();
        if (!ImageThumbnailMob.LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ImageThumbnailMob.LIZLLL;
            Context context = mvImageChooseAdapter.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("相册ui首帧: ");
            sb.append(jCurrentTimeMillis);
            CreativeStyleToastFactory.LIZJ(context, StringBuilderCache.release(sb));
            return null;
        }
        return null;
    }

    public static final Object invoke$16(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703670RcA c703670RcA = (C703670RcA) aObjectS496S0100000_16.l0;
        c703670RcA.getClass();
        ((IModeoInit) ServiceManager.get().getService(IModeoInit.class)).LIZ().observe(c703670RcA, new AObserverS246S0100000_16(c703670RcA, 2));
        ((IModeoInit) ServiceManager.get().getService(IModeoInit.class)).LIZIZ().observe(c703670RcA, new AObserverS246S0100000_16(c703670RcA, 3));
        return null;
    }

    public static final Object invoke$19(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        boolean z;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS496S0100000_16.l0;
        int i = shortVideoContext.P5;
        if (4 != i && 5 != i && 18 != i && 19 != i && 10 != i && 21 != i && ((11 != i || !C701330RWe.LJJJJI(shortVideoContext)) && !C701330RWe.LJJIIJZLJL(shortVideoContext))) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$2(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS496S0100000_16.l0;
        EditorMobHelper.LJ(vEVideoPublishEditActivity.r, "continue_shoot", vEVideoPublishEditActivity.V4(), true);
        VideoPublishEditModel mModel = vEVideoPublishEditActivity.r;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        CreativeMonitorExperiment.LJII("continue_shoot", new ALambdaS141S1100000_16("continue_shoot", mModel, 22));
        vEVideoPublishEditActivity.F4(false, true);
        return null;
    }

    public static final Object invoke$20(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        VideoRecordPermissionActivity videoRecordPermissionActivity = (VideoRecordPermissionActivity) aObjectS496S0100000_16.l0;
        if (!"reality".equals(videoRecordPermissionActivity.h)) {
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = "异常进入旧权限页面，请联系@xumingqiang.1221";
            c1drd.LIZIZ("好的", null);
            CreativeStyleDialogFactory.LIZ(videoRecordPermissionActivity, 4008, c1drd).show();
        }
        return null;
    }

    public static final Object invoke$22(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        IExternalService orNull;
        VideoRecordPermissionActivity videoRecordPermissionActivity = (VideoRecordPermissionActivity) aObjectS496S0100000_16.l0;
        if (videoRecordPermissionActivity.e && (orNull = IExternalService.Companion.getOrNull()) != null) {
            orNull.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("User not login"));
        }
        RuntimeBehaviorManager.LIZLLL("camera_error", "2", "need login");
        videoRecordPermissionActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$24(Y.AObjectS496S0100000_16 r2) {
        /*
            java.lang.Object r2 = r2.l0
            com.bytedance.objectcontainer.ObjectContainer r2 = (com.bytedance.objectcontainer.ObjectContainer) r2
            java.lang.Class<X.0R5w> r1 = X.InterfaceC694490R5w.class
            r0 = 0
            java.lang.Object r0 = r2.LJIILIIL(r0, r1)
            X.0R5w r0 = (X.InterfaceC694490R5w) r0
            r2 = 0
            if (r0 == 0) goto L24
            X.0R5v r0 = r0.mo976getLogicDelegate()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = r0.I()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2a
        L24:
            boolean r0 = X.C692320Qyx.LIZ()
            if (r0 == 0) goto L2b
        L2a:
            r2 = 1
        L2b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS496S0100000_16.invoke$24(Y.AObjectS496S0100000_16):java.lang.Object");
    }

    public static final Object invoke$32(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C0R8G c0r8g = (C0R8G) aObjectS496S0100000_16.l0;
        boolean zLIZJ = FileUtils.LIZJ(c0r8g.LIZJ);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBitmapToLocal isFileExist: ");
        sb.append(zLIZJ);
        sb.append(", localPath: ");
        sb.append(c0r8g.LIZJ);
        C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
        return null;
    }

    public static final Object invoke$9(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        C703870RcU c703870RcU = (C703870RcU) aObjectS496S0100000_16.l0;
        c703870RcU.getClass();
        VEARCoreParam vEARCoreParam = new VEARCoreParam();
        vEARCoreParam.setEnableARCore(c703870RcU.l0().getCameraController().LLJLLIL());
        c703870RcU.l0().getEffectController().setARCoreParam(vEARCoreParam);
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        int i;
        C703670RcA c703670RcA = (C703670RcA) aObjectS496S0100000_16.l0;
        c703670RcA.getClass();
        C705740RfV c705740RfV = new C705740RfV();
        int i2 = 0;
        if (RecordVideoSizeManager.LIZIZ() != 1 && !RecordVideoSizeManager.LIZLLL) {
            i = 0;
        } else {
            i = 1;
        }
        c705740RfV.LIZ(i, "output_size_downgrade");
        if (RecordVideoSizeManager.LIZJ() == 1 || RecordVideoSizeManager.LIZJ) {
            i2 = 1;
        }
        c705740RfV.LIZ(i2, "preview_size_downgrade");
        String shootWay = ((ShortVideoContext) c703670RcA.a.LJII(null, ShortVideoContext.class)).getEditReportModel().getShootWay();
        if (!TextUtils.isEmpty(shootWay)) {
            c705740RfV.LIZIZ(shootWay, "shoot_way");
        }
        return c705740RfV;
    }

    public static final Object invoke$26(AObjectS496S0100000_16 aObjectS496S0100000_16) {
        int i;
        C703680RcB c703680RcB = (C703680RcB) aObjectS496S0100000_16.l0;
        c703680RcB.getClass();
        C705740RfV c705740RfV = new C705740RfV();
        int i2 = 0;
        if (RecordVideoSizeManager.LIZIZ() != 1 && !RecordVideoSizeManager.LIZLLL) {
            i = 0;
        } else {
            i = 1;
        }
        c705740RfV.LIZ(i, "output_size_downgrade");
        if (RecordVideoSizeManager.LIZJ() == 1 || RecordVideoSizeManager.LIZJ) {
            i2 = 1;
        }
        c705740RfV.LIZ(i2, "preview_size_downgrade");
        String shootWay = ((ShortVideoContext) c703680RcB.a.LJII(null, ShortVideoContext.class)).getEditReportModel().getShootWay();
        if (!TextUtils.isEmpty(shootWay)) {
            c705740RfV.LIZIZ(shootWay, "shoot_way");
        }
        return c705740RfV;
    }

    public AObjectS496S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
