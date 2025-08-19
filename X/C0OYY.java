package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OYY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYY {

    @Serialized("bytenn_forward_type")
    public int byteNNForwardType;

    @Serialized("log_state")
    public int logState;

    @Serialized("reserved_param")
    public int reservedParam;

    @Serialized("algo_type")
    public int algoType = 10;

    @Serialized("num_threads")
    public int numThreads = 1;

    @Serialized("model_path")
    public String modelPath = "";

    public final int LIZ() {
        return this.algoType;
    }

    public final int LIZIZ() {
        return this.byteNNForwardType;
    }

    public final int LIZJ() {
        return this.logState;
    }

    public final String LIZLLL() {
        return this.modelPath;
    }

    public final int LJ() {
        return this.numThreads;
    }

    public final int LJFF() {
        return this.reservedParam;
    }
}
