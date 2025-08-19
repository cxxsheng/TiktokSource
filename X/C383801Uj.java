package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C383801Uj {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final Map<String, Map<String, Object>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383801Uj)) {
            return false;
        }
        C383801Uj c383801Uj = (C383801Uj) obj;
        return this.LIZ == c383801Uj.LIZ && Intrinsics.areEqual(this.LIZIZ, c383801Uj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c383801Uj.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Map<String, Object>> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrandCouponResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<String, Map<String, Object>> LIZIZ() {
        return this.LIZJ;
    }

    public C383801Uj() {
        this(-1, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C383801Uj(int i, String str, Map<String, ? extends Map<String, ? extends Object>> map) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
