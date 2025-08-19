package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347041GnL {

    @SerializedName("contents")
    public final List<C621700OJx> LIZ;

    @SerializedName("track")
    public final C1GMA LIZIZ;

    @SerializedName("animation")
    public final C192175100c LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2347041GnL)) {
            return false;
        }
        C2347041GnL c2347041GnL = (C2347041GnL) obj;
        return Intrinsics.areEqual(this.LIZ, c2347041GnL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2347041GnL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2347041GnL.LIZJ);
    }

    public final int hashCode() {
        List<C621700OJx> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1GMA c1gma = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1gma == null ? 0 : c1gma.hashCode())) * 31;
        C192175100c c192175100c = this.LIZJ;
        return iHashCode2 + (c192175100c != null ? c192175100c.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBackgroundBannerComponent(contents=");
        sb.append(this.LIZ);
        sb.append(", track=");
        sb.append(this.LIZIZ);
        sb.append(", animation=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C192175100c LIZ() {
        return this.LIZJ;
    }

    public final List<C621700OJx> LIZIZ() {
        return this.LIZ;
    }

    public final C1GMA LIZJ() {
        return this.LIZIZ;
    }

    public C2347041GnL() {
        this(null, null, null);
    }

    public C2347041GnL(List<C621700OJx> list, C1GMA c1gma, C192175100c c192175100c) {
        this.LIZ = list;
        this.LIZIZ = c1gma;
        this.LIZJ = c192175100c;
    }
}
