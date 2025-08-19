package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524150pek extends C1524290pey {

    @SerializedName("report")
    public final C282470AvS LIZ;

    @SerializedName("global_def")
    public final C01P8 LIZIZ;

    @SerializedName("inner_init_settings")
    public final C403890Flo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524150pek)) {
            return false;
        }
        C1524150pek c1524150pek = (C1524150pek) obj;
        return Intrinsics.areEqual(this.LIZ, c1524150pek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1524150pek.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524150pek.LIZJ);
    }

    public final int hashCode() {
        C282470AvS c282470AvS = this.LIZ;
        int iHashCode = (c282470AvS == null ? 0 : c282470AvS.hashCode()) * 31;
        C01P8 c01p8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c01p8 == null ? 0 : c01p8.hashCode())) * 31;
        C403890Flo c403890Flo = this.LIZJ;
        return iHashCode2 + (c403890Flo != null ? c403890Flo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArgusGlobalCommonConfig(reportConfig=");
        sb.append(this.LIZ);
        sb.append(", globalDef=");
        sb.append(this.LIZIZ);
        sb.append(", innerInitSettings=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01P8 LIZ() {
        return this.LIZIZ;
    }

    public final C403890Flo LIZIZ() {
        return this.LIZJ;
    }

    public final C282470AvS LIZJ() {
        return this.LIZ;
    }

    public C1524150pek() {
        this(null, null, null);
    }

    public C1524150pek(C282470AvS c282470AvS, C01P8 c01p8, C403890Flo c403890Flo) {
        super(null);
        this.LIZ = c282470AvS;
        this.LIZIZ = c01p8;
        this.LIZJ = c403890Flo;
    }
}
