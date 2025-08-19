package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYH {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("background")
    public final String LIZIZ;

    @SerializedName("is_adsorb")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYH)) {
            return false;
        }
        C0CYH c0cyh = (C0CYH) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cyh.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WeakIconConfig(icon=");
        sb.append(this.LIZ);
        sb.append(", background=");
        sb.append(this.LIZIZ);
        sb.append(", isAdsorb=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C0CYH() {
        this(null, "#10000000", 0);
    }

    public C0CYH(String str, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
    }
}
