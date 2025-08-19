package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X3 {
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("price")
    public final C01X2 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X3)) {
            return false;
        }
        C01X3 c01x3 = (C01X3) obj;
        return Intrinsics.areEqual(this.LIZ, c01x3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01x3.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C01X2 c01x2 = this.LIZJ;
        return iHashCode2 + (c01x2 != null ? c01x2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorCardProduct(name=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", price=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X3() {
        this(null, null, null);
    }

    public C01X3(String str, String str2, C01X2 c01x2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c01x2;
    }
}
