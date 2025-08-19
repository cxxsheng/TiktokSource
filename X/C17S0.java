package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17S0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17S0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final JsonObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17S0)) {
            return false;
        }
        C17S0 c17s0 = (C17S0) obj;
        return this.LIZ == c17s0.LIZ && this.LIZIZ == c17s0.LIZIZ && this.LIZJ == c17s0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c17s0.LIZLLL);
    }

    public final int hashCode() {
        return ((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LotteryFinishInfo(isParticipated=");
        sb.append(this.LIZ);
        sb.append(", isLucky=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17S0(JsonObject rawResponse, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = rawResponse;
    }
}
