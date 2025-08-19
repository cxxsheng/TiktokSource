package X;

import com.bytedance.scene.Scene;
import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OYS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYS {

    @Serialized("close_online_cost_stra")
    public int abrCloseOnlineCostStrategy;

    @Serialized("external_level_instant_apply")
    public int abrExternalLevelInstantApply;

    @Serialized(Scene.SCENE_SERVICE)
    public int abrScene;

    @Serialized("abr_version")
    public int abrVersion;

    @Serialized("anchor_value")
    public int anchorValue;

    @Serialized("bw_coordinator_version")
    public int bwCoordinatorVer;

    @Serialized("clarity_rating_version")
    public int clarityRatingVersion;

    @Serialized("fluency_rating_version")
    public int fluencyRatingVersion;

    @Serialized("network_rating_version")
    public int networkRatingVersion;

    @Serialized("performance_rating_version")
    public int performanceRatingVersion;

    @Serialized("rc_bitrate_enable_psnr")
    public int rcBitrateEnablePsnr;

    @Serialized("rc_bitrate_entrance")
    public int rcBitrateEntrance;

    @Serialized("rc_bitrate_strategy_version")
    public int rcBitrateStrategyVersion;

    @Serialized("rc_fps_detect_frequency")
    public int rcFpsDetectFrequency;

    @Serialized("rc_fps_entrance")
    public int rcFpsEntrance;

    @Serialized("rc_fps_strategy_version")
    public int rcFpsStrategyVersion;

    @Serialized("rc_preference")
    public int rcPreference;

    @Serialized("rc_version")
    public int rcVersion;

    @Serialized("rc_bitrate_adjust_frequency")
    public int rcBitrateAdjustFrequency = -1;

    @Serialized("rc_fps_adjust_frequency")
    public int rcFpsAdjustFrequency = -1;

    @Serialized("target_max_fps")
    public int targetMaxFps = 30;

    @Serialized("abr_initial_level")
    public int abrInitialLevel = 3;

    @Serialized("abr_min_level")
    public int abrMinLevel = 1;

    @Serialized("abr_max_level")
    public int abrMaxLevel = 4;

    @Serialized("upgrade_level_limit")
    public int abrUpgradeLevelLimit = 1;

    @Serialized("downgrade_level_limit")
    public int abrDowngradeLevelLimit = 1;

    @Serialized("switch_upper_threshold")
    public int abrSwitchUpperThreshold = 2;

    @Serialized("switch_lower_threshold")
    public int abrSwitchLowerThreshold = 2;

    @Serialized("abr_smooth_window_size")
    public int abrSmoothWindowSize = 5;

    @Serialized("abr_level_switch_interval")
    public int abrLevelSwitchInterval = 20;

    @Serialized("interact_br_min_bps")
    public int interactBrMin = 400000;

    public final int LIZ() {
        return this.abrCloseOnlineCostStrategy;
    }

    public final int LIZIZ() {
        return this.abrDowngradeLevelLimit;
    }

    public final int LIZJ() {
        return this.abrExternalLevelInstantApply;
    }

    public final int LIZLLL() {
        return this.abrInitialLevel;
    }

    public final int LJ() {
        return this.abrLevelSwitchInterval;
    }

    public final int LJFF() {
        return this.abrMaxLevel;
    }

    public final int LJI() {
        return this.abrMinLevel;
    }

    public final int LJII() {
        return this.abrScene;
    }

    public final int LJIIIIZZ() {
        return this.abrSmoothWindowSize;
    }

    public final int LJIIIZ() {
        return this.abrSwitchLowerThreshold;
    }

    public final int LJIIJ() {
        return this.abrSwitchUpperThreshold;
    }

    public final int LJIIJJI() {
        return this.abrUpgradeLevelLimit;
    }

    public final int LJIIL() {
        return this.abrVersion;
    }

    public final int LJIILIIL() {
        return this.anchorValue;
    }

    public final int LJIILJJIL() {
        return this.bwCoordinatorVer;
    }

    public final int LJIILL() {
        return this.clarityRatingVersion;
    }

    public final int LJIILLIIL() {
        return this.fluencyRatingVersion;
    }

    public final int LJIIZILJ() {
        return this.interactBrMin;
    }

    public final int LJIJ() {
        return this.networkRatingVersion;
    }

    public final int LJIJI() {
        return this.performanceRatingVersion;
    }

    public final int LJIJJ() {
        return this.rcBitrateAdjustFrequency;
    }

    public final int LJIJJLI() {
        return this.rcBitrateEnablePsnr;
    }

    public final int LJIL() {
        return this.rcBitrateEntrance;
    }

    public final int LJJ() {
        return this.rcBitrateStrategyVersion;
    }

    public final int LJJI() {
        return this.rcFpsAdjustFrequency;
    }

    public final int LJJIFFI() {
        return this.rcFpsDetectFrequency;
    }

    public final int LJJII() {
        return this.rcFpsEntrance;
    }

    public final int LJJIII() {
        return this.rcFpsStrategyVersion;
    }

    public final int LJJIIJ() {
        return this.rcPreference;
    }

    public final int LJJIIJZLJL() {
        return this.rcVersion;
    }

    public final int LJJIIZ() {
        return this.targetMaxFps;
    }
}
