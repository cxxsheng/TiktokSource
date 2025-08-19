package com.byted.mgl.merge.ext.engine.krypton.camera;

import X.C485420Iu1;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.WindowManager;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonCamera;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonCameraImpl implements KryptonCamera {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public final boolean enableCameraHeightLimit;
    public Camera mCamera;
    public int mCameraID;
    public Camera.CameraInfo mCameraInfo;
    public int mFacing;
    public int mHeight;
    public SurfaceTexture mPreviewTexture;
    public boolean mPreviewing;
    public int mWidth;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void focus() {
        Camera camera;
        if (this.mPreviewing && (camera = this.mCamera) != null) {
            camera.autoFocus(null);
        }
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void pause() {
        if (!this.mPreviewing) {
            return;
        }
        stopCameraInner();
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void release() {
        BdpLogger.i("LynxKryptonCameraImpl", "call camera release");
        pause();
    }

    private final void stopCameraInner() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
            this.mPreviewing = false;
            camera.lock();
            try {
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getCameraDelegate().release(camera, PrivacyTokenUtil.INSTANCE.getCameraToken("ca.engine"));
            } catch (Exception unused) {
            }
            this.mCamera = null;
        }
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void play() throws IOException {
        if (this.mPreviewing) {
            return;
        }
        if (this.mCamera == null) {
            this.mCamera = openCameraInner();
        }
        Camera camera = this.mCamera;
        if (camera != null) {
            Camera.CameraInfo cameraInfo = this.mCameraInfo;
            Intrinsics.checkNotNull(cameraInfo);
            camera.setDisplayOrientation(getCameraDisplayOrientation(cameraInfo));
            Camera.Parameters parameters = camera.getParameters();
            parameters.setPreviewSize(this.mHeight, this.mWidth);
            parameters.setPreviewFormat(17);
            camera.setParameters(parameters);
            camera.setPreviewTexture(this.mPreviewTexture);
            camera.startPreview();
            this.mPreviewing = true;
        }
    }

    private final Camera openCameraInner() throws InterruptedException {
        IPrivacyCamera cameraDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getCameraDelegate();
        Intrinsics.checkNotNullExpressionValue(cameraDelegate, "getInst().getService(IMg…lass.java).cameraDelegate");
        for (int i = 0; i < 3; i++) {
            try {
                return cameraDelegate.open(this.mCameraID, PrivacyTokenUtil.INSTANCE.getCameraToken("ca.engine"));
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("camera_open status failed. cameraID = ");
                sb.append(this.mCameraID);
                sb.append(", errorMsg:");
                sb.append(e.getMessage());
                BdpLogger.i("LynxKryptonCameraImpl", StringBuilderCache.release(sb));
                try {
                    Thread.sleep(i * 100);
                } catch (InterruptedException unused) {
                }
            }
        }
        return null;
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "<set-?>");
        this.appContext = bdpAppContext;
    }

    public LynxKryptonCameraImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mCameraID = -1;
        appContext.getApplicationContext();
        this.enableCameraHeightLimit = C485420Iu1.LIZ(true, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.ENABLE_CAMERA_HEIGHT_LIMIT);
    }

    @Override // com.lynx.canvas.KryptonCamera
    public void setupPreviewTexture(SurfaceTexture surfaceTexture) throws IOException {
        try {
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.setPreviewTexture(surfaceTexture);
            }
            this.mPreviewTexture = surfaceTexture;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupPreviewTexture failed, reason: ");
            sb.append(e);
            BdpLogger.e(StringBuilderCache.release(sb), new Object[0]);
        }
    }

    private final int getCameraDisplayOrientation(Camera.CameraInfo cameraInfo) {
        Object systemService = this.appContext.getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        int i = 0;
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation == 3) {
                        i = 270;
                    }
                } else {
                    i = 180;
                }
            } else {
                i = 90;
            }
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i) + 360) % 360;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0157  */
    @Override // com.lynx.canvas.KryptonCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean requestWithConfig(com.lynx.canvas.KryptonCamera.Config r14) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.mgl.merge.ext.engine.krypton.camera.LynxKryptonCameraImpl.requestWithConfig(com.lynx.canvas.KryptonCamera$Config):boolean");
    }
}
