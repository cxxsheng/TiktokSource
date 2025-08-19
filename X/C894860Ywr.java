package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ywr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894860Ywr {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C894860Ywr)) {
            return false;
        }
        C894860Ywr c894860Ywr = (C894860Ywr) obj;
        return Intrinsics.areEqual(this.LIZ, c894860Ywr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c894860Ywr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c894860Ywr.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnLynxCardPerformanceEvent(tag=");
        sb.append(this.LIZ);
        sb.append(", metrics=");
        sb.append(this.LIZIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C894860Ywr(JSONObject metrics, Integer num, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.LIZ = tag;
        this.LIZIZ = metrics;
        this.LIZJ = num;
    }
}
