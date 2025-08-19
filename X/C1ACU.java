package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ACU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ACU {

    @SerializedName("product_host")
    public final String LIZ;

    @SerializedName("boe_host")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ACU)) {
            return false;
        }
        C1ACU c1acu = (C1ACU) obj;
        return Intrinsics.areEqual(this.LIZ, c1acu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1acu.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaHostStruct(prodHost=");
        sb.append(this.LIZ);
        sb.append(", boeHost=");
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

    public C1ACU() {
        this("api.qishui.com", "luna-api-boe.bytedance.net");
    }

    public C1ACU(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
