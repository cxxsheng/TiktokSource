package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG5 {

    @SerializedName("navigation_type")
    public final int LIZ;

    @SerializedName("shop_info")
    public final C0OG2 LIZIZ;

    @SerializedName("window_info")
    public final C0OG3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OG5)) {
            return false;
        }
        C0OG5 c0og5 = (C0OG5) obj;
        return this.LIZ == c0og5.LIZ && Intrinsics.areEqual(this.LIZIZ, c0og5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0og5.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C0OG2 c0og2 = this.LIZIZ;
        int iHashCode = (i + (c0og2 == null ? 0 : c0og2.hashCode())) * 31;
        C0OG3 c0og3 = this.LIZJ;
        return iHashCode + (c0og3 != null ? c0og3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderNavigation(navigationType=");
        sb.append(this.LIZ);
        sb.append(", shopInfo=");
        sb.append(this.LIZIZ);
        sb.append(", windowInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C0OG2 LIZIZ() {
        return this.LIZIZ;
    }

    public final C0OG3 LIZJ() {
        return this.LIZJ;
    }

    public C0OG5(int i, C0OG2 c0og2, C0OG3 c0og3) {
        this.LIZ = i;
        this.LIZIZ = c0og2;
        this.LIZJ = c0og3;
    }
}
