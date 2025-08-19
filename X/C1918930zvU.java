package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918930zvU {

    @SerializedName("biz_info")
    public String LIZ;

    @SerializedName("btn_extra")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918930zvU)) {
            return false;
        }
        C1918930zvU c1918930zvU = (C1918930zvU) obj;
        return Intrinsics.areEqual(this.LIZ, c1918930zvU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918930zvU.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarExtraInfo(bizInfo=");
        sb.append(this.LIZ);
        sb.append(", btnExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918930zvU() {
        this(null, null);
    }

    public final void LIZ(String str) {
        this.LIZ = str;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public C1918930zvU(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
