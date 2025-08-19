package X;

import android.content.Context;
import android.hardware.Camera;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.journeyapps.barcodescanner.camera.CameraSettings;

/* renamed from: X.0wB8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774870wB8 {
    public Camera LIZ;
    public Camera.CameraInfo LIZIZ;
    public C1774880wB9 LIZJ;
    public C1774920wBD LIZLLL;
    public boolean LJ;
    public String LJFF;
    public C1775040wBP LJII;
    public C1775060wBR LJIIIIZZ;
    public C1775060wBR LJIIIZ;
    public final Context LJIIJJI;
    public CameraSettings LJI = new CameraSettings();
    public int LJIIJ = -1;
    public final C1774940wBF LJIIL = new C1774940wBF(this);

    public final void LJFF() {
        Camera camera = this.LIZ;
        if (camera != null && !this.LJ) {
            camera.startPreview();
            this.LJ = true;
            this.LIZJ = new C1774880wB9(this.LIZ, this.LJI);
            Context context = this.LJIIJJI;
            CameraSettings cameraSettings = this.LJI;
            this.LIZLLL = new C1774920wBD(context, this, cameraSettings);
            cameraSettings.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r11 = this;
            android.hardware.Camera r6 = r11.LIZ
            if (r6 == 0) goto L50
            r2 = 100101(0x18705, float:1.40271E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L61
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L61
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = 72561329(0x45332b1, float:2.4826207E-36)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 100101(0x18705, float:1.40271E-40)
            java.lang.String r4 = "android/hardware/Camera"
            java.lang.String r5 = "release"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L51
            r3 = 100101(0x18705, float:1.40271E-40)
            java.lang.String r4 = "android/hardware/Camera"
            java.lang.String r5 = "release"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
        L4d:
            r0 = 0
            r11.LIZ = r0
        L50:
            return
        L51:
            r6.release()
            r3 = 100101(0x18705, float:1.40271E-40)
            java.lang.String r4 = "android/hardware/Camera"
            java.lang.String r5 = "release"
            r8 = 0
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L4d
        L61:
            r6.release()
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774870wB8.LIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0024 A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x0006, B:16:0x001e, B:18:0x0024, B:19:0x002d, B:20:0x0033), top: B:35:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033 A[Catch: Exception -> 0x003b, TRY_LEAVE, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x0006, B:16:0x001e, B:18:0x0024, B:19:0x002d, B:20:0x0033), top: B:35:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            android.hardware.Camera r5 = r6.LIZ
            if (r5 == 0) goto L65
            r4 = 0
            r3 = 1
            X.0wBP r0 = r6.LJII     // Catch: java.lang.Exception -> L3b
            int r1 = r0.LIZIZ     // Catch: java.lang.Exception -> L3b
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L1a
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 != r0) goto L1d
            r2 = 270(0x10e, float:3.78E-43)
            goto L1e
        L17:
            r2 = 180(0xb4, float:2.52E-43)
            goto L1e
        L1a:
            r2 = 90
            goto L1e
        L1d:
            r2 = 0
        L1e:
            android.hardware.Camera$CameraInfo r1 = r6.LIZIZ     // Catch: java.lang.Exception -> L3b
            int r0 = r1.facing     // Catch: java.lang.Exception -> L3b
            if (r0 != r3) goto L33
            int r0 = r1.orientation     // Catch: java.lang.Exception -> L3b
            int r0 = r0 + r2
            int r0 = r0 % 360
            int r0 = 360 - r0
            int r0 = r0 % 360
        L2d:
            r6.LJIIJ = r0     // Catch: java.lang.Exception -> L3b
            r5.setDisplayOrientation(r0)     // Catch: java.lang.Exception -> L3b
            goto L3b
        L33:
            int r0 = r1.orientation     // Catch: java.lang.Exception -> L3b
            int r0 = r0 - r2
            int r0 = r0 + 360
            int r0 = r0 % 360
            goto L2d
        L3b:
            r6.LIZLLL(r4)     // Catch: java.lang.Exception -> L3f
            goto L42
        L3f:
            r6.LIZLLL(r3)     // Catch: java.lang.Exception -> L42
        L42:
            android.hardware.Camera r0 = r6.LIZ
            android.hardware.Camera$Parameters r0 = r0.getParameters()
            android.hardware.Camera$Size r0 = r0.getPreviewSize()
            if (r0 != 0) goto L59
            X.0wBR r0 = r6.LJIIIIZZ
            r6.LJIIIZ = r0
        L52:
            X.0wBF r1 = r6.LJIIL
            X.0wBR r0 = r6.LJIIIZ
            r1.b = r0
            return
        L59:
            X.0wBR r2 = new X.0wBR
            int r1 = r0.width
            int r0 = r0.height
            r2.<init>(r1, r0)
            r6.LJIIIZ = r2
            goto L52
        L65:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Camera not open"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774870wB8.LIZIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r12 = this;
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = r12.LJI
            int r0 = r0.LIZ
            int r2 = X.C1770540w49.LIZ(r0)
            r0 = -1
            if (r2 != r0) goto L23
            r9 = 0
        Lc:
            r12.LIZ = r9
            if (r9 == 0) goto L93
            com.journeyapps.barcodescanner.camera.CameraSettings r0 = r12.LJI
            int r0 = r0.LIZ
            int r1 = X.C1770540w49.LIZ(r0)
            android.hardware.Camera$CameraInfo r0 = new android.hardware.Camera$CameraInfo
            r0.<init>()
            r12.LIZIZ = r0
            android.hardware.Camera.getCameraInfo(r1, r0)
            return
        L23:
            java.lang.Class<android.hardware.Camera> r0 = android.hardware.Camera.class
            r3 = 100100(0x18704, float:1.4027E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r0)
            if (r0 != 0) goto L8d
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r8[r1] = r0
            java.lang.Class<android.hardware.Camera> r0 = android.hardware.Camera.class
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r0, r8)
            if (r0 != 0) goto L8d
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Landroid/hardware/Camera;"
            r10.<init>(r1, r0)
            r0 = 977608411(0x3a451edb, float:7.5195514E-4)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 100100(0x18704, float:1.4027E-40)
            java.lang.String r5 = "android/hardware/Camera"
            java.lang.String r6 = "open"
            java.lang.Class<android.hardware.Camera> r7 = android.hardware.Camera.class
            java.lang.String r9 = "android.hardware.Camera"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7e
            java.lang.String r5 = "android/hardware/Camera"
            java.lang.String r6 = "open"
            java.lang.Class<android.hardware.Camera> r7 = android.hardware.Camera.class
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r9 = r1.getReturnValue()
            android.hardware.Camera r9 = (android.hardware.Camera) r9
            goto Lc
        L7e:
            android.hardware.Camera r9 = android.hardware.Camera.open(r2)
            java.lang.String r5 = "android/hardware/Camera"
            java.lang.String r6 = "open"
            java.lang.Class<android.hardware.Camera> r7 = android.hardware.Camera.class
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto Lc
        L8d:
            android.hardware.Camera r9 = android.hardware.Camera.open(r2)
            goto Lc
        L93:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Failed to open camera"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774870wB8.LIZJ():void");
    }

    public C1774870wB8(Context context) {
        this.LJIIJJI = context;
    }

    public final void LJ(boolean z) {
        boolean z2;
        String flashMode;
        Camera camera = this.LIZ;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters != null && (flashMode = parameters.getFlashMode()) != null && ("on".equals(flashMode) || "torch".equals(flashMode))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                C1774880wB9 c1774880wB9 = this.LIZJ;
                if (c1774880wB9 != null) {
                    c1774880wB9.LIZ = true;
                    c1774880wB9.LIZIZ = false;
                    QmiHandler.removeMessages2(c1774880wB9.LJ, 1);
                    if (c1774880wB9.LIZJ) {
                        try {
                            c1774880wB9.LIZLLL.cancelAutoFocus();
                        } catch (RuntimeException unused) {
                        }
                    }
                }
                Camera.Parameters parameters2 = this.LIZ.getParameters();
                C1769450w2O.LIZIZ(parameters2, z);
                this.LJI.getClass();
                this.LIZ.setParameters(parameters2);
                C1774880wB9 c1774880wB92 = this.LIZJ;
                if (c1774880wB92 != null) {
                    c1774880wB92.LIZ = false;
                    if (c1774880wB92.LIZJ && !c1774880wB92.LIZIZ) {
                        try {
                            c1774880wB92.LIZLLL.autoFocus(c1774880wB92.LJFF);
                            c1774880wB92.LIZIZ = true;
                        } catch (RuntimeException unused2) {
                            c1774880wB92.LIZ();
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r1 == null) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0 A[EDGE_INSN: B:78:0x00d0->B:45:0x00d0 BREAK  A[LOOP:0: B:36:0x00a5->B:81:0x00a5], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r11) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774870wB8.LIZLLL(boolean):void");
    }
}
