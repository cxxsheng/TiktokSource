package X;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Size;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonCamera;
import com.tt.miniapp.component.nativeview.canvas.AbsCameraInPage;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781890wMS implements KryptonCamera, AbsCameraInPage {
    public BdpAppContext LIZ;
    public Camera LIZIZ;
    public int LIZJ = -1;
    public Integer LIZLLL;
    public boolean LJ;
    public Size LJFF;
    public boolean LJI;
    public Camera.CameraInfo LJII;

    public final BdpAppContext LIZ() {
        return this.LIZ;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCameraInPage
    public Integer pageID() {
        return this.LIZLLL;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void focus() {
        Camera camera;
        if (this.LJ && (camera = this.LIZIZ) != null) {
            camera.autoFocus(null);
        }
    }

    @Override // com.lynx.canvas.KryptonCamera
    public int getHeight() {
        Size size = this.LJFF;
        if (size != null) {
            return size.getHeight();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public int getWidth() {
        Size size = this.LJFF;
        if (size != null) {
            return size.getWidth();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void release() {
        CanvasRendererService canvasRendererService;
        AbsCanvasRenderer canvasRender;
        pause();
        BdpAppContext bdpAppContext = this.LIZ;
        if (bdpAppContext != null && (canvasRendererService = (CanvasRendererService) bdpAppContext.getService(CanvasRendererService.class)) != null && (canvasRender = canvasRendererService.getCanvasRender(null)) != null) {
            canvasRender.removeCamera(this);
        }
        this.LIZ = null;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void pause() {
        if (!this.LJ) {
            return;
        }
        Camera camera = this.LIZIZ;
        if (camera != null) {
            Intrinsics.checkNotNull(camera);
            camera.stopPreview();
            this.LJ = false;
            Camera camera2 = this.LIZIZ;
            Intrinsics.checkNotNull(camera2);
            camera2.lock();
            BdpBpeaCameraService bdpBpeaCameraService = (BdpBpeaCameraService) BdpManager.getInst().getService(BdpBpeaCameraService.class);
            Camera camera3 = this.LIZIZ;
            Intrinsics.checkNotNull(camera3);
            bdpBpeaCameraService.releaseCamera(camera3, "bpea-miniapp_sonic_camera_open");
            this.LIZIZ = null;
        }
        this.LJI = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    @Override // com.lynx.canvas.KryptonCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void play() {
        /*
            r5 = this;
            android.hardware.Camera r4 = r5.LIZIZ
            if (r4 == 0) goto L7a
            android.hardware.Camera$CameraInfo r2 = r5.LJII
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.app.Application r1 = r0.getApplicationContext()
            java.lang.String r0 = "window"
            java.lang.Object r1 = r1.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.view.Display r0 = r1.getDefaultDisplay()
            int r1 = r0.getRotation()
            r3 = 1
            if (r1 == 0) goto L89
            if (r1 == r3) goto L86
            r0 = 2
            if (r1 == r0) goto L83
            r0 = 3
            if (r1 != r0) goto L89
            r1 = 270(0x10e, float:3.78E-43)
        L35:
            int r0 = r2.facing
            if (r0 != r3) goto L7b
            int r0 = r2.orientation
            int r0 = r0 + r1
            int r0 = r0 % 360
            int r0 = 360 - r0
            int r0 = r0 % 360
        L42:
            r4.setDisplayOrientation(r0)
            android.hardware.Camera$Parameters r2 = r4.getParameters()
            android.util.Size r0 = r5.LJFF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getHeight()
            android.util.Size r0 = r5.LJFF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getWidth()
            r2.setPreviewSize(r1, r0)
            r0 = 17
            r2.setPreviewFormat(r0)
            java.util.List r0 = r2.getSupportedFocusModes()
            java.lang.String r1 = "continuous-video"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L72
            r2.setFocusMode(r1)
        L72:
            r4.setParameters(r2)
            r4.startPreview()
            r5.LJ = r3
        L7a:
            return
        L7b:
            int r0 = r2.orientation
            int r0 = r0 - r1
            int r0 = r0 + 360
            int r0 = r0 % 360
            goto L42
        L83:
            r1 = 180(0xb4, float:2.52E-43)
            goto L35
        L86:
            r1 = 90
            goto L35
        L89:
            r1 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1781890wMS.play():void");
    }

    public final void LIZIZ(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    public C1781890wMS(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void setupPreviewTexture(SurfaceTexture surfaceTexture) throws IOException {
        try {
            Camera camera = this.LIZIZ;
            if (camera != null) {
                camera.setPreviewTexture(surfaceTexture);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.kry", "set3pre4tex", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("setupPreviewTexture failed, reason: " + e, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f1  */
    @Override // com.lynx.canvas.KryptonCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean requestWithConfig(com.lynx.canvas.KryptonCamera.Config r16) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1781890wMS.requestWithConfig(com.lynx.canvas.KryptonCamera$Config):boolean");
    }
}
