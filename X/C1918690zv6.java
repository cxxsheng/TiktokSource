package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918690zv6 {

    @SerializedName("compass_enable")
    public final boolean LIZ;

    @SerializedName("compass_music")
    public final C1918700zv7 LIZIZ;

    @SerializedName("egg_music")
    public final C1918700zv7 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918690zv6)) {
            return false;
        }
        C1918690zv6 c1918690zv6 = (C1918690zv6) obj;
        return this.LIZ == c1918690zv6.LIZ && Intrinsics.areEqual(this.LIZIZ, c1918690zv6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918690zv6.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1918700zv7 c1918700zv7 = this.LIZIZ;
        int iHashCode = (i + (c1918700zv7 == null ? 0 : c1918700zv7.hashCode())) * 31;
        C1918700zv7 c1918700zv72 = this.LIZJ;
        return iHashCode + (c1918700zv72 != null ? c1918700zv72.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CNYResourceConfig(compassEnable=");
        sb.append(this.LIZ);
        sb.append(", compassMusic=");
        sb.append(this.LIZIZ);
        sb.append(", eggMusic=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1918700zv7 LIZ() {
        return this.LIZIZ;
    }

    public C1918690zv6() {
        this(true, null, null);
    }

    public C1918690zv6(boolean z, C1918700zv7 c1918700zv7, C1918700zv7 c1918700zv72) {
        this.LIZ = z;
        this.LIZIZ = c1918700zv7;
        this.LIZJ = c1918700zv72;
    }
}
