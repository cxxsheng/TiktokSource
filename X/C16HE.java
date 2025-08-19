package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16HE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16HE {

    @SerializedName("lynx_url")
    public String LIZ;

    @SerializedName("lynx_data")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16HE)) {
            return false;
        }
        C16HE c16he = (C16HE) obj;
        return Intrinsics.areEqual(this.LIZ, c16he.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16he.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxInfo(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", lynxData=");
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

    public C16HE() {
        this(null, null);
    }

    public C16HE(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
