package X;

import Y.ACallableS403S0100000_16;
import Y.AObjectS0S0000100_16;
import Y.AObjectS0S0002000_16;
import Y.AObjectS0S0121001_15;
import Y.AObjectS106S0000000_11;
import Y.AObjectS110S0000000_16;
import Y.AObjectS154S0100000_16;
import Y.AObjectS188S0200000_16;
import Y.AObjectS18S0000000_9;
import Y.AObjectS1S0000001_11;
import Y.AObjectS22S1000000_11;
import Y.AObjectS25S0000000_16;
import Y.AObjectS286S0100000_16;
import Y.AObjectS287S0000000_16;
import Y.AObjectS2S0000001_16;
import Y.AObjectS2S0101001_16;
import Y.AObjectS307S0100000_16;
import Y.AObjectS328S0200000_16;
import Y.AObjectS350S0200000_16;
import Y.AObjectS496S0100000_16;
import Y.AObjectS514S0100000_35;
import Y.AObjectS740S0100000_16;
import Y.AObjectS824S0100000_16;
import Y.ARunnableS352S0100000_16;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.opengl.EGLContext;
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
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.CameraTypeUtils;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.wrap.model.InfiniRecordData;
import com.ss.android.ugc.asve.wrap.model.InfiniRecordSegmentData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editframe.InfiniRecordManualRecycleFakeFrame;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.performance.brightness.EnableOptiFakeFlash;
import com.ss.android.ugc.aweme.property.AutoTestImageEffectMock;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.FixDuetOriginFrameCutout;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.property.ToolOptEffectDelay;
import com.ss.android.ugc.aweme.property.ToolOptimizeRestEffectETData;
import com.ss.android.ugc.aweme.property.ToolRecordGlReadyCheckCameraOpenState;
import com.ss.android.ugc.aweme.property.ToolTakePhotoPausePreview;
import com.ss.android.ugc.aweme.property.ToolsOptRedundantStopPreview;
import com.ss.android.ugc.aweme.property.ToolsRecordRatioChangeSurfaceSize;
import com.ss.android.ugc.aweme.property.ToolsVqMobReportHDShot;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.CameraFpsMax;
import com.ss.android.ugc.aweme.setting.CameraFpsMin;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnableARCore;
import com.ss.android.ugc.aweme.setting.EnableSATCamera;
import com.ss.android.ugc.aweme.setting.ToolRecordDownFps;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoOnlyMainShoot;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSwitchByTiming;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHDResolution;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.CameraVerificationRealRun;
import com.ss.android.ugc.aweme.shortvideo.MicVerificationRealRun;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.config.UserInitCameraFacing;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.record.OpenCameraStage;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.StickerRecordComponentOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.component.BusinessSessionDataContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordStatus;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.util.RecordFirstFramePerfMobKt;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraFirstFramePerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EnableRecordVBoost;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0RcA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703670RcA extends C703880RcV<InterfaceC690560Qw7> implements InterfaceC690560Qw7 {
    public static PreviewRatio O4;
    public boolean A4;
    public boolean B4;
    public boolean C4;
    public final ShortVideoContext D4;
    public boolean E4;
    public InterfaceC691860QyD F4;
    public final C694510R5y<Unit> G4;
    public final C694510R5y<Unit> H4;
    public final C694510R5y<Boolean> I4;
    public final MutableLiveData<Boolean> J4;
    public final MutableLiveData<Unit> K4;
    public final MutableLiveData<Unit> L4;
    public Surface M4;
    public BusinessSessionDataContainer N4;
    public final C703690RcC n4;
    public final C0QQM o4;
    public C0RM3 p4;
    public C0RT8 q4;
    public final C692300Qyv<Boolean> r4;
    public long s4;
    public final String t4;
    public VESize u4;
    public final boolean v4;
    public final boolean w4;
    public boolean x4;
    public boolean y4;
    public Float z4;

    @Override // X.InterfaceC690560Qw7
    public final void LLLZL(String str) {
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C703870RcU
    public final C0R1H t0() {
        return this;
    }

    @Override // X.C703870RcU, X.C0R1H
    public final void zm(boolean z) {
    }

    @Override // X.InterfaceC690560Qw7
    public final C694510R5y OR0() {
        return this.I4;
    }

    @Override // X.InterfaceC690560Qw7
    public final C694510R5y Qi1() {
        return this.G4;
    }

    @Override // X.InterfaceC690560Qw7
    public final C703690RcC aE() {
        return this.n4;
    }

    @Override // X.InterfaceC690560Qw7
    public final MutableLiveData cY0() {
        return this.J4;
    }

    @Override // X.InterfaceC690560Qw7
    public final C692300Qyv hO() {
        return this.r4;
    }

    @Override // X.C703870RcU, X.C0R1H
    public final ICaptureSessionProtoService l0() {
        return this.v2;
    }

    @Override // X.InterfaceC690560Qw7
    public final C694510R5y oJ0() {
        return this.H4;
    }

    @Override // X.C703880RcV, com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
    }

    @Override // X.InterfaceC690560Qw7
    public final MutableLiveData t60() {
        return this.K4;
    }

    @Override // X.C703870RcU
    public final boolean a1() {
        this.Q.LJII();
        return true;
    }

    @Override // X.C703870RcU
    public final void i1() {
        C697720RIh.LIZIZ(1, "extracting_frame");
    }

    @Override // X.C703870RcU, X.C0R1H
    public final ICaptureSessionService<AwemeCaptureSessionKey> l0() {
        return this.v2;
    }

    @Override // X.C703870RcU
    public final void W0() {
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "initDuetAndReaction() called");
        super.W0();
    }

    @Override // X.C703870RcU
    public final boolean Z0() {
        CreativePermissionManager.LJJIIJ();
        return CreativePermissionManager.LJ(1, this.f2082O);
    }

    @Override // X.InterfaceC690560Qw7
    public final BusinessSessionDataContainer ef1() {
        if (this.N4 == null) {
            this.N4 = new BusinessSessionDataContainer(this.D4);
        }
        return this.N4;
    }

    @Override // X.C703870RcU
    public final void finish() {
        C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(this.f2082O);
    }

    @Override // X.C703870RcU
    public final void h1() {
        C697720RIh.LIZ(1, "extracting_frame", "extract_shot");
    }

    @Override // X.C703880RcV, com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.s4 = jCurrentTimeMillis;
        this.o4.a = jCurrentTimeMillis;
    }

    @Override // X.C703870RcU
    public final void w1() {
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "resetAllPlayStatus() called");
        super.w1();
        C0RXV.LIZLLL();
    }

    @Override // X.C703870RcU
    public final void x0() {
        MutableLiveData<Unit> mutableLiveData = this.L4;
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
        InterfaceC688470Qsk interfaceC688470Qsk = C2317371Fga.LJIIZILJ;
        boolean z = true;
        if (getCameraFacing() != 1) {
            z = false;
        }
        interfaceC688470Qsk.LIZJ(z);
    }

    @Override // X.C703870RcU
    public final void C1() {
        IExternalService.Companion.getOrDefault().monitorService().traceReportService().stop();
    }

    public final void N1() {
        TimonTransmit.android_view_View_removeCallbacks(this.P.getCkCameraViewLikeFunction().getView(), this.p4);
        TimonTransmit.android_view_View_removeCallbacks(this.P.getCkCameraViewLikeFunction().getView(), this.q4);
    }

    @Override // X.InterfaceC690560Qw7
    public final boolean RE0() {
        return this.v2.getCameraController().LLJJI().LJJII().getBoolean("device_support_multicamera_zoom", false);
    }

    @Override // X.C703880RcV, X.C703870RcU
    public final void U0() throws Exception {
        super.U0();
        C0RAU.LIZIZ(this.P);
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#inflateCameraViewEnd");
        }
    }

    @Override // X.C703870RcU
    public final void V0() {
        super.V0();
        if (this.Q.LJII()) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "initDuet() called");
        }
    }

    @Override // X.C703870RcU
    public final void X0() {
        super.X0();
        C705360Ret c705360Ret = this.S;
        AObjectS496S0100000_16 aObjectS496S0100000_16 = new AObjectS496S0100000_16(this, 17);
        c705360Ret.getClass();
        c705360Ret.LJIILL = aObjectS496S0100000_16;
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
        a1();
        VESDK.enableRefactorRecorder(false);
        VESDK.enableAudioCapture(false);
        N1();
        RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_DESTROY);
        if (RecordMicrophoneOpt.LIZ()) {
            this.v2.getAudioController().LJIILIIL(this.F4);
        }
        IExternalService.Companion.getOrDefault().monitorService().traceReportService().stop();
    }

    @Override // X.C703870RcU
    public final void A1() {
        InfiniRecordSegmentData infiniRecordSegmentData;
        ShortVideoContext shortVideoContext = (ShortVideoContext) this.a.LJII(null, ShortVideoContext.class);
        if (C701330RWe.LJIILLIIL(this.Q.LIZIZ()) && shortVideoContext.x2 != 27) {
            ArrayList arrayList = new ArrayList();
            Iterator<TimeSpeedModelExtension> it = this.Q.LIZIZ().iterator();
            while (it.hasNext()) {
                String str = it.next().recordMp4Path;
                if (str != null) {
                    infiniRecordSegmentData = new InfiniRecordSegmentData(str, str, r0.getDuration());
                    C1G59.LJIILIIL(C1339120kqJ.LIZIZ, infiniRecordSegmentData.toString());
                    arrayList.add(infiniRecordSegmentData);
                } else {
                    infiniRecordSegmentData = null;
                }
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecordDraftOpti# tryRestoreSegments:");
                sb.append(infiniRecordSegmentData);
                C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            }
            this.v2.getMediaController().loadRecordDraft(InfiniRecordData.LJII.convertVERecordDraft(arrayList));
            return;
        }
        super.A1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0RT8, java.lang.Runnable] */
    @Override // X.C703880RcV, X.C703870RcU
    public final void T0() {
        this.v2.getCameraController().LLJJJ(new C0QQL(this.s4, System.currentTimeMillis()));
        CameraVerificationRealRun cameraVerificationRealRun = new CameraVerificationRealRun();
        ICameraController cameraController = this.v2.getCameraController();
        C0RAV ckCameraViewLikeFunction = this.P.getCkCameraViewLikeFunction();
        C0RM3 c0rm3 = new C0RM3(cameraController, cameraVerificationRealRun);
        this.p4 = c0rm3;
        ckCameraViewLikeFunction.LIZ(c0rm3);
        this.v2.getEffectController().LJJIIZI();
        C502120Jfr.LIZ();
        super.T0();
        final MicVerificationRealRun micVerificationRealRun = new MicVerificationRealRun();
        C0RAV ckCameraViewLikeFunction2 = this.P.getCkCameraViewLikeFunction();
        final IAudioController audioController = this.v2.getAudioController();
        ?? r1 = new Runnable(audioController, micVerificationRealRun) { // from class: X.0RT8
            public CallbackRunnable _d_p;
            public final Runnable a;
            public final IAudioController b;

            @Override // java.lang.Runnable
            public final void run() {
                IAudioController iAudioController = this.b;
                if (iAudioController != null && iAudioController.getMicState() != 0) {
                    this.a.run();
                }
            }

            {
                this.b = audioController;
                this.a = micVerificationRealRun;
            }
        };
        this.q4 = r1;
        ckCameraViewLikeFunction2.LIZ(r1);
        if (this.J4 != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                this.J4.setValue(Boolean.FALSE);
            } else {
                this.J4.postValue(Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[PHI: r3
      0x0023: PHI (r3v1 boolean) = (r3v3 boolean), (r3v4 boolean) binds: [B:9:0x0021, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC690560Qw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z3() {
        /*
            r5 = this;
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            r4 = 0
            if (r1 < r0) goto L70
            androidx.appcompat.app.AppCompatActivity r0 = r5.f2082O
            boolean r3 = r0.isInMultiWindowMode()
            if (r3 != 0) goto L23
        Lf:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.AdaptMotoFoldScreen.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L31
            boolean r0 = X.C19865312hE.LIZIZ()
            if (r0 == 0) goto L31
        L23:
            r0 = 30
            if (r1 < r0) goto L61
            androidx.appcompat.app.AppCompatActivity r0 = r5.f2082O
            android.view.Display r0 = r0.getDisplay()
            int r4 = r0.getRotation()
        L31:
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateDeviceRotation: isInMultiWindowMode: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", rotation: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CameraLogicComponent"
            X.C1G59.LJIILJJIL(r2, r0, r1)
            if (r4 < 0) goto L60
            r0 = 4
            if (r4 >= r0) goto L60
            int r1 = r4 * 90
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService<?> r0 = r5.v2
            com.ss.android.ugc.asve.recorder.camera.ICameraController r0 = r0.getCameraController()
            r0.LJFF(r1)
        L60:
            return
        L61:
            androidx.appcompat.app.AppCompatActivity r0 = r5.f2082O
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r4 = r0.getRotation()
            goto L31
        L70:
            r3 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703670RcA.z3():void");
    }

    @Override // X.C703880RcV
    public final Drawable D1() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f2082O.getResources(), R.color.__res_0x7f06116f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f2082O.getResources(), R.color.__res_0x7f061171)});
        int iSqrt = (int) Math.sqrt(Math.pow((C706770RhA.LJI(this.f2082O) * 3) / 4.0d, 2.0d) + Math.pow(C706770RhA.LJIIIZ(this.f2082O), 2.0d));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f2082O.getResources(), R.color.__res_0x7f061170), 0});
        gradientDrawable2.setGradientType(1);
        gradientDrawable2.setGradientCenter(0.0f, 0.75f);
        gradientDrawable2.setGradientRadius(iSqrt);
        gradientDrawable2.setShape(0);
        return new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
    }

    @Override // X.C703870RcU, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.v2.getRecordCallbackRegistry().registerExternalOnInfoCallback(this.o4);
        this.v2.getRecordCallbackRegistry().registerExternalOnInfoCallback(new AObjectS824S0100000_16(this, 3));
        this.v2.getCameraController().LLJLILLLLZIIL(new AObjectS824S0100000_16(this, 2));
        if (!C699960RQx.LIZIZ) {
            RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_CREATE);
        }
        if (this.w4) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) this.a.LJII(null, ShortVideoContext.class);
            this.g.observe(this, new AObjectS350S0200000_16(shortVideoContext, this, 36));
            this.c.observe(this, new AObjectS286S0100000_16(this, 296));
            this.K.observe(this, new AObjectS286S0100000_16(shortVideoContext, 297));
            this.G.observe(this, new AObjectS286S0100000_16(shortVideoContext, 298));
            if (AutoTestImageEffectMock.LIZ()) {
                new AObjectS496S0100000_16(this, 16);
            }
        }
        this.v2.getRecordCallbackRegistry().LJIIIIZZ(new InterfaceC688790QtG() { // from class: X.0RBH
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
        N1();
        this.J4.observe(this, new AObjectS154S0100000_16(this, 16));
        if (!C699960RQx.LIZIZ) {
            RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_RESUME);
        }
        a1();
        if (!this.x4) {
            this.v2.getCameraController().LLJIJIL();
        }
        if (this.x4) {
            this.x4 = false;
        }
        if (((Boolean) ToolOptimizeRestEffectETData.LIZ.getValue()).booleanValue()) {
            Single.fromCallable(new ACallableS403S0100000_16(this, 14)).subscribeOn(Schedulers.io()).subscribe();
        } else {
            this.v2.getEffectController().LJJJJJL();
        }
        this.v2.getCameraController().resetCameraFrameTime();
        this.v2.getCameraController().getAvgExpTime(true);
    }

    @Override // X.InterfaceC690560Qw7
    public final void xS(PreviewRatio previewRatio) {
        O4 = previewRatio;
    }

    @Override // X.C703870RcU, X.C0R1H
    public final void setFilter(String str) {
        if (this.v4) {
            super.setFilter(str);
        }
    }

    @Override // X.C703870RcU, X.C0R1H
    public final boolean f11(ScaleGestureDetector scaleGestureDetector) {
        CameraVBoost.LIZ();
        this.B4 = true;
        return super.f11(scaleGestureDetector);
    }

    @Override // X.C703870RcU
    public final void g1(long j) {
        CreativeMonitorExperiment.LJII("tool_performance_record_fetch_frames", new AObjectS0S0000100_16(j, 0));
    }

    @Override // X.C703870RcU
    public final void A0(int i) {
        super.A0(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.C4 = z;
        CreativeMonitorExperiment.LJIIJ("aweme_open_camera_error_rate", new AObjectS106S0000000_11(2));
        AVPerformance.a.step("av_video_record_change_camera", "changeCamera#onOpenSuccess");
    }

    @Override // X.C703880RcV, X.C703870RcU
    public final void Q0(Surface surface) {
        CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS307S0100000_16(this, 5));
        C502120Jfr.LIZIZ();
        super.Q0(surface);
    }

    @Override // X.InterfaceC690560Qw7
    public final void WE(C691280QxH c691280QxH) {
        IAudioController audioController = this.v2.getAudioController();
        InterfaceC691860QyD interfaceC691860QyDLIZ = audioController.LIZ();
        this.F4 = interfaceC691860QyDLIZ;
        if (interfaceC691860QyDLIZ != null) {
            c691280QxH.LIZ = interfaceC691860QyDLIZ;
        }
        audioController.LJIILIIL(c691280QxH);
    }

    @Override // X.InterfaceC690560Qw7
    public final void hc0(boolean z) {
        C1767280vyt c1767280vyt = this.v2.getCameraController().LLJJI().k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.enableMulticamZoom(c1767280vyt, z);
    }

    @Override // X.C703870RcU
    public final void s0(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#startPreviewAsync");
        }
        C700420RSr.LIZ(this.f2082O, this, new AObjectS307S0100000_16(aRunnableS352S0100000_16, 6));
    }

    @Override // X.InterfaceC690560Qw7
    public final void j40(FilterBean filterBean) {
        C703690RcC c703690RcC = this.n4;
        if (filterBean != null) {
            c703690RcC.getClass();
            if (C1369560ldP.LJ(filterBean)) {
                c703690RcC.LIZIZ.removeNodes(C703690RcC.LJIL(filterBean));
                c703690RcC.LIZJ = null;
                c703690RcC.LIZLLL = 0.0f;
                c703690RcC.LJ.clear();
                return;
            }
            c703690RcC.LIZ.LIZ.setFilter("");
            return;
        }
        c703690RcC.LIZ.LIZ.setFilter("");
    }

    @Override // X.C703870RcU
    public final void n1(final int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNativeInitCallBack() called with: ret = [");
        sb.append(i);
        sb.append("]");
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("aweme_camera_preview_init_fail", new Function1() { // from class: X.0RcO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((EventMapBuilder) obj).appendParam("code", i);
                return null;
            }
        });
        C705730RfU.LIZ("shoot_page", new AObjectS496S0100000_16(this, 18));
        super.n1(i);
    }

    @Override // X.C703870RcU
    public final void t1(Cert cert) {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", new AObjectS110S0000000_16(6));
        perfStepMonitor.path("creative_tools_pref_path_beauty_first_frame", new AObjectS110S0000000_16(8));
        new AObjectS18S0000000_9(1);
        super.t1(cert);
    }

    @Override // X.C703870RcU, X.C0R1H
    public final boolean yi(VESize vESize) {
        PreviewSize previewSize = new PreviewSize(vESize.width, vESize.height);
        Keva.getRepo("tool_camera_aspect_ratio").storeInt("camera_aspect_ratio_width", previewSize.getWidth());
        Keva.getRepo("tool_camera_aspect_ratio").storeInt("camera_aspect_ratio_height", previewSize.getHeight());
        this.u4 = vESize;
        return super.yi(vESize);
    }

    @Override // X.C703880RcV, X.C703870RcU
    public final void D0(int i) {
        super.D0(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.C4 = z;
        getCameraFacing();
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "CameraLogicComponent", "updateDeviceRotation: onCameraOpen");
        z3();
        CreativeMonitorExperiment.LJIIIIZZ(0, "aweme_open_camera_error_rate", new AObjectS106S0000000_11(1));
        if (this.J4 == null) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.f2082O, new ARunnableS352S0100000_16(this, 18));
        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            this.J4.setValue(Boolean.TRUE);
        } else {
            this.J4.postValue(Boolean.TRUE);
        }
        UserInitCameraFacing.LIZJ();
        if (ToolTakePhotoPausePreview.LIZ()) {
            this.v2.getCameraController().LLLI(false);
        }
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
                this.v2.getCameraController().LLLFFI(new AObjectS307S0100000_16(C696330RCy.LIZ(C0RD4.LIZIZ()), 7));
                return;
            }
            return;
        }
        if (this.u4 == null) {
            return;
        }
        this.v2.getCameraController().LLLFFI(new AObjectS307S0100000_16(this, 9));
    }

    public static Boolean K1(ObjectContainer objectContainer) {
        if (!ToolsRecordRatioChangeSurfaceSize.LIZ()) {
            return Boolean.FALSE;
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer.LJIILIIL(null, ShortVideoContext.class);
        Context context = (Context) objectContainer.LJIILIIL(null, AppCompatActivity.class);
        if (shortVideoContext != null && context != null) {
            C696880RFb.LIZ.getClass();
            C696880RFb.LIZIZ(context, shortVideoContext);
            CameraShootMode cameraShootMode = shortVideoContext.C2;
            if (cameraShootMode == CameraShootMode.SHOOT_MODE_PHOTO) {
                return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.TAKE_PHOTO.toString(), Ratio.RATIO_9_TO_16, false, C701330RWe.LJJLIIIIJ(shortVideoContext)));
            }
            if (cameraShootMode == CameraShootMode.SHOOT_MODE_QUICK) {
                return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.QUICK_SHOOT.toString(), Ratio.RATIO_9_TO_16, false, C701330RWe.LJJLIIIIJ(shortVideoContext)));
            }
            return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.RECORD_VIDEO.toString(), Ratio.RATIO_9_TO_16, false, C701330RWe.LJJLIIIIJ(shortVideoContext)));
        }
        return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.TAKE_PHOTO.toString(), Ratio.RATIO_9_TO_16, false, null));
    }

    @Override // X.C703870RcU
    public final void k1(final int i) {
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
        final String strRelease = StringBuilderCache.release(sb2);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "onatinfa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1G59.LJIIIZ(C1339120kqJ.LIZIZ, new Exception("init failed detail: " + strRelease));
        CreativeMonitorExperiment.LJII("aweme_camera_preview_init_fail", new Function1() { // from class: X.0RcJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = i;
                String str = strRelease;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                eventMapBuilder.appendParam("code", i2);
                eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, str);
                return null;
            }
        });
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("native init failed , ve result = ");
        sb4.append(i);
        RuntimeBehaviorManager.LIZLLL("camera_error", "3", StringBuilderCache.release(sb4));
    }

    @Override // X.C703870RcU, X.C0R1H
    public final void b6(float f, String str) {
        if (this.v4) {
            super.b6(f, str);
        }
    }

    @Override // X.C703870RcU
    public final void z0(int i, String str) {
        CreativeMonitorExperiment.LJIIIIZZ(i, "aweme_open_camera_error_rate", new AObjectS22S1000000_11(str, 1));
    }

    @Override // X.InterfaceC690560Qw7
    public final void Ep0(FilterBean filterBean, Float f) {
        float fFloatValue;
        if (this.v4) {
            C703690RcC c703690RcC = this.n4;
            if (f == null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = f.floatValue();
            }
            c703690RcC.LJJI(filterBean, fFloatValue);
        }
    }

    @Override // X.C703870RcU
    public final void F0(int i, int i2) {
        if (!this.f2084Y) {
            CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS0S0002000_16(i, i2, 0));
        }
        super.F0(i, i2);
    }

    @Override // X.C703880RcV
    public final void H1(TokenCert tokenCert, boolean z) {
        if (z && this.M4 != null && CreativePermissionManager.LJ(36, this.f2082O.getApplicationContext())) {
            Q0(this.M4);
            this.M4 = null;
        }
        super.H1(tokenCert, z);
    }

    @Override // X.C703870RcU
    public final void s1(int i, String str) {
        super.s1(i, str);
        VERecordPreInitManager.LIZ.LIZLLL(true);
        RecordFrameStageModel recordFrameStageModel = ((ShortVideoContext) this.a.LJII(null, ShortVideoContext.class)).getEditReportModel().getRecordFrameStageModel();
        if (recordFrameStageModel != null) {
            recordFrameStageModel.setCameraFrameTime(System.currentTimeMillis());
        }
        if (this.y4) {
            this.y4 = false;
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "processCameraFirstFrame handleCameraSwitch=false");
            AVPerformance.a.end("av_video_record_change_camera", "changeCamera#onFirstFrame");
        }
    }

    @Override // X.C703870RcU, X.C0R1H
    public final void wR0(float f, float f2) {
        float fLIZ;
        if (!CameraTypeUtils.isNotCamera1()) {
            f += 100.0f;
        }
        l0().setDragEnable(false);
        if (f < 0.0f) {
            return;
        }
        C703750RcI.LIZ(f2, this.f2082O);
        if (CameraTypeUtils.isNotCamera1()) {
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
        this.B4 = false;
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
            X.0R5y<java.lang.Boolean> r1 = r9.I4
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
        throw new UnsupportedOperationException("Method not decompiled: X.C703670RcA.F1(com.bytedance.bpea.basics.Cert, boolean):void");
    }

    @Override // X.C703870RcU
    public final void o1(int i, File file) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("segment_count", Integer.valueOf(this.Q.LIZIZ().size()));
        StringBuilder sb = new StringBuilder();
        Iterator<TimeSpeedModelExtension> it = this.Q.LIZIZ().iterator();
        while (it.hasNext()) {
            sb.append(it.next().getDuration());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() == 0) {
            eventJsonBuilderNewBuilder.addValuePair("video_durations", "");
        } else {
            eventJsonBuilderNewBuilder.addValuePair("video_durations", sb.substring(0, sb.length() - 1));
        }
        eventJsonBuilderNewBuilder.addValuePair("total_duration", Long.valueOf(this.Q.i));
        eventJsonBuilderNewBuilder.addValuePair(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, file.getPath());
        if (file.isDirectory()) {
            eventJsonBuilderNewBuilder.addValuePair("file_path", C0RJF.LIZ(file.list()));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(((Intent) this.a.LJII(null, Intent.class)).getIntExtra("record_from", 0));
        eventJsonBuilderNewBuilder.addValuePair("enter_from", StringBuilderCache.release(sb2));
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        CreativeMonitorExperiment.LJIIJJI("aweme_draft_edit_error", jSONObjectBuild);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(jSONObjectBuild);
        sb3.append(" RestoreType: ");
        sb3.append(this.Q.a);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb3));
        super.o1(i, file);
    }

    @Override // X.C703870RcU
    public final void P0(Surface surface, int i, int i2) {
        super.P0(surface, i, i2);
    }

    @Override // X.C703870RcU
    public final void E0(int i, int i2, String str) {
        super.E0(i, i2, str);
        CreativeMonitorExperiment.LJIIJ("aweme_open_camera_error_rate", new AObjectS22S1000000_11(str, 0));
    }

    @Override // X.InterfaceC690560Qw7
    public final void K8(Ratio ratio, boolean z, boolean z2) {
        C0RAU.LIZ(this.P).K8(ratio, z, z2);
    }

    @Override // X.C703880RcV, X.InterfaceC687550QrG
    public final void Kf1(Cert cert, boolean z, boolean z2) {
        if (EnableLivePhoto.LIZIZ()) {
            this.b.LJ(Boolean.FALSE);
        }
        super.Kf1(cert, z, z2);
    }

    @Override // X.C703870RcU
    public final void I0(float f, int i, boolean z) {
        super.I0(f, i, z);
        if (this.A4) {
            this.A4 = false;
            CreativeMonitorExperiment.LJII("tool_performance_record_use_zoom", new AObjectS2S0101001_16(this, f, i, 0));
        }
        Float f2 = this.z4;
        if (f2 != null && f2.floatValue() != f) {
            this.z4 = Float.valueOf(f);
            CreativeMonitorExperiment.LJII("tool_performance_record_zoom", new AObjectS2S0000001_16(f, 0));
        }
        CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS1S0000001_11(f, 0));
    }

    @Override // X.C703870RcU
    public final void c1(int i, String str, boolean z) {
        this.y4 = false;
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "onCameraOpenFailed handleCameraSwitch=false");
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
            C1DSH.LIZ(this.f2082O, new AObjectS496S0100000_16(this, 14), new AObjectS496S0100000_16(this, 15));
        }
    }

    @Override // X.C0R1H
    public final void FU0(C0R31 c0r31, C0R31 c0r312, float f) {
        float fAbs;
        C703690RcC c703690RcC = this.n4;
        c703690RcC.getClass();
        boolean zLJ = C1369560ldP.LJ(c0r31.LIZ);
        boolean zLJ2 = C1369560ldP.LJ(c0r312.LIZ);
        if (f < 0.0f) {
            fAbs = Math.abs(f);
        } else {
            fAbs = 1.0f - f;
        }
        if (zLJ && zLJ2) {
            if (Math.abs(f) < 0.05f) {
                if (f <= 0.0f) {
                    fAbs = 0.0f;
                } else {
                    fAbs = 1.0f;
                }
            }
            String filterFolder = c0r31.LIZ.getFilterFolder();
            String filterFolder2 = c0r312.LIZ.getFilterFolder();
            if (fAbs == 0.0f) {
                if (c703690RcC.LJ.containsKey(filterFolder)) {
                    c703690RcC.LJJIFFI(filterFolder, 0.0f, filterFolder2);
                    c703690RcC.LIZIZ.LJIIJ(new String[]{c0r31.LIZ.getFilterFolder()});
                    c703690RcC.LJ.remove(filterFolder);
                    return;
                }
                return;
            }
            if (fAbs == 1.0f) {
                if (!c703690RcC.LJ.containsKey(filterFolder2)) {
                    return;
                }
                c703690RcC.LJJIFFI(filterFolder, 1.0f, filterFolder2);
                c703690RcC.LIZIZ.LJIIJ(new String[]{c0r312.LIZ.getFilterFolder()});
                c703690RcC.LJ.remove(filterFolder2);
                return;
            }
            if (!c703690RcC.LJ.containsKey(filterFolder)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(filterFolder);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append("leftSlidePosition");
                sb.append(":0");
                c703690RcC.LIZIZ.LJIJ(new String[]{StringBuilderCache.release(sb)});
                c703690RcC.LIZIZ.updateComposerNode(filterFolder, "Filter_intensity", c0r31.LIZIZ);
                c703690RcC.LJ.put(filterFolder, 1);
            }
            if (!c703690RcC.LJ.containsKey(filterFolder2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(filterFolder2);
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append("rightSlidePosition");
                sb2.append(":1");
                c703690RcC.LIZIZ.LJIJ(new String[]{StringBuilderCache.release(sb2)});
                c703690RcC.LIZIZ.updateComposerNode(filterFolder2, "Filter_intensity", c0r312.LIZIZ);
                c703690RcC.LJ.put(filterFolder2, 2);
            }
            c703690RcC.LJJIFFI(filterFolder, fAbs, filterFolder2);
            return;
        }
        c703690RcC.LIZIZ.setFilter(DataFunctionsKt.LIZJ(c0r31.LIZ), DataFunctionsKt.LIZJ(c0r312.LIZ), fAbs, c0r31.LIZIZ, c0r312.LIZIZ);
    }

    @Override // X.InterfaceC690560Qw7
    public final void I3(boolean z, boolean z2, boolean z3, Ratio ratio) {
        if (!this.E4 && !z) {
            return;
        }
        this.E4 = true;
        C0RAU.LIZ(this.P).I3(z, z2, z3, ratio);
    }

    @Override // X.C703870RcU
    public final int z1(C685620Qo9 c685620Qo9, Cert cert, String str, boolean z) {
        CameraVBoost.LIZ();
        this.y4 = true;
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "switchCamera handleCameraSwitch=true");
        getCameraFacing();
        AVPerformance.a.start("av_video_record_change_camera", "switchFrontRearCamera");
        return super.z1(c685620Qo9, cert, str, z);
    }

    @Override // X.C703870RcU
    public final void N0(int i, boolean z, boolean z2, float f, List<Integer> list) {
        super.N0(i, z, z2, f, list);
        CreativeMonitorExperiment.LJIIJ("zoom_info_log", new AObjectS0S0121001_15(i, z, z2, f, list, 0));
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
        C692300Qyv<Boolean> c692300Qyv = this.r4;
        Boolean bool = Boolean.TRUE;
        c692300Qyv.LJ(bool);
        if (!z) {
            this.b.LJ(bool);
        }
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [com.ss.android.ugc.aweme.shortvideo.util.RecordFirstFramePerfMobKt$provideCameraTracker$1] */
    public C703670RcA(final ObjectContainer objectContainer, final CameraComponentModel cameraComponentModel, final C0RSK c0rsk, String str, boolean z, boolean z2, boolean z3, final C0RSJ c0rsj, final boolean z4, final boolean z5, final Function0 function0) {
        C702070RZa c702070RZa = C702070RZa.LIZ;
        C703710RcE c703710RcE = C703710RcE.LIZ;
        Consumer consumer = new Consumer() { // from class: X.0RcW
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                final Integer defaultCameraFacing;
                boolean z6;
                boolean zContainsEffect;
                boolean z7;
                List<String> shootWayList;
                List<String> shootWayList2;
                final ObjectContainer objectContainer2 = objectContainer;
                C0RSK c0rsk2 = c0rsk;
                InterfaceC704850Re4 interfaceC704850Re4 = c0rsj;
                final CameraComponentModel cameraComponentModel2 = cameraComponentModel;
                Function0<Boolean> function02 = function0;
                boolean z8 = z4;
                boolean z9 = z5;
                CameraLogicComponentConfigure cameraLogicComponentConfigure = (CameraLogicComponentConfigure) obj;
                cameraLogicComponentConfigure.LIZ.LIZ = new AObjectS514S0100000_35(objectContainer2, 4);
                Activity activity = (Activity) objectContainer2.LJII(null, AppCompatActivity.class);
                Intent intent = (Intent) objectContainer2.LJII(null, Intent.class);
                boolean z10 = true;
                if (intent.hasExtra("extra_camera_facing")) {
                    int intExtra = intent.getIntExtra("extra_camera_facing", 1);
                    defaultCameraFacing = Integer.valueOf(intExtra);
                    cameraLogicComponentConfigure.LIZLLL = Integer.valueOf(intExtra);
                    intent.removeExtra("extra_camera_facing");
                } else {
                    int iLJI = C0RE4.LJI(objectContainer2);
                    if (iLJI != -1) {
                        defaultCameraFacing = Integer.valueOf(iLJI);
                        cameraLogicComponentConfigure.LIZLLL = Integer.valueOf(iLJI);
                    } else {
                        InterfaceC704850Re4 interfaceC704850Re42 = cameraLogicComponentConfigure.LJJIL;
                        if (interfaceC704850Re42 != null) {
                            defaultCameraFacing = Integer.valueOf(interfaceC704850Re42.LIZJ(true));
                        } else {
                            defaultCameraFacing = c0rsk2.getDefaultCameraFacing();
                        }
                    }
                }
                if (interfaceC704850Re4 != null) {
                    cameraLogicComponentConfigure.LJJIL = interfaceC704850Re4;
                } else {
                    cameraLogicComponentConfigure.LJJIL = new C0RSG();
                }
                C704150Rcw c704150Rcw = cameraLogicComponentConfigure.LIZ;
                c704150Rcw.LIZIZ = new Function1() { // from class: X.0RcR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        AObjectS188S0200000_16 aObjectS188S0200000_16;
                        Integer numLJIIIIZZ;
                        ObjectContainer objectContainer3 = objectContainer2;
                        Integer num = defaultCameraFacing;
                        CameraComponentModel cameraComponentModel3 = cameraComponentModel2;
                        RecorderContext recorderContext = (RecorderContext) obj2;
                        ((Activity) objectContainer3.LJII(null, AppCompatActivity.class)).getApplication();
                        if (ToolsRecordHDPhotoSwitchByTiming.LIZ()) {
                            aObjectS188S0200000_16 = new AObjectS188S0200000_16(num, objectContainer3, 4);
                        } else {
                            aObjectS188S0200000_16 = null;
                        }
                        Float fLJIIIZ = C701330RWe.LJIIIZ((ShortVideoContext) objectContainer3.LJII(null, ShortVideoContext.class));
                        ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer3.LJII(null, ShortVideoContext.class);
                        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
                        Creation creation = shortVideoContext.U6;
                        if (creation != null) {
                            numLJIIIIZZ = C701330RWe.LJIIIIZZ(creation);
                        } else {
                            numLJIIIIZZ = null;
                        }
                        C703970Rce.LIZ(cameraComponentModel3, recorderContext, new AObjectS307S0100000_16(objectContainer3, 8), aObjectS188S0200000_16, fLJIIIZ, numLJIIIIZZ);
                        ExecutorService executorService = VideoQualityWatchDog.LIZ;
                        VideoQualityWatchDog.LJIILJJIL(new RunnableC754410Tbo(recorderContext, (ShortVideoContext) objectContainer3.LJII(null, ShortVideoContext.class)));
                        if (!RecordComponentsPerfExperiment.LIZ()) {
                            AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#recordConfig");
                        }
                        return Unit.INSTANCE;
                    }
                };
                c704150Rcw.LIZJ = new AObjectS740S0100000_16(objectContainer2, 0);
                cameraLogicComponentConfigure.LJJIIJ = new InterfaceC704890Re8() { // from class: X.0Re7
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
                cameraLogicComponentConfigure.LJ = false;
                cameraLogicComponentConfigure.LJFF = true;
                cameraLogicComponentConfigure.LJI = ((Boolean) EnableOptiFakeFlash.LIZ.getValue()).booleanValue();
                cameraLogicComponentConfigure.LJIIJJI = ABManager.getInstance().getBooleanValue(true, "record_extract_config_size_experiment", 31744, false);
                cameraLogicComponentConfigure.LJIIL = ABManager.getInstance().getIntValue(true, "record_extract_config_size", 31744, 512);
                cameraLogicComponentConfigure.LJII = true;
                cameraLogicComponentConfigure.LJIIIIZZ = SettingsManager.getInstance().getBooleanValue("enable_large_matting_detect_model", false);
                cameraLogicComponentConfigure.LJIIIZ = SettingsManager.getInstance().getBooleanValue("", true);
                if (C019M.LIZ() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                cameraLogicComponentConfigure.LJIIJ = z6;
                cameraLogicComponentConfigure.LJIILIIL = SettingsManager.getInstance().getBooleanValue("enable_hq_vframe", false);
                cameraLogicComponentConfigure.LJIILJJIL = C019P.LIZ();
                cameraLogicComponentConfigure.LJIILL = ((Boolean) InfiniRecordManualRecycleFakeFrame.LIZ.getValue()).booleanValue();
                cameraLogicComponentConfigure.LJIILLIIL = ToolsRecordRatioChangeSurfaceSize.LIZ();
                cameraLogicComponentConfigure.LJIIZILJ = ((Boolean) FixDuetOriginFrameCutout.LIZ.getValue()).booleanValue();
                cameraLogicComponentConfigure.LJIJ = "extract_shot";
                cameraLogicComponentConfigure.LJIJI = true;
                cameraLogicComponentConfigure.LJJI = SettingsManager.getInstance().getIntValue("avtools_camera_focus_time_limit", CameraPositionSearchWaitTime.DEFAULT);
                cameraLogicComponentConfigure.LJJIFFI = EnableARCore.getValue();
                cameraLogicComponentConfigure.LJJII = new AObjectS25S0000000_16(2);
                cameraLogicComponentConfigure.LJJIIJZLJL = true;
                ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer2.LJII(null, ShortVideoContext.class);
                cameraLogicComponentConfigure.LJJIIZ = RecordRatioUtils.LJFF(shortVideoContext);
                cameraLogicComponentConfigure.LJIL = C0RRI.LIZIZ(activity, intent, shortVideoContext.getEditReportModel().getShootWay());
                cameraLogicComponentConfigure.LJJ = false;
                cameraLogicComponentConfigure.LJJIII = new C704120Rct(false, new AObjectS25S0000000_16(3));
                C019V.LIZ();
                cameraLogicComponentConfigure.LJJIJL = true;
                cameraLogicComponentConfigure.LJJJI = ABManager.getInstance().getBooleanValue(true, "start_preview_before_pipeline_ready", 31744, false);
                cameraLogicComponentConfigure.LJJIIZI = new AObjectS25S0000000_16(4);
                cameraLogicComponentConfigure.LJJIJ = new AObjectS496S0100000_16(shortVideoContext, 19);
                cameraLogicComponentConfigure.LJJIJIIJI = !shortVideoContext.L6;
                cameraLogicComponentConfigure.LJJIJIIJIL = ((Boolean) ToolRecordGlReadyCheckCameraOpenState.LIZ.getValue()).booleanValue();
                Lazy lazy = ToolOptEffectDelay.LIZIZ;
                if (((ToolOptEffectDelay.Config) lazy.getValue()).getEnableStrategy() > 0) {
                    RecordPresetResource recordPresetResource = shortVideoContext.L1;
                    if (recordPresetResource != null) {
                        zContainsEffect = recordPresetResource.containsEffect();
                    } else {
                        zContainsEffect = false;
                    }
                    String shootWay = shortVideoContext.getEditReportModel().getShootWay();
                    int enableStrategy = ((ToolOptEffectDelay.Config) lazy.getValue()).getEnableStrategy();
                    if (enableStrategy != 1) {
                        if (enableStrategy == 2 && shootWay != null && (((shootWayList = ((ToolOptEffectDelay.Config) lazy.getValue()).getShootWayList()) != null && shootWayList.contains(shootWay)) || ((shootWayList2 = ((ToolOptEffectDelay.Config) lazy.getValue()).getShootWayList()) != null && shootWayList2.isEmpty()))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    } else {
                        z7 = !zContainsEffect;
                    }
                    cameraLogicComponentConfigure.LJJIJIL = z7;
                }
                cameraLogicComponentConfigure.LJJIJLIJ = new AObjectS328S0200000_16(objectContainer2, shortVideoContext, 0);
                if (ToolRecordDownFps.allEnabled() || (ToolRecordDownFps.onlyStickerEnabled() && shortVideoContext.u6)) {
                    C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordFps: record fps reset : min=" + CameraFpsMin.getValue() + " ,max=" + CameraFpsMax.getValue());
                    new C802402y3(CameraFpsMin.getValue(), CameraFpsMax.getValue());
                }
                cameraLogicComponentConfigure.LJJIZ = true;
                cameraLogicComponentConfigure.LJJJJI = new AObjectS25S0000000_16(1);
                C698410RKy.LIZ(shortVideoContext, cameraLogicComponentConfigure, objectContainer2, new AObjectS25S0000000_16(5));
                Intrinsics.checkNotNullParameter(function02, "<set-?>");
                cameraLogicComponentConfigure.LJJJIL = function02;
                cameraLogicComponentConfigure.LJIJJ = z8;
                cameraLogicComponentConfigure.LJJJJIZL = ((Boolean) ToolsVqMobReportHDShot.LIZ.getValue()).booleanValue();
                cameraLogicComponentConfigure.LJIJJLI = ((Boolean) ToolsOptRedundantStopPreview.LIZ.getValue()).booleanValue();
                if ((!((Boolean) ToolsRecordHDPhotoOnlyMainShoot.LIZ.getValue()).booleanValue() || !z9 || !ToolsRecordTakePhotoHd.LIZ()) && !ToolsRecordTakePhotoHd.LIZ()) {
                    z10 = false;
                }
                cameraLogicComponentConfigure.LJJJJJ = z10;
                Pair<Integer, Integer> pairLIZ = ToolsRecordTakePhotoHDResolution.LIZ();
                cameraLogicComponentConfigure.LJJJJJL = new VESize(pairLIZ.getFirst().intValue(), pairLIZ.getSecond().intValue());
                cameraLogicComponentConfigure.LJJJJL = new AObjectS496S0100000_16(objectContainer2, 13);
                cameraLogicComponentConfigure.LJJJJLI = new AObjectS287S0000000_16(0);
                C701330RWe.LJJ(shortVideoContext);
            }
        };
        C2317371Fga.LJ();
        super(objectContainer, cameraComponentModel, c0rsk, c702070RZa, c703710RcE, consumer, new C703800RcN(z2), new InterfaceC1761530vpc() { // from class: com.ss.android.ugc.aweme.shortvideo.util.RecordFirstFramePerfMobKt$provideCameraTracker$1
            @Override // X.InterfaceC1764540vuT
            public final void LIZIZ(String... step) {
                Intrinsics.checkNotNullParameter(step, "step");
                if (ArraysKt___ArraysKt.contains(step, "ve_recorder_init")) {
                    PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(335));
                }
            }

            @Override // X.InterfaceC1764540vuT
            public final void LIZ(String... step) {
                Intrinsics.checkNotNullParameter(step, "step");
                if (ArraysKt___ArraysKt.contains(step, "ve_recorder_start_to_surface_create")) {
                    PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(332));
                } else if (ArraysKt___ArraysKt.contains(step, "ve_recorder_init")) {
                    PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(333));
                } else {
                    if (!ArraysKt___ArraysKt.contains(step, "camera_start_preview")) {
                        return;
                    }
                    PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(334));
                }
            }
        }, RecordFirstFramePerfMobKt.LIZ());
        this.o4 = new C0QQM();
        this.p4 = null;
        this.q4 = null;
        this.r4 = new C692300Qyv<>(Boolean.FALSE);
        this.s4 = -1L;
        this.u4 = null;
        this.x4 = true;
        this.y4 = false;
        this.z4 = Float.valueOf(0.0f);
        this.A4 = true;
        this.B4 = true;
        this.C4 = false;
        this.D4 = null;
        this.E4 = false;
        this.F4 = null;
        this.G4 = new C694510R5y<>();
        new C694510R5y();
        this.H4 = new C694510R5y<>();
        this.I4 = new C694510R5y<>();
        this.J4 = new MutableLiveData<>();
        this.K4 = new MutableLiveData<>();
        this.L4 = new MutableLiveData<>();
        this.M4 = null;
        this.n4 = new C703690RcC(this.R);
        this.t4 = str;
        this.v4 = z;
        this.w4 = z3;
        this.D4 = (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class);
        this.v2.getEffectController().enableEffect(SettingsManager.getInstance().getBooleanValue("enable_use_effect", true));
    }
}
