package X;

import android.content.Context;
import android.hardware.Camera;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.0wEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776950wEU implements InterfaceC1777050wEe {
    public static final TokenCert LIZ = TokenCert.with("bpea-live_camerachecker_check_camara");

    public static boolean LIZIZ(Cert cert) throws NoSuchFieldException {
        Field declaredField;
        try {
            Camera cameraLIZJ = LIZJ(cert);
            if (cameraLIZJ != null) {
                try {
                    declaredField = cameraLIZJ.getClass().getDeclaredField("mHasPermission");
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.che.cam7", "chcam", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    C1EWE.LIZLLL("CameraChecker", null, e);
                    declaredField = null;
                }
                if (declaredField == null) {
                    return true;
                }
                try {
                    declaredField.setAccessible(true);
                    return declaredField.getBoolean(cameraLIZJ);
                } catch (IllegalAccessException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.com.per.che.cam7", "chcam", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    C1EWE.LIZLLL("CameraChecker", null, e2);
                    return true;
                } finally {
                    C837250Wm8.LIZ(cameraLIZJ, cert);
                }
            }
            return false;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.com.per.che.cam7", "gfrocam", "java/lang/Exception", ProfileManager.VERSION);
            C1EWE.LIZLLL("CameraChecker", null, e3);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r2 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        r2.setParameters(r2.getParameters());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.a.g.com.per.che.cam7", "gcam", "java/lang/RuntimeException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        X.C837250Wm8.LIZ(r2, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        r2 = com.bytedance.bpea.entry.api.camera.Camera1Entry.Companion.open(r2, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.hardware.Camera LIZJ(com.bytedance.bpea.basics.Cert r8) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "gcam"
            java.lang.String r4 = "c.b.a.g.com.per.che.cam7"
            int r7 = android.hardware.Camera.getNumberOfCameras()
            r2 = 0
        Lb:
            r3 = 0
            if (r2 >= r7) goto L4b
            android.hardware.Camera$CameraInfo r0 = new android.hardware.Camera$CameraInfo
            r0.<init>()
            android.hardware.Camera.getCameraInfo(r2, r0)
            int r1 = r0.facing
            r0 = 1
            if (r1 == r0) goto L20
            if (r7 == r0) goto L20
            int r2 = r2 + 1
            goto Lb
        L20:
            com.bytedance.bpea.entry.api.camera.Camera1Entry$Companion r0 = com.bytedance.bpea.entry.api.camera.Camera1Entry.Companion     // Catch: java.lang.Exception -> L33 java.lang.RuntimeException -> L3f
            android.hardware.Camera r2 = r0.open(r2, r8)     // Catch: java.lang.Exception -> L33 java.lang.RuntimeException -> L3f
            if (r2 == 0) goto L32
            android.hardware.Camera$Parameters r0 = r2.getParameters()     // Catch: java.lang.RuntimeException -> L30 java.lang.Exception -> L33
            r2.setParameters(r0)     // Catch: java.lang.RuntimeException -> L30 java.lang.Exception -> L33
            goto L32
        L30:
            r1 = move-exception
            goto L41
        L32:
            return r2
        L33:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            java.lang.String r0 = "CameraChecker"
            X.C1EWE.LIZLLL(r0, r3, r1)
            return r3
        L3f:
            r1 = move-exception
            r2 = r3
        L41:
            java.lang.String r0 = "java/lang/RuntimeException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            if (r2 == 0) goto L4b
            X.C837250Wm8.LIZ(r2, r8)
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1776950wEU.LIZJ(com.bytedance.bpea.basics.Cert):android.hardware.Camera");
    }

    @Override // X.InterfaceC1777050wEe
    public final boolean LIZ(Context context, String str) {
        return LIZIZ(LIZ);
    }
}
