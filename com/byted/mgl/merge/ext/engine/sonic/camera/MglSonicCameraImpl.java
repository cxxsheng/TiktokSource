package com.byted.mgl.merge.ext.engine.sonic.camera;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Size;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.camera.SonicCameraService;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MglSonicCameraImpl implements SonicCameraService.SonicCamera {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public Camera mCamera;
    public final int mCameraID;
    public Size mCurrentPreviewSize;
    public boolean mPreviewing;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void release() {
        pause();
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void focus() {
        Camera camera;
        if (this.mPreviewing && (camera = this.mCamera) != null) {
            camera.autoFocus(null);
        }
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void pause() {
        if (!this.mPreviewing) {
            return;
        }
        stopCameraInner();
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

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public int getHeight() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get height:");
        sb.append(this.mCurrentPreviewSize.getWidth());
        BdpLogger.d("MglSonicCameraImpl", StringBuilderCache.release(sb));
        return this.mCurrentPreviewSize.getWidth();
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public int getWidth() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get width:");
        sb.append(this.mCurrentPreviewSize.getHeight());
        BdpLogger.d("MglSonicCameraImpl", StringBuilderCache.release(sb));
        return this.mCurrentPreviewSize.getHeight();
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
                BdpLogger.i("MglSonicCameraImpl", StringBuilderCache.release(sb));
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

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void play(SurfaceTexture surfaceTexture) throws IOException {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Camera camera = this.mCamera;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setPreviewSize(this.mCurrentPreviewSize.getWidth(), this.mCurrentPreviewSize.getHeight());
            parameters.setPreviewFormat(17);
            camera.setParameters(parameters);
            camera.setPreviewTexture(surfaceTexture);
            camera.startPreview();
            this.mPreviewing = true;
        }
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void resume(SurfaceTexture surfaceTexture) throws IOException {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        if (this.mPreviewing) {
            return;
        }
        if (this.mCamera == null) {
            this.mCamera = openCameraInner();
        }
        if (this.mCamera == null) {
            return;
        }
        play(surfaceTexture);
        BdpLogger.i("MglSonicCameraImpl", "call resume, after play");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r11.getExact() == false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MglSonicCameraImpl(com.bytedance.bdp.appbase.context.BdpAppContext r10, com.bytedance.sonic.camera.SonicCameraConfig r11) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.mgl.merge.ext.engine.sonic.camera.MglSonicCameraImpl.<init>(com.bytedance.bdp.appbase.context.BdpAppContext, com.bytedance.sonic.camera.SonicCameraConfig):void");
    }
}
