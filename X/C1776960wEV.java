package X;

import android.content.Context;
import android.hardware.Camera;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.0wEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776960wEV implements InterfaceC1777000wEZ {
    public static final TokenCert LIZ = TokenCert.with("bpea-live_camerachecker_check_camara");

    public static boolean LIZIZ(TokenCert tokenCert) throws NoSuchFieldException {
        Field declaredField = null;
        try {
            Camera cameraLIZJ = LIZJ(tokenCert);
            if (cameraLIZJ != null) {
                try {
                    declaredField = cameraLIZJ.getClass().getDeclaredField("mHasPermission");
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.che.cam7", "chcam", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    ALogger.e("CameraChecker", e);
                }
                try {
                    if (declaredField == null) {
                        return true;
                    }
                    declaredField.setAccessible(true);
                    return declaredField.getBoolean(cameraLIZJ);
                } catch (IllegalAccessException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.co.per.che.cam7", "chcam", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    ALogger.e("CameraChecker", e2);
                    return true;
                } finally {
                    C837240Wm7.LIZJ(cameraLIZJ, tokenCert);
                }
            }
            return false;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.co.per.che.cam7", "gfrocam", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("CameraChecker", e3);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r2 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r2.setParameters(r2.getParameters());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.a.l.co.per.che.cam7", "gcam", "java/lang/RuntimeException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        X.C837240Wm7.LIZJ(r2, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        r2 = X.C837240Wm7.LIZIZ(r2, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.hardware.Camera LIZJ(com.bytedance.bpea.cert.token.TokenCert r8) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "gcam"
            java.lang.String r5 = "c.b.a.l.co.per.che.cam7"
            int r4 = android.hardware.Camera.getNumberOfCameras()
            r2 = 0
        Lb:
            r3 = 0
            if (r2 >= r4) goto L49
            android.hardware.Camera$CameraInfo r0 = new android.hardware.Camera$CameraInfo
            r0.<init>()
            android.hardware.Camera.getCameraInfo(r2, r0)
            int r1 = r0.facing
            r0 = 1
            if (r1 == r0) goto L20
            if (r4 == r0) goto L20
            int r2 = r2 + 1
            goto Lb
        L20:
            android.hardware.Camera r2 = X.C837240Wm7.LIZIZ(r2, r8)     // Catch: java.lang.Exception -> L31 java.lang.RuntimeException -> L3d
            if (r2 == 0) goto L30
            android.hardware.Camera$Parameters r0 = r2.getParameters()     // Catch: java.lang.RuntimeException -> L2e java.lang.Exception -> L31
            r2.setParameters(r0)     // Catch: java.lang.RuntimeException -> L2e java.lang.Exception -> L31
            goto L30
        L2e:
            r1 = move-exception
            goto L3f
        L30:
            return r2
        L31:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            java.lang.String r0 = "CameraChecker"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            return r3
        L3d:
            r1 = move-exception
            r2 = r3
        L3f:
            java.lang.String r0 = "java/lang/RuntimeException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            if (r2 == 0) goto L49
            X.C837240Wm7.LIZJ(r2, r8)
        L49:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1776960wEV.LIZJ(com.bytedance.bpea.cert.token.TokenCert):android.hardware.Camera");
    }

    @Override // X.InterfaceC1777000wEZ
    public final boolean LIZ(Context context, String str) {
        return LIZIZ(LIZ);
    }
}
