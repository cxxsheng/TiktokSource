package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATE {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("control_params")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ATE)) {
            return false;
        }
        C0ATE c0ate = (C0ATE) obj;
        return Intrinsics.areEqual(this.LIZ, c0ate.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ate.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommodityShareConfig(url=");
        sb.append(this.LIZ);
        sb.append(", controlParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0ATE() {
        this(null, null);
    }

    public C0ATE(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
