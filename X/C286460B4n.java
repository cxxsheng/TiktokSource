package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0B4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286460B4n {
    public final long LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C286460B4n)) {
            return false;
        }
        C286460B4n c286460B4n = (C286460B4n) obj;
        return this.LIZ == c286460B4n.LIZ && Intrinsics.areEqual(this.LIZIZ, c286460B4n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c286460B4n.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisitRecord(timeInLong=");
        sb.append(this.LIZ);
        sb.append(", json=");
        sb.append(this.LIZIZ);
        sb.append(", extraData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C286460B4n(long j, String str, JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = j;
        this.LIZIZ = json;
        this.LIZJ = str;
    }
}
