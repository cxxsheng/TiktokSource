package X;

import Y.AObjectS287S0000000_16;
import Y.AObjectS307S0100000_16;
import Y.AObjectS64S1200000_16;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VESize;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766180vx7 {
    public static volatile VECameraCapture LIZ;
    public static volatile C1766300vxJ LIZIZ;
    public static volatile C1766200vx9 LIZJ;
    public static volatile C1765320vvj LIZLLL;
    public static volatile PthreadTimer LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;

    public static boolean LIZIZ() {
        C1766200vx9 c1766200vx9 = LIZJ;
        if (c1766200vx9 != null) {
            return c1766200vx9.LJ.get();
        }
        return false;
    }

    public static boolean LJ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCapturePreOpener:needAdaptPreOpen=");
        sb.append(LJFF);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return LJFF;
    }

    @JvmStatic
    public static final synchronized void LIZ() {
        if (LIZ == null) {
            LJI = true;
        } else {
            VECameraCapture vECameraCapture = LIZ;
            if (vECameraCapture != null) {
                vECameraCapture.close();
            }
            VECameraCapture vECameraCapture2 = LIZ;
            if (vECameraCapture2 != null) {
                vECameraCapture2.destroy();
            }
            LIZ = null;
        }
        VERecordPreInitManager.LIZ.LIZLLL(true);
    }

    @JvmStatic
    public static final synchronized void LIZLLL() {
        LJFF = false;
        LJI = true;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCapturePreOpener:markPreOpenRoutineOver#needAdaptPreOpen=");
        sb.append(LJFF);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final synchronized VECameraCapture LJFF() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCapturePreOpener:popCameraCapture ");
        sb.append(LIZ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (LIZ == null) {
            LJI = true;
            return null;
        }
        VECameraCapture vECameraCapture = LIZ;
        LIZ = null;
        return vECameraCapture;
    }

    @JvmStatic
    public static final synchronized void LIZJ(C698090RJs cameraContext, int i, TokenCert tokenCert, boolean z, boolean z2, Pair takeHDPhotoResolution, AObjectS64S1200000_16 aObjectS64S1200000_16, boolean z3, AObjectS287S0000000_16 aObjectS287S0000000_16, AObjectS307S0100000_16 aObjectS307S0100000_16, C0QN7 c0qn7) {
        VESize.Ratio ratio;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(cameraContext, "cameraContext");
        Intrinsics.checkNotNullParameter(takeHDPhotoResolution, "takeHDPhotoResolution");
        if (LIZ != null) {
            CukaieManifest.LJFF().i("CameraCapturePreOpener:initAndOpen#init twice");
            return;
        }
        if (tokenCert == null) {
            return;
        }
        boolean z6 = false;
        if (LJI) {
            CukaieManifest.LJFF().i("CameraCapturePreOpener:initAndOpen#cancelLastPreOpen");
            LJI = false;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c0qn7 != null) {
            c0qn7.invoke(2147473566, 0, null, Long.valueOf(jCurrentTimeMillis));
        }
        VECameraCapture vECameraCapture = new VECameraCapture();
        if (vECameraCapture.LJJIIJ() != 0) {
            CukaieManifest.LJFF().i("CameraCapturePreOpener:initAndOpen#is open, need not open");
            return;
        }
        LIZIZ = new C1766300vxJ();
        LIZJ = new C1766200vx9(c0qn7);
        int i2 = 2;
        if (cameraContext.LIZJ().length != 2) {
            ratio = VESize.Ratio.RATIO_16_9;
        } else {
            float f = r8[0] / r8[1];
            if (f == 1.0f) {
                ratio = VESize.Ratio.RATIO_1_1;
            } else if (f == 0.75f) {
                ratio = VESize.Ratio.RATIO_4_3;
            } else if (aObjectS64S1200000_16 != null && ((Boolean) aObjectS64S1200000_16.invoke(Unit.INSTANCE)).booleanValue()) {
                ratio = VESize.Ratio.RATIO_4_3;
            } else {
                ratio = VESize.Ratio.RATIO_16_9;
            }
        }
        LIZLLL = new C1765320vvj(takeHDPhotoResolution, ratio, i, aObjectS287S0000000_16);
        LJFF = true;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCapturePreOpener:initAndOpen#needAdaptPreOpen=");
        sb.append(LJFF);
        sb.append(", time=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        VECameraSettings vECameraSettingsLIZ = C705420Rez.LIZ(cameraContext, null);
        if (i == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        VECameraSettings.Builder builder = new VECameraSettings.Builder(vECameraSettingsLIZ);
        if (z4) {
            if (!C704230Rd4.LJIIJ(C704300RdB.LIZIZ())) {
                i2 = 0;
            }
        } else {
            i2 = 1;
        }
        builder.setCameraFacing(C1766880vyF.LIZ(i2));
        if (VEConfigCenter.getInstance().getValue("ve_camera_stablization", -1) != 1) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z4 && z5) {
            z6 = true;
        }
        builder.setCameraAntiShake(z6);
        if (z && z3) {
            builder.setEnableTakePicture4VideoMode(true);
            if (!z2) {
                builder.setEnableCamera2Zsl(true);
            } else {
                builder.setEnableZslStrategy(true);
            }
        }
        VECameraSettings vECameraSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        vECameraCapture.init(C704300RdB.LIZIZ(), vECameraSettingsBuild);
        C1766300vxJ c1766300vxJ = LIZIZ;
        Intrinsics.checkNotNull(c1766300vxJ);
        vECameraCapture.setZoomListener(c1766300vxJ);
        C1766200vx9 c1766200vx9 = LIZJ;
        Intrinsics.checkNotNull(c1766200vx9);
        vECameraCapture.setCameraStateListener(c1766200vx9);
        if (z) {
            C1765320vvj c1765320vvj = LIZLLL;
            Intrinsics.checkNotNull(c1765320vvj);
            vECameraCapture.i = c1765320vvj;
        }
        C1766200vx9 c1766200vx92 = LIZJ;
        if (c1766200vx92 != null) {
            c1766200vx92.LIZLLL = vECameraCapture;
        }
        C1765320vvj c1765320vvj2 = LIZLLL;
        int iLJJIJ = vECameraCapture.LJJIJ(tokenCert);
        if (aObjectS307S0100000_16 != null) {
            aObjectS307S0100000_16.invoke(vECameraCapture);
        }
        LIZ = vECameraCapture;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CameraCapturePreOpener:initAndOpen#pre open result:");
        sb2.append(iLJJIJ);
        sb2.append(" thread=");
        sb2.append(ThreadMethodProxy.currentThread().getName());
        sb2.append(" time=");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
        LJ = new PthreadTimer("CameraCapturePreOpener");
        PthreadTimer pthreadTimer = LJ;
        if (pthreadTimer != null) {
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0vx5
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public static void LIZ() {
                    boolean z7;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("CameraCapturePreOpener: not need open ,");
                    if (C1766180vx7.LIZ == null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    sb3.append(z7);
                    String strRelease = StringBuilderCache.release(sb3);
                    C705580RfF.LIZ.logE(strRelease);
                    C704300RdB.LIZJ().getClass();
                    EnsureManager.ensureNotReachHere(strRelease);
                    VECameraCapture vECameraCapture2 = C1766180vx7.LIZ;
                    if (vECameraCapture2 != null) {
                        vECameraCapture2.close();
                    }
                    VECameraCapture vECameraCapture3 = C1766180vx7.LIZ;
                    if (vECameraCapture3 != null) {
                        vECameraCapture3.destroy();
                    }
                    C1766180vx7.LIZ = null;
                    C1766180vx7.LJ = null;
                    VERecordPreInitManager.LIZ.LIZLLL(true);
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }
}
