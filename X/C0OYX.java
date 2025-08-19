package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OYX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYX {

    @Serialized("bytenn_forward_type")
    public int byteNNForwardType;

    @Serialized("reserved_param")
    public int reservedParam;

    @Serialized("recommend_fps")
    public String recommendFps = "15|20|25";

    @Serialized("algo_type")
    public int algoType = 11;

    @Serialized("fps_strategy_id")
    public int fpsStrategyId = 2;

    @Serialized("str_params_threshold")
    public String strParamsThreshold = "0.05|0.75|0.85|0.01|0.02|0.0015|0.014|0.02|0.33|0.35|0.5|0.007|0.01|0.00039|0.05|0.125|5|5|5|5|5|5|5|5";

    @Serialized("model_path")
    public String modelPath = "";

    @Serialized("model_name")
    public String modelName = "";

    public final int LIZ() {
        return this.algoType;
    }

    public final int LIZIZ() {
        return this.byteNNForwardType;
    }

    public final int LIZJ() {
        return this.fpsStrategyId;
    }

    public final String LIZLLL() {
        return this.modelName;
    }

    public final String LJ() {
        return this.modelPath;
    }

    public final String LJFF() {
        return this.recommendFps;
    }

    public final int LJI() {
        return this.reservedParam;
    }

    public final String LJII() {
        return this.strParamsThreshold;
    }
}
