package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.0OZQ, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0OZQ {

    @Serialized("cameraFaceAEStrategy")
    public int cameraFaceAEStrategy;

    @Serialized("cameraFrameFormat")
    public int cameraFrameFormat;

    @Serialized("cameraFrameRateStrategy")
    public int cameraFrameRateStrategy;

    @Serialized("camera_log_level")
    public int cameraLogLevel;

    @Serialized("camera_open_retry_cnt")
    public int cameraOpenRetryCount;

    @Serialized("camera_retry_start_preview_cnt")
    public int cameraRetryStartPreviewCount;

    @Serialized("cameraType")
    public int cameraType;

    @Serialized("enablePreviewTemplate")
    public boolean enableCameraPreviewTemplate;

    @Serialized("enableCameraStabilization")
    public boolean enableCameraStabilization;

    @Serialized("enableExternalCamera")
    public boolean enableExternalCamera;

    @Serialized("enableFallback")
    public boolean enableFallback;

    @Serialized("enableOpenCamera1Opt")
    public boolean enableOpenCamera1Opt;

    @Serialized("enableRetryOnceOpenCamera")
    public boolean enableRetryOnceOpenCamera;

    @Serialized("enableWideAngle")
    public boolean enableWideAngle;

    @Serialized("is_camera_open_close_sync")
    public boolean isCameraOpenCloseSync;

    @Serialized("isForceCloseCamera")
    public boolean isForceCloseCamera;

    @Serialized("is_use_hint")
    public boolean isUseHint;

    @Serialized("videoCaptureMinFps")
    public int minFps;

    @Serialized("need_oes_to_2d")
    public boolean needOesTo2D;

    @Serialized("resetFpsRange")
    public boolean resetFpsRange;

    @Serialized("textureMinFilter")
    public String textureMinFilter;

    @Serialized("try_delive_frame_with_time")
    public boolean tryDeliverFrameWithTime;

    @Serialized("useCamera2API")
    public boolean useCamera2Api;

    @Serialized("using_self_define_timestamp")
    public boolean usingSelfDefineTimeStamp;

    @Serialized("videoCaptureDevice")
    public int device = 4;

    @Serialized("videoCaptureWidth")
    public int width = OpenOptimizeTakePhotoMaxW.OPTION_W;

    @Serialized("videoCaptureHeight")
    public int height = OpenOptimizeTakePhotoMaxH.OPTION_H;

    @Serialized("videoCaptureFps")
    public int fps = 30;

    @Serialized("fixFpsRangeCompareBug")
    public boolean fixFpsRangeCompareBug = true;

    @Serialized("enableWideFov")
    public boolean enableWideFov = true;

    @Serialized("requiredCameraLevel")
    public int requiredCameraLevel = -1;

    @Serialized("cameraMode")
    public int cameraMode = -1;

    @Serialized("enableFrontFacingVideoContinueFocus")
    public boolean enableFrontCameraContinueFocus = true;

    @Serialized("using0ByteBufferFillTexture")
    public boolean using0ByteBufferFillTexture = true;

    @Serialized("enableCallBackStop")
    public boolean enableCallBackStop = true;
}
