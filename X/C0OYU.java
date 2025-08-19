package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OYU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYU {

    @Serialized("drop_encode_fps")
    public boolean dropEncodeFps;

    @Serialized("feature_down_sampling")
    public boolean featureDownSampling;

    @Serialized("frames_counts_calc_siti")
    public int framesCountsCalcSiti;

    @Serialized("interact_disable_siti")
    public boolean interactDisableSiti;

    @Serialized("period_ms")
    public int periodMs;

    @Serialized("thread_count")
    public int threadCount;

    @Serialized("using_gpu")
    public boolean usingGpu;

    @Serialized("using_arm")
    public boolean usingArm = true;

    @Serialized("siti_flag")
    public int sitiFlag = 1;

    @Serialized("extract_duration")
    public int extractDuration = 1;

    @Serialized("feature_down_sampling_ratio")
    public String featureDownSamplingRatio = "0.5|0.667|0.889|1";

    public final boolean LIZ() {
        return this.dropEncodeFps;
    }

    public final int LIZIZ() {
        return this.extractDuration;
    }

    public final boolean LIZJ() {
        return this.featureDownSampling;
    }

    public final String LIZLLL() {
        return this.featureDownSamplingRatio;
    }

    public final int LJ() {
        return this.framesCountsCalcSiti;
    }

    public final boolean LJFF() {
        return this.interactDisableSiti;
    }

    public final int LJI() {
        return this.periodMs;
    }

    public final int LJII() {
        return this.sitiFlag;
    }

    public final int LJIIIIZZ() {
        return this.threadCount;
    }

    public final boolean LJIIIZ() {
        return this.usingArm;
    }

    public final boolean LJIIJ() {
        return this.usingGpu;
    }
}
