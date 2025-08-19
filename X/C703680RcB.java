package X;

import Y.ACallableS403S0100000_16;
import Y.AObjectS0S0000100_16;
import Y.AObjectS0S0002000_16;
import Y.AObjectS0S0121001_15;
import Y.AObjectS106S0000000_11;
import Y.AObjectS110S0000000_16;
import Y.AObjectS18S0000000_9;
import Y.AObjectS1S0000001_11;
import Y.AObjectS22S1000000_11;
import Y.AObjectS25S0000000_16;
import Y.AObjectS286S0100000_16;
import Y.AObjectS2S0000001_16;
import Y.AObjectS2S0101001_16;
import Y.AObjectS307S0100000_16;
import Y.AObjectS350S0200000_16;
import Y.AObjectS47S0000000_44;
import Y.AObjectS496S0100000_16;
import Y.AObjectS514S0100000_35;
import Y.AObjectS5S1001000_11;
import Y.AObjectS824S0100000_16;
import Y.ARunnableS352S0100000_16;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.opengl.EGLContext;
import android.os.Build;
import android.os.Looper;
import android.text.format.Formatter;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Consumer;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.camera.CameraTypeUtils;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.editframe.InfiniRecordManualRecycleFakeFrame;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.ToolOptimizeRestEffectETData;
import com.ss.android.ugc.aweme.setting.CameraFpsMax;
import com.ss.android.ugc.aweme.setting.CameraFpsMin;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnableARCore;
import com.ss.android.ugc.aweme.setting.EnableSATCamera;
import com.ss.android.ugc.aweme.setting.ToolRecordDownFps;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.CameraVerificationRealRun;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.config.UserInitCameraFacing;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.record.OpenCameraStage;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.StickerRecordComponentOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordStatus;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraFirstFramePerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EnableRecordVBoost;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0RcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703680RcB extends C703880RcV<C0RBK> implements C0RBK {
    public final MutableLiveData<Boolean> A4;
    public final C694510R5y<Unit> B4;
    public final MutableLiveData<Unit> C4;
    public Surface D4;
    public C0RBJ n4;
    public final C692300Qyv<Boolean> o4;
    public long p4;
    public final String q4;
    public VESize r4;
    public boolean s4;
    public boolean t4;
    public Float u4;
    public boolean v4;
    public boolean w4;
    public boolean x4;
    public final C694510R5y<Unit> y4;
    public final C694510R5y<Boolean> z4;

    @Override // X.C703870RcU
    public final void A1() {
    }

    @Override // X.C703870RcU
    public final void V0() {
    }

    @Override // X.C703870RcU
    public final void W0() {
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C703870RcU
    public final void o1(int i, File file) {
    }

    @Override // X.C703870RcU
    public final C0R1H t0() {
        return this;
    }

    @Override // X.C703870RcU, X.C0R1H
    public final ICaptureSessionProtoService l0() {
        return this.v2;
    }

    @Override // X.C703880RcV, com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
    }

    @Override // X.C703870RcU
    public final void i1() {
        C697720RIh.LIZIZ(1, "extracting_frame");
    }

    @Override // X.C703870RcU
    public final boolean Z0() {
        CreativePermissionManager.LJJIIJ();
        return CreativePermissionManager.LJ(1, this.f2082O);
    }

    @Override // X.C703870RcU
    public final void h1() {
        C697720RIh.LIZ(1, "extracting_frame", "extract_shot");
    }

    @Override // X.C703880RcV, com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.p4 = System.currentTimeMillis();
    }

    @Override // X.C703870RcU
    public final void w1() {
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "resetAllPlayStatus() called");
        super.w1();
        C0RXV.LIZLLL();
    }

    @Override // X.C703870RcU
    public final void x0() {
        MutableLiveData<Unit> mutableLiveData = this.C4;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.C703870RcU
    public final void B0() {
        CameraVBoost.LIZIZ();
        if (!FixCameraPerformanceStatistic.LIZ()) {
            AVPerformance.a.end("av_video_record_change_camera", "changeCamera#onFirstFrame");
        }
    }

    @Override // X.C703880RcV, X.C703870RcU
    public final void U0() throws Exception {
        super.U0();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#inflateCameraViewEnd");
        }
    }

    @Override // X.C703870RcU
    public final void d1() {
        RuntimeBehaviorManager runtimeBehaviorManager = RuntimeBehaviorManager.LIZ;
        runtimeBehaviorManager.getClass();
        if (RuntimeBehaviorManager.LIZLLL) {
            runtimeBehaviorManager.getClass();
            RuntimeBehaviorManager.LIZLLL = false;
            RuntimeBehaviorManager.LJIIIIZZ("camera_success");
        }
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        VESDK.enableRefactorRecorder(false);
        VESDK.enableAudioCapture(false);
        TimonTransmit.android_view_View_removeCallbacks(this.P.getCkCameraViewLikeFunction().getView(), this.n4);
        RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_DESTROY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0RBJ, java.lang.Runnable] */
    @Override // X.C703880RcV, X.C703870RcU
    public final void T0() {
        this.v2.getCameraController().LLJJJ(new C0QQL(this.p4, System.currentTimeMillis()));
        final CameraVerificationRealRun cameraVerificationRealRun = new CameraVerificationRealRun();
        final ICameraController cameraController = this.v2.getCameraController();
        C0RAV ckCameraViewLikeFunction = this.P.getCkCameraViewLikeFunction();
        ?? r0 = new Runnable(cameraController, cameraVerificationRealRun) { // from class: X.0RBJ
            public CallbackRunnable _d_p;
            public final ICameraController a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getCameraState() != 0) {
                    this.b.run();
                }
            }

            {
                this.a = cameraController;
                this.b = cameraVerificationRealRun;
            }
        };
        this.n4 = r0;
        ckCameraViewLikeFunction.LIZ(r0);
        C502120Jfr.LIZ();
        super.T0();
        if (this.A4 != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                this.A4.setValue(Boolean.FALSE);
            } else {
                this.A4.postValue(Boolean.FALSE);
            }
        }
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.v2.getRecordCallbackRegistry().registerExternalOnInfoCallback(new AObjectS824S0100000_16(this, 5));
        this.v2.getCameraController().LLJLILLLLZIIL(new AObjectS824S0100000_16(this, 4));
        if (!C699960RQx.LIZIZ) {
            RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_CREATE);
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) this.a.LJII(null, ShortVideoContext.class);
        this.g.observe(this, new AObjectS350S0200000_16(shortVideoContext, this, 37));
        this.c.observe(this, new AObjectS286S0100000_16(this, 303));
        this.K.observe(this, new AObjectS286S0100000_16(shortVideoContext, 304));
        this.G.observe(this, new AObjectS286S0100000_16(shortVideoContext, 305));
        this.v2.getRecordCallbackRegistry().LJIIIIZZ(new InterfaceC688790QtG() { // from class: X.0RBI
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                this.LIZ.v2.getRecordCallbackRegistry().LJII(this);
            }
        });
    }

    @Override // X.C703880RcV, X.C703870RcU, com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step(CameraFirstFramePerformanceMonitor.a, "mobRecordUIFirstFrame");
        }
        TimonTransmit.android_view_View_removeCallbacks(this.P.getCkCameraViewLikeFunction().getView(), this.n4);
        if (!C699960RQx.LIZIZ) {
            RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_RESUME);
        }
        if (!this.s4) {
            this.v2.getCameraController().LLJIJIL();
        }
        if (this.s4) {
            this.s4 = false;
        }
        if (((Boolean) ToolOptimizeRestEffectETData.LIZ.getValue()).booleanValue()) {
            Single.fromCallable(new ACallableS403S0100000_16(this, 15)).subscribeOn(Schedulers.io()).subscribe();
        } else {
            this.v2.getEffectController().LJJJJJL();
        }
        this.v2.getCameraController().resetCameraFrameTime();
        this.v2.getCameraController().getAvgExpTime(true);
    }

    @Override // X.C0RBK
    public final void z3() {
        boolean zIsInMultiWindowMode;
        int i = Build.VERSION.SDK_INT;
        int rotation = 0;
        if (i >= 24) {
            zIsInMultiWindowMode = this.f2082O.isInMultiWindowMode();
            if (zIsInMultiWindowMode) {
                rotation = i >= 30 ? this.f2082O.getDisplay().getRotation() : this.f2082O.getWindowManager().getDefaultDisplay().getRotation();
            }
        } else {
            zIsInMultiWindowMode = false;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDeviceRotation: isInMultiWindowMode: ");
        sb.append(zIsInMultiWindowMode);
        sb.append(", rotation: ");
        sb.append(rotation);
        C1G59.LJIILJJIL(c1339120kqJ, "CameraLogicComponent", StringBuilderCache.release(sb));
        if (rotation >= 0 && rotation < 4) {
            this.v2.getCameraController().LJFF(rotation * 90);
        }
    }

    @Override // X.C703870RcU, X.C0R1H
    public final boolean f11(ScaleGestureDetector scaleGestureDetector) {
        CameraVBoost.LIZ();
        this.w4 = true;
        return super.f11(scaleGestureDetector);
    }

    @Override // X.C703870RcU
    public final void g1(long j) {
        CreativeMonitorExperiment.LJII("tool_performance_record_fetch_frames", new AObjectS0S0000100_16(j, 1));
    }

    @Override // X.C703870RcU
    public final void A0(int i) {
        super.A0(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.x4 = z;
        CreativeMonitorExperiment.LJIIJ("aweme_open_camera_error_rate", new AObjectS106S0000000_11(3));
        AVPerformance.a.step("av_video_record_change_camera", "changeCamera#onOpenSuccess");
    }

    @Override // X.C703880RcV, X.C703870RcU
    public final void Q0(Surface surface) {
        CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS307S0100000_16(this, 16));
        C502120Jfr.LIZIZ();
        super.Q0(surface);
    }

    @Override // X.C703870RcU
    public final void s0(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#startPreviewAsync");
        }
        aRunnableS352S0100000_16.run();
    }

    @Override // X.C703870RcU
    public final void t1(Cert cert) {
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new AObjectS110S0000000_16(13));
        new AObjectS18S0000000_9(2);
        super.t1(cert);
    }

    @Override // X.C703870RcU
    public final void n1(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNativeInitCallBack() called with: ret = [");
        sb.append(i);
        sb.append("]");
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJIIIIZZ(0, "aweme_camera_preview_init_fail", new AObjectS110S0000000_16(0));
        C705730RfU.LIZ("shoot_page", new AObjectS496S0100000_16(this, 26));
        super.n1(i);
    }

    @Override // X.C703870RcU, X.C0R1H
    public final boolean yi(VESize vESize) {
        PreviewSize previewSize = new PreviewSize(vESize.width, vESize.height);
        Keva.getRepo("tool_camera_aspect_ratio").storeInt("camera_aspect_ratio_width", previewSize.getWidth());
        Keva.getRepo("tool_camera_aspect_ratio").storeInt("camera_aspect_ratio_height", previewSize.getHeight());
        this.r4 = vESize;
        return super.yi(vESize);
    }

    @Override // X.C703880RcV, X.C703870RcU
    public final void D0(int i) {
        super.D0(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.x4 = z;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "CameraLogicComponent", "updateDeviceRotation: onCameraOpen");
        z3();
        CreativeMonitorExperiment.LJIIIIZZ(0, "aweme_open_camera_error_rate", new AObjectS106S0000000_11(4));
        if (this.A4 == null) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.f2082O, new ARunnableS352S0100000_16(this, 20));
        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            this.A4.setValue(Boolean.TRUE);
        } else {
            this.A4.postValue(Boolean.TRUE);
        }
        UserInitCameraFacing.LIZJ();
    }

    @Override // X.C703870RcU
    public final void m1(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNativeInitHardEncoderRetCallback() called with: isCPUEncode = [");
        sb.append(i);
        sb.append("]");
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        CameraComponentModel cameraComponentModel = this.Q;
        if (cameraComponentModel.a == 0) {
            int i2 = cameraComponentModel.f;
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
            editorEdit.putInt("hard_encode", i2);
            SharedPrefsEditorCompat.apply(editorEdit);
        }
        C2268221DjV.LIZ().LJIJJLI().setRecordUseSuccessRecordProfile(1);
    }

    @Override // X.C703870RcU
    public final void x1(boolean z) {
        if (z) {
            if (!RecordComponentsPerfExperiment.LIZ()) {
                AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#setAspectRatio");
            }
            CameraComponentModel cameraComponentModel = this.Q;
            if (cameraComponentModel.f12345O && !cameraComponentModel.LJII() && Keva.getRepo("tool_camera_aspect_ratio").contains("camera_aspect_ratio_width")) {
                this.v2.getCameraController().LLLFFI(new AObjectS307S0100000_16(C696330RCy.LIZ(C0RD4.LIZIZ()), 14));
                return;
            }
            return;
        }
        if (this.r4 == null) {
            return;
        }
        this.v2.getCameraController().LLLFFI(new AObjectS307S0100000_16(this, 15));
    }

    @Override // X.C703870RcU
    public final void k1(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNativeInitCallBack() called with: ret = [");
        sb.append(i);
        sb.append("]");
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        C0RXV.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentWidth:");
        sb2.append(this.W);
        sb2.append("    currentHeight:");
        sb2.append(this.f2083X);
        sb2.append("      availableMem:");
        String strRelease = StringBuilderCache.release(sb2);
        try {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            AppCompatActivity appCompatActivity = this.f2082O;
            ActivityManager activityManager = (ActivityManager) appCompatActivity.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            sb3.append(Formatter.formatFileSize(appCompatActivity, memoryInfo.availMem));
            sb3.append(" currentPIDMem:");
            sb3.append(C1277450jEq.LIZIZ(this.f2082O.getApplicationContext()));
            sb3.append("hasUsedMem:");
            sb3.append(C1277450jEq.LIZ(this.f2082O.getApplication().getApplicationContext()));
            strRelease = StringBuilderCache.release(sb3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "onatinfa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1G59.LJIIIZ(C1339120kqJ.LIZIZ, new Exception("init failed detail: " + strRelease));
        CreativeMonitorExperiment.LJIIIIZZ(1, "aweme_camera_preview_init_fail", new AObjectS5S1001000_11(i, strRelease, 0));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("native init failed , ve result = ");
        sb4.append(i);
        RuntimeBehaviorManager.LIZLLL("camera_error", "3", StringBuilderCache.release(sb4));
    }

    @Override // X.C703870RcU
    public final void z0(int i, String str) {
        CreativeMonitorExperiment.LJIIIIZZ(i, "aweme_open_camera_error_rate", new AObjectS22S1000000_11(str, 2));
    }

    @Override // X.C703870RcU
    public final void F0(int i, int i2) {
        if (!this.f2084Y) {
            CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS0S0002000_16(i, i2, 1));
        }
        super.F0(i, i2);
    }

    @Override // X.C703880RcV
    public final void H1(TokenCert tokenCert, boolean z) {
        if (z && this.D4 != null && CreativePermissionManager.LJ(36, this.f2082O.getApplicationContext())) {
            Q0(this.D4);
            this.D4 = null;
        }
        super.H1(tokenCert, z);
    }

    @Override // X.C703870RcU
    public final void s1(int i, String str) {
        super.s1(i, str);
        RecordFrameStageModel recordFrameStageModel = ((ShortVideoContext) this.a.LJII(null, ShortVideoContext.class)).getEditReportModel().getRecordFrameStageModel();
        if (recordFrameStageModel != null) {
            recordFrameStageModel.setCameraFrameTime(System.currentTimeMillis());
        }
        if (this.t4 && FixCameraPerformanceStatistic.LIZ()) {
            this.t4 = false;
            AVPerformance.a.end("av_video_record_change_camera", "changeCamera#onFirstFrame");
        }
    }

    @Override // X.C703870RcU, X.C0R1H
    public final void wR0(float f, float f2) {
        float fLIZ;
        if (!CameraTypeUtils.isCamera2Unit()) {
            f += 100.0f;
        }
        l0().setDragEnable(false);
        if (f < 0.0f) {
            return;
        }
        C703750RcI.LIZ(f2, this.f2082O);
        if (CameraTypeUtils.isCamera2Unit()) {
            AppCompatActivity context = this.f2082O;
            Intrinsics.checkNotNullParameter(context, "context");
            fLIZ = C703750RcI.LIZ(f2, context);
        } else {
            AppCompatActivity context2 = this.f2082O;
            Intrinsics.checkNotNullParameter(context2, "context");
            f -= UIUtils.dip2Px(context2, 20.0f);
            fLIZ = C703750RcI.LIZ(f2, context2);
        }
        CameraVBoost.LIZ();
        this.w4 = false;
        l0().scaleCameraByRatio(f / fLIZ);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    @Override // X.C703880RcV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F1(com.bytedance.bpea.basics.Cert r10, boolean r11) {
        /*
            r9 = this;
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r4 = 1
            java.lang.String r5 = "camera_pure_color_fake_frame_optimize"
            r6 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.07vp> r7 = X.C2062607vp.class
            X.07vp r8 = X.C2065807wL.LIZ
            java.lang.Object r1 = r3.getValueSafely(r4, r5, r6, r7, r8)
            X.07vp r1 = (X.C2062607vp) r1
            if (r1 == 0) goto L4c
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto L4c
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService<?> r0 = r9.v2
            com.ss.android.ugc.asve.recorder.media.IMediaController r3 = r0.getMediaController()
            java.util.List r2 = r1.LIZIZ()
            if (r10 == 0) goto L49
            java.lang.String r1 = r10.certToken()
            if (r1 == 0) goto L49
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L49
            int r0 = r1.hashCode()
            switch(r0) {
                case -1529443531: goto L59;
                case -453212636: goto L62;
                case -53276856: goto L6b;
                case 799746312: goto L74;
                case 1911947754: goto L7d;
                default: goto L3a;
            }
        L3a:
            if (r2 == 0) goto L49
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L49
            boolean r0 = r2.contains(r1)
            if (r0 == 0) goto L49
        L48:
            r4 = 0
        L49:
            r3.enablePreviewPureColorFakeFrame(r4)
        L4c:
            super.F1(r10, r11)
            if (r11 == 0) goto L58
            X.0R5y<java.lang.Boolean> r1 = r9.z4
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LJI(r0)
        L58:
            return
        L59:
            java.lang.String r0 = "bpea-camera_tools_record_bottom_tab_open"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            goto L3a
        L62:
            java.lang.String r0 = "bpea-camera_tools_choose_music_scene_open"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            goto L3a
        L6b:
            java.lang.String r0 = "bpea-camera_tools_record_sticker_upload_pic_open"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            goto L3a
        L74:
            java.lang.String r0 = "bpea-camera_tools_album_scene_open"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            goto L3a
        L7d:
            java.lang.String r0 = "bpea-camera_tools_record_sticker_background_video_open"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703680RcB.F1(com.bytedance.bpea.basics.Cert, boolean):void");
    }

    @Override // X.C703880RcV, X.InterfaceC687550QrG
    public final void Kf1(Cert cert, boolean z, boolean z2) {
        super.Kf1(cert, z, z2);
    }

    @Override // X.C703870RcU
    public final void P0(Surface surface, int i, int i2) {
        super.P0(surface, i, i2);
    }

    @Override // X.C703870RcU
    public final void E0(int i, int i2, String str) {
        super.E0(i, i2, str);
        CreativeMonitorExperiment.LJIIJ("aweme_open_camera_error_rate", new AObjectS22S1000000_11(str, 3));
    }

    @Override // X.C703870RcU
    public final void I0(float f, int i, boolean z) {
        super.I0(f, i, z);
        if (this.v4) {
            this.v4 = false;
            CreativeMonitorExperiment.LJII("tool_performance_record_use_zoom", new AObjectS2S0101001_16(this, f, i, 1));
        }
        Float f2 = this.u4;
        if (f2 != null && f2.floatValue() != f) {
            this.u4 = Float.valueOf(f);
            CreativeMonitorExperiment.LJII("tool_performance_record_zoom", new AObjectS2S0000001_16(f, 1));
        }
        CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS1S0000001_11(f, 1));
    }

    @Override // X.C703870RcU
    public final void c1(int i, String str, boolean z) {
        if (!ActivityStack.isAppBackGround()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCameraOpenFailed : errorCode,");
            sb.append(i);
            sb.append("msg :");
            sb.append(str);
            sb.append(" permission : ");
            sb.append(CreativePermissionManager.LIZJ(1, this.f2082O));
            RuntimeBehaviorManager.LIZLLL("camera_error", "3", StringBuilderCache.release(sb));
        }
        if (z) {
            C703710RcE.LIZ.LIZ(this.f2082O);
        } else {
            C1DSH.LIZ(this.f2082O, new AObjectS496S0100000_16(this, 25), new AObjectS496S0100000_16(this, 27));
        }
    }

    @Override // X.C703870RcU
    public final int z1(C685620Qo9 c685620Qo9, Cert cert, String str, boolean z) {
        CameraVBoost.LIZ();
        this.t4 = true;
        AVPerformance.a.start("av_video_record_change_camera", "switchFrontRearCamera");
        return super.z1(c685620Qo9, cert, str, z);
    }

    @Override // X.C703870RcU
    public final void N0(int i, boolean z, boolean z2, float f, List<Integer> list) {
        super.N0(i, z, z2, f, list);
        CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS0S0121001_15(i, z, z2, f, list, 1));
    }

    public C703680RcB(final ObjectContainer objectContainer, CameraComponentModel cameraComponentModel, C2311841FUl c2311841FUl, String str, final Function0 function0) {
        C702070RZa c702070RZa = C702070RZa.LIZ;
        C703710RcE c703710RcE = C703710RcE.LIZ;
        Consumer consumer = new Consumer() { // from class: X.0RcX
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                boolean z;
                ObjectContainer objectContainer2 = objectContainer;
                Function0<Boolean> function02 = function0;
                CameraLogicComponentConfigure cameraLogicComponentConfigure = (CameraLogicComponentConfigure) obj;
                C704150Rcw c704150Rcw = cameraLogicComponentConfigure.LIZ;
                c704150Rcw.LIZ = new AObjectS514S0100000_35(objectContainer2, 5);
                c704150Rcw.LIZIZ = new AObjectS307S0100000_16(objectContainer2, 17);
                cameraLogicComponentConfigure.LJJIIJ = new InterfaceC704890Re8() { // from class: X.0ReA
                    @Override // X.InterfaceC704890Re8
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC704890Re8
                    public final boolean LIZIZ() {
                        return true;
                    }
                };
                cameraLogicComponentConfigure.LIZIZ = EnableSATCamera.getValue();
                OpenCameraStage openCameraStage = OpenCameraStage.STAGE_CONSTRUCT;
                Intrinsics.checkNotNullParameter(openCameraStage, "<set-?>");
                cameraLogicComponentConfigure.LIZJ = openCameraStage;
                objectContainer2.LJII(null, AppCompatActivity.class);
                Intent intent = (Intent) objectContainer2.LJII(null, Intent.class);
                if (intent.hasExtra("extra_camera_facing")) {
                    cameraLogicComponentConfigure.LIZLLL = Integer.valueOf(intent.getIntExtra("extra_camera_facing", 1));
                    intent.removeExtra("extra_camera_facing");
                } else {
                    int iLJI = C0RE4.LJI(objectContainer2);
                    if (iLJI != -1) {
                        cameraLogicComponentConfigure.LIZLLL = Integer.valueOf(iLJI);
                    }
                }
                cameraLogicComponentConfigure.LJ = false;
                cameraLogicComponentConfigure.LJIIIIZZ = SettingsManager.getInstance().getBooleanValue("enable_large_matting_detect_model", false);
                cameraLogicComponentConfigure.LJIIIZ = SettingsManager.getInstance().getBooleanValue("", true);
                if (C019M.LIZ() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                cameraLogicComponentConfigure.LJIIJ = z;
                cameraLogicComponentConfigure.LJIILIIL = SettingsManager.getInstance().getBooleanValue("enable_hq_vframe", false);
                cameraLogicComponentConfigure.LJIILJJIL = C019P.LIZ();
                cameraLogicComponentConfigure.LJIILL = ((Boolean) InfiniRecordManualRecycleFakeFrame.LIZ.getValue()).booleanValue();
                cameraLogicComponentConfigure.LJIJ = "extract_shot";
                cameraLogicComponentConfigure.LJIJI = true;
                cameraLogicComponentConfigure.LJJI = SettingsManager.getInstance().getIntValue("avtools_camera_focus_time_limit", CameraPositionSearchWaitTime.DEFAULT);
                cameraLogicComponentConfigure.LJJIFFI = EnableARCore.getValue();
                cameraLogicComponentConfigure.LJJII = new AObjectS25S0000000_16(9);
                cameraLogicComponentConfigure.LJJIIJZLJL = true;
                ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer2.LJII(null, ShortVideoContext.class);
                cameraLogicComponentConfigure.LJJIII = new C704120Rct(false, new AObjectS47S0000000_44(27));
                C019V.LIZ();
                cameraLogicComponentConfigure.LJJIJL = true;
                cameraLogicComponentConfigure.LJJJI = ABManager.getInstance().getBooleanValue(true, "start_preview_before_pipeline_ready", 31744, false);
                cameraLogicComponentConfigure.LJJIJ = new AObjectS25S0000000_16(6);
                cameraLogicComponentConfigure.LJJIJLIJ = new AObjectS496S0100000_16(objectContainer2, 24);
                cameraLogicComponentConfigure.LJJIL = new C0RSG();
                if (ToolRecordDownFps.allEnabled() || (ToolRecordDownFps.onlyStickerEnabled() && shortVideoContext.u6)) {
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RecordFps: record fps reset : min=");
                    sb.append(CameraFpsMin.getValue());
                    sb.append(" ,max=");
                    sb.append(CameraFpsMax.getValue());
                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                    new C802402y3(CameraFpsMin.getValue(), CameraFpsMax.getValue());
                }
                cameraLogicComponentConfigure.LJJIZ = true;
                cameraLogicComponentConfigure.LJJJJI = new AObjectS25S0000000_16(7);
                C698410RKy.LIZ(shortVideoContext, cameraLogicComponentConfigure, objectContainer2, null);
                Intrinsics.checkNotNullParameter(function02, "<set-?>");
                cameraLogicComponentConfigure.LJJJIL = function02;
            }
        };
        C2317371Fga.LJ();
        super(objectContainer, cameraComponentModel, c2311841FUl, c702070RZa, c703710RcE, consumer, new C703800RcN(false), null, null);
        this.n4 = null;
        this.o4 = new C692300Qyv<>(Boolean.FALSE);
        this.p4 = -1L;
        this.r4 = null;
        this.s4 = true;
        this.t4 = false;
        this.u4 = Float.valueOf(0.0f);
        this.v4 = true;
        this.w4 = true;
        this.x4 = false;
        this.y4 = new C694510R5y<>();
        this.z4 = new C694510R5y<>();
        this.A4 = new MutableLiveData<>();
        this.B4 = new C694510R5y<>();
        this.C4 = new MutableLiveData<>();
        this.D4 = null;
        this.q4 = str;
        this.v2.getEffectController().enableEffect(SettingsManager.getInstance().getBooleanValue("enable_use_effect", true));
    }

    @Override // X.C703870RcU
    public final void O0(EGLContext eGLContext, int i, int i2, int i3, int i4, long j) {
        C683960QlT.LIZIZ();
        if (EnableRecordVBoost.LIZ()) {
            CameraVBoost.LIZIZ();
        }
        boolean zLIZ = StickerRecordComponentOptimizeConfig.LIZ((ShortVideoContext) this.a.LJII(null, ShortVideoContext.class));
        if ((!C699960RQx.LIZJ || !zLIZ) && (!C699960RQx.LIZLLL || zLIZ)) {
            RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_FIRST_FRAME);
        }
        AVPerformance.a.end(CameraFirstFramePerformanceMonitor.a, "mobRecordCameraFirstFrame");
        boolean z = this.U;
        super.O0(eGLContext, i, i2, i3, i4, j);
        C692300Qyv<Boolean> c692300Qyv = this.o4;
        Boolean bool = Boolean.TRUE;
        c692300Qyv.LJ(bool);
        if (!z) {
            this.b.LJ(bool);
        }
    }
}
