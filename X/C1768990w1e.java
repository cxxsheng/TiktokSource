package X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0w1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768990w1e {
    public static void LIZ(Object obj, final CameraDevice cameraDevice, final AtomicBoolean atomicBoolean) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check privacy, Camera close, cameraDevice:");
        sb.append(cameraDevice);
        C1766350vxO.LIZLLL("TECamera2PolicyAdapter", StringBuilderCache.release(sb));
        C1768300w0X.LIZ("TECamera2PolicyAdapter-closeCamera");
        C1764250vu0.LIZ().getClass();
        VEPrivacyCertCheckEntry.Camera.close((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker() { // from class: X.0iXz
            /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
            @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke() {
                /*
                    r21 = this;
                    r1 = r21
                    java.util.concurrent.atomic.AtomicBoolean r0 = r1
                    android.hardware.camera2.CameraDevice r7 = r2
                    if (r0 == 0) goto L18
                    r1 = 1
                    boolean r1 = r0.getAndSet(r1)
                    if (r1 == 0) goto L18
                    java.lang.String r1 = "TECamera2PolicyAdapter"
                    java.lang.String r0 = "Skip close cause by is closing"
                    X.C1766350vxO.LJ(r1, r0)
                L16:
                    r0 = 0
                    return r0
                L18:
                    r2 = 100201(0x18769, float:1.40412E-40)
                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
                    r11 = 0
                    if (r1 != 0) goto L7e
                    java.lang.Object[] r8 = new java.lang.Object[r11]
                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
                    if (r1 != 0) goto L7e
                    com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r3.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r1 = "()V"
                    r10.<init>(r11, r1)
                    r1 = -763338377(0xffffffffd2806177, float:-2.75695501E11)
                    r10.setHashTokenValue(r1)
                    r10.psm = r11
                    r4 = 100201(0x18769, float:1.40412E-40)
                    java.lang.String r5 = "android/hardware/camera2/CameraDevice"
                    java.lang.String r6 = "close"
                    java.lang.String r9 = "void"
                    com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                    boolean r1 = r2.isIntercept()
                    if (r1 == 0) goto L65
                    r4 = 100201(0x18769, float:1.40412E-40)
                    java.lang.String r5 = "android/hardware/camera2/CameraDevice"
                    java.lang.String r6 = "close"
                    java.lang.Object r9 = r2.getReturnValue()
                    r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                L5f:
                    if (r0 == 0) goto L16
                    r0.set(r11)
                    goto L16
                L65:
                    r7.close()
                    r13 = 100201(0x18769, float:1.40412E-40)
                    java.lang.String r14 = "android/hardware/camera2/CameraDevice"
                    java.lang.String r15 = "close"
                    r18 = 0
                    r20 = 1
                    r12 = r3
                    r16 = r7
                    r17 = r8
                    r19 = r10
                    r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
                    goto L5f
                L7e:
                    r7.close()
                    goto L5f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1250880iXz.invoke():java.lang.Object");
            }
        });
        C1768300w0X.LIZIZ();
    }

    public static void LIZIZ(Object obj, final CameraManager cameraManager, final String str, final C1768870w1S c1768870w1S, final Handler handler) {
        C1766350vxO.LIZLLL("TECamera2PolicyAdapter", "check privacy, Camera open");
        C1768300w0X.LIZ("TECamera2PolicyAdapter-openCamera");
        C1764250vu0.LIZ().getClass();
        try {
            VEPrivacyCertCheckEntry.Camera.open((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker<Object>() { // from class: X.0w2J
                @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                public final Object invoke() throws CameraAccessException {
                    CameraManager cameraManager2 = cameraManager;
                    String str2 = str;
                    CameraDevice.StateCallback stateCallback = c1768870w1S;
                    Handler handler2 = handler;
                    if (stateCallback != null) {
                        CallbackContextCarrier.captureAndSet(stateCallback);
                    }
                    if (!HeliosOptimize.shouldSkip(100206, cameraManager2)) {
                        Object[] objArr = {str2, stateCallback, handler2};
                        if (!HeliosOptimize.shouldSkip(100206, cameraManager2, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
                            extraInfo.setHashTokenValue(-729289577);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager2, objArr, "void", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                return null;
                            }
                            cameraManager2.openCamera(str2, stateCallback, handler2);
                            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager2, objArr, null, extraInfo, true);
                            return null;
                        }
                    }
                    cameraManager2.openCamera(str2, stateCallback, handler2);
                    return null;
                }
            });
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.tec3", "opcam", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1766350vxO.LIZJ("TECamera2PolicyAdapter", "Exception occur:", e);
        }
        C1768300w0X.LIZIZ();
    }
}
