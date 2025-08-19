package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C625780OZp {

    @Serialized("enableAfs")
    public boolean enableAfs;

    @Serialized("enableOneKeyProcess")
    public boolean enableOneKeyProcess;

    @Serialized("isFirstFrame")
    public boolean isFirstFrame;

    @Serialized("enableHDR")
    public boolean enableHDR = true;

    @Serialized("enableDenoise")
    public boolean enableDenoise = true;

    @Serialized("enableHdrV2")
    public boolean enableHdrV2 = true;

    @Serialized("enableAsyncProcess")
    public boolean enableAsyncProcess = true;

    @Serialized("enableDayScene")
    public boolean enableDayScene = true;

    @Serialized("enableNightScene")
    public boolean enableNightScene = true;

    @Serialized("cvdetectFrames")
    public int cvdetectFrames = 3;

    @Serialized("algParams")
    public String algParams = "luminance_target_string=175,155\n    & contrast_factor_float=0.3f\n    & saturation_factor_float=0.3f\n    & amount_float=2.f\n    & ratio_float=0.02f\n    & noise_factor_float=1.f\n    & current_pixel_weight_float=0.5f\n    & hdr_version_int=2\n    & luma_trigger_float=37.8\n    & over_trigger_float=-1\n    & under_trigger_float=-1\n    & asf_scene_mode_int=5\"";

    @Serialized("enableAlgoConfig")
    public boolean enableAlgoConfig = true;
}
