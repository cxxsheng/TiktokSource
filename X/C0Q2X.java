package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q2X, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q2X {

    @SerializedName("action_type")
    public final String LIZ;

    @SerializedName("strategy_name")
    public final String LIZIZ;

    @SerializedName("strategy_biz")
    public final String LIZJ;

    @SerializedName("call_id")
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerfRegisterConfig(actionType='");
        sb.append(this.LIZ);
        sb.append("', strategyName='");
        sb.append(this.LIZIZ);
        sb.append("', strategyConfig='");
        sb.append(this.LIZJ);
        sb.append("', callId='");
        sb.append(this.LIZLLL);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C0Q2X(String actionType, String strategyName, String strategyConfig, String callId) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        Intrinsics.checkNotNullParameter(strategyConfig, "strategyConfig");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = actionType;
        this.LIZIZ = strategyName;
        this.LIZJ = strategyConfig;
        this.LIZLLL = callId;
    }
}
