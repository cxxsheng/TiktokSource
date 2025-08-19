package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZT {
    public final Integer LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZT)) {
            return false;
        }
        C0CZT c0czt = (C0CZT) obj;
        return Intrinsics.areEqual(this.LIZ, c0czt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czt.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBroadcastPageData(eventType=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZT() {
        this(0, null);
    }

    public C0CZT(Integer num, JSONObject jSONObject) {
        this.LIZ = num;
        this.LIZIZ = jSONObject;
    }
}
