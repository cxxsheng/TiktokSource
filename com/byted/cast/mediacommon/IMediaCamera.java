package com.byted.cast.mediacommon;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import com.byted.cast.common.config.Config;

/* loaded from: classes30.dex */
public interface IMediaCamera {

    /* renamed from: com.byted.cast.mediacommon.IMediaCamera$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Point $default$getCameraSize(IMediaCamera iMediaCamera) {
            return null;
        }

        public static int $default$getFps(IMediaCamera iMediaCamera) {
            return 0;
        }

        public static void $default$openCamera(IMediaCamera iMediaCamera, int i, int i2, int i3, int i4, int i5) {
        }

        public static void $default$releaseCamera(IMediaCamera iMediaCamera) {
        }

        public static void $default$setConfig(IMediaCamera iMediaCamera, Config config) {
        }

        public static void $default$setFlashEnable(IMediaCamera iMediaCamera, boolean z) {
        }

        public static void $default$setStartCert(IMediaCamera iMediaCamera, Object obj) {
        }

        public static void $default$setStopCert(IMediaCamera iMediaCamera, Object obj) {
        }

        public static void $default$startPreview(IMediaCamera iMediaCamera, SurfaceTexture surfaceTexture) {
        }
    }

    Point getCameraSize();

    int getFps();

    void openCamera(int i, int i2, int i3, int i4, int i5);

    void releaseCamera();

    void setConfig(Config config);

    void setFlashEnable(boolean z);

    void setStartCert(Object obj);

    void setStopCert(Object obj);

    void startPreview(SurfaceTexture surfaceTexture);
}
