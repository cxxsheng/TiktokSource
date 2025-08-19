package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969820bEf {
    public final Integer LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C969820bEf() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969820bEf)) {
            return false;
        }
        C969820bEf c969820bEf = (C969820bEf) obj;
        return Intrinsics.areEqual(this.LIZ, c969820bEf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969820bEf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969820bEf.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallbackParams(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969820bEf(Integer num, String str, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = null;
    }
}
