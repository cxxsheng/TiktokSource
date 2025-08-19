package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VWM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWM {
    public boolean LIZ;
    public String LIZIZ;
    public JSONObject LIZJ;
    public int LIZLLL;

    public C0VWM() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VWM)) {
            return false;
        }
        C0VWM c0vwm = (C0VWM) obj;
        return this.LIZ == c0vwm.LIZ && Intrinsics.areEqual(this.LIZIZ, c0vwm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vwm.LIZJ) && this.LIZLLL == c0vwm.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZJ;
        return ((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyResult(show=");
        sb.append(this.LIZ);
        sb.append(", notShowReason=");
        sb.append(this.LIZIZ);
        sb.append(", extraInfo=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public C0VWM(String notShowReason, int i) {
        notShowReason = (i & 2) != 0 ? "" : notShowReason;
        Intrinsics.checkNotNullParameter(notShowReason, "notShowReason");
        this.LIZ = false;
        this.LIZIZ = notShowReason;
        this.LIZJ = null;
        this.LIZLLL = 0;
    }
}
