package X;

import android.graphics.Matrix;
import android.hardware.camera2.CameraManager;
import android.media.ImageReader;
import android.view.Surface;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wNW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1782550wNW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Camera a;

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        this.a.LIZLLL();
        Surface surface = this.a.k;
        if (surface != null) {
            surface.release();
        }
        Camera camera = this.a;
        camera.j.setDefaultBufferSize(camera.f.getWidth(), camera.f.getHeight());
        camera.k = new Surface(camera.j);
        Camera camera2 = this.a;
        float f2 = camera2.l;
        float f3 = camera2.f8296m;
        float f4 = 1.0f;
        float f5 = (f2 * 1.0f) / f3;
        float height = camera2.f.getHeight();
        float width = camera2.f.getWidth();
        if (f5 < (height * 1.0f) / width) {
            f4 = ((f3 / width) * height) / f2;
            f = 1.0f;
        } else {
            f = ((f2 / height) * width) / f3;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f4, f, (int) (f2 / 2.0f), (int) (f3 / 2.0f));
        camera2.i.setTransform(matrix);
        AppBrandLogger.d("tmg_Camera", "viewW:", Float.valueOf(f2), "viewH:", Float.valueOf(f3), "resW:", Float.valueOf(height), "resH:", Float.valueOf(width), "scaleX:", Float.valueOf(f4), "scaleY:", Float.valueOf(f));
        BdpHandler bdpHandler = this.a.w;
        if (bdpHandler != null) {
            AsyncStackHandler.postAtFrontOfQueue(bdpHandler, new Runnable() { // from class: X.0wNT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Camera camera3 = this.a.a;
                        ImageReader imageReader = camera3.o;
                        if (imageReader != null) {
                            imageReader.close();
                            camera3.o = null;
                        }
                        Camera camera4 = this.a.a;
                        ImageReader imageReaderNewInstance = ImageReader.newInstance(camera4.f.getWidth(), camera4.f.getHeight(), 35, 2);
                        camera4.o = imageReaderNewInstance;
                        imageReaderNewInstance.setOnImageAvailableListener(camera4.A, camera4.w);
                        camera4.p = camera4.o.getSurface();
                        AppBrandLogger.d("tmg_Camera", "calling open camera to camera manager, cameraId: ", Integer.valueOf(this.a.a.s));
                        CameraManager cameraManager = this.a.a.r;
                        if (cameraManager != null) {
                            IPrivacyCamera cameraDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getCameraDelegate();
                            String string = Integer.toString(this.a.a.s);
                            Camera camera5 = this.a.a;
                            cameraDelegate.openCamera(cameraManager, string, camera5.y, camera5.w, PrivacyTokenUtil.INSTANCE.getCameraToken("ca.comp"));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.Camera$4$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Camera", e);
                    }
                }
            });
        }
    }

    public RunnableC1782550wNW(Camera camera) {
        this.a = camera;
    }
}
