package com.byted.cast.mediacommon;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.ISurfaceListener;
import com.byted.cast.mediacommon.MediaSetting;
import com.byted.cast.mediacommon.utils.Logger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public interface IMediaRecorder {
    void addMediaRecorderCallback(IMediaRecorderCallback iMediaRecorderCallback);

    void addSurface(Surface surface, MediaSetting.FILL_TYPE fill_type, boolean z);

    void changeSurfaceFillType(MediaSetting.FILL_TYPE fill_type);

    void enableAudioMix(boolean z);

    void enableSetMaxFps(boolean z);

    Surface getInputSurface();

    boolean getPicture(String str);

    void insertFrame();

    void pause();

    void prepareVideoEncoder();

    void reStart();

    void release();

    void removeMediaRecorderCallback(IMediaRecorderCallback iMediaRecorderCallback);

    void removeSurface(Surface surface);

    void requestIDR();

    void requestMediaRecord();

    void resume();

    void setAudioCert(Object obj);

    void setAudioEnable(boolean z);

    void setAudioMixScale(int i);

    void setAudioSource(int i);

    void setAudioStopCert(Object obj);

    void setBitrateKps(int i);

    void setCaptureSource(MediaSetting.VIDEO_SOURCE_TYPE video_source_type);

    void setDisplay(int i, int i2, int i3, int i4);

    void setFlashEnable(boolean z);

    void setFps(int i);

    void setInputSurfaceListener(ISurfaceListener iSurfaceListener);

    void setMediaProjection(MediaProjection mediaProjection);

    void setPreviewSurface(Surface surface);

    void setResizeScreen(boolean z);

    void setSeparateAudio(boolean z);

    void setVideoCodecID(MediaSetting.VCODEC_ID vcodec_id);

    void setVirtualDisplayFlag(int i);

    void setVirtualDisplayName(String str);

    void setVirtualDisplayWH(int i, int i2);

    boolean start();

    void startSaveRecorder(String str);

    void stop();

    void stopSaveRecorder();

    void switchCamera(String str);

    /* renamed from: com.byted.cast.mediacommon.IMediaRecorder$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$addMediaRecorderCallback(IMediaRecorder iMediaRecorder, IMediaRecorderCallback iMediaRecorderCallback) {
        }

        public static void $default$addSurface(IMediaRecorder iMediaRecorder, Surface surface, MediaSetting.FILL_TYPE fill_type, boolean z) {
        }

        public static void $default$changeSurfaceFillType(IMediaRecorder iMediaRecorder, MediaSetting.FILL_TYPE fill_type) {
        }

        public static void $default$enableAudioMix(IMediaRecorder iMediaRecorder, boolean z) {
        }

        public static void $default$enableSetMaxFps(IMediaRecorder iMediaRecorder, boolean z) {
        }

        public static Surface $default$getInputSurface(IMediaRecorder iMediaRecorder) {
            return null;
        }

        public static boolean $default$getPicture(IMediaRecorder iMediaRecorder, String str) {
            return false;
        }

        public static void $default$insertFrame(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$pause(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$prepareVideoEncoder(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$reStart(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$release(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$removeMediaRecorderCallback(IMediaRecorder iMediaRecorder, IMediaRecorderCallback iMediaRecorderCallback) {
        }

        public static void $default$removeSurface(IMediaRecorder iMediaRecorder, Surface surface) {
        }

        public static void $default$requestIDR(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$requestMediaRecord(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$resume(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$setAudioCert(IMediaRecorder iMediaRecorder, Object obj) {
        }

        public static void $default$setAudioEnable(IMediaRecorder iMediaRecorder, boolean z) {
        }

        public static void $default$setAudioMixScale(IMediaRecorder iMediaRecorder, int i) {
        }

        public static void $default$setAudioSource(IMediaRecorder iMediaRecorder, int i) {
        }

        public static void $default$setAudioStopCert(IMediaRecorder iMediaRecorder, Object obj) {
        }

        public static void $default$setBitrateKps(IMediaRecorder iMediaRecorder, int i) {
        }

        public static void $default$setCaptureSource(IMediaRecorder iMediaRecorder, MediaSetting.VIDEO_SOURCE_TYPE video_source_type) {
        }

        public static void $default$setDisplay(IMediaRecorder iMediaRecorder, int i, int i2, int i3, int i4) {
        }

        public static void $default$setFlashEnable(IMediaRecorder iMediaRecorder, boolean z) {
        }

        public static void $default$setFps(IMediaRecorder iMediaRecorder, int i) {
        }

        public static void $default$setInputSurfaceListener(IMediaRecorder iMediaRecorder, ISurfaceListener iSurfaceListener) {
        }

        public static void $default$setMediaProjection(IMediaRecorder iMediaRecorder, MediaProjection mediaProjection) {
        }

        public static void $default$setPreviewSurface(IMediaRecorder iMediaRecorder, Surface surface) {
        }

        public static void $default$setResizeScreen(IMediaRecorder iMediaRecorder, boolean z) {
        }

        public static void $default$setSeparateAudio(IMediaRecorder iMediaRecorder, boolean z) {
        }

        public static void $default$setVideoCodecID(IMediaRecorder iMediaRecorder, MediaSetting.VCODEC_ID vcodec_id) {
        }

        public static void $default$setVirtualDisplayFlag(IMediaRecorder iMediaRecorder, int i) {
        }

        public static void $default$setVirtualDisplayName(IMediaRecorder iMediaRecorder, String str) {
        }

        public static void $default$setVirtualDisplayWH(IMediaRecorder iMediaRecorder, int i, int i2) {
        }

        public static boolean $default$start(IMediaRecorder iMediaRecorder) {
            return true;
        }

        public static void $default$startSaveRecorder(IMediaRecorder iMediaRecorder, String str) {
        }

        public static void $default$stop(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$stopSaveRecorder(IMediaRecorder iMediaRecorder) {
        }

        public static void $default$switchCamera(IMediaRecorder iMediaRecorder, String str) {
        }

        public static String getVersion() {
            return "6.72.0.15";
        }

        public static void setLogLevel(int i) {
            Logger.setLogLevel(i);
        }

        public static void setLogger(ILogger iLogger) {
            Logger.setLogger(iLogger);
        }

        public static void addLoggerCallback(CastLogger castLogger) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addLoggerCallback: ");
            sb.append(castLogger);
            Logger.i("ByteMediaRecorder", StringBuilderCache.release(sb));
            Logger.addLogger(castLogger);
        }

        public static void addMonitorCallback(CastMonitor castMonitor) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMonitorCallback: ");
            sb.append(castMonitor);
            Logger.i("ByteMediaRecorder", StringBuilderCache.release(sb));
            MediaMonitor.addMonitor(castMonitor);
        }

        public static void removeLoggerCallback(CastLogger castLogger) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeLoggerCallback: ");
            sb.append(castLogger);
            Logger.i("ByteMediaRecorder", StringBuilderCache.release(sb));
            Logger.removeLogger(castLogger);
        }

        public static void removeMonitorCallback(CastMonitor castMonitor) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeMonitorCallback: ");
            sb.append(castMonitor);
            Logger.i("ByteMediaRecorder", StringBuilderCache.release(sb));
            MediaMonitor.removeMonitor(castMonitor);
        }
    }
}
