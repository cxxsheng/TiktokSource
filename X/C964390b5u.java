package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964390b5u {

    @SerializedName("color")
    public String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("enable")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964390b5u)) {
            return false;
        }
        C964390b5u c964390b5u = (C964390b5u) obj;
        return Intrinsics.areEqual(this.LIZ, c964390b5u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964390b5u.LIZIZ) && this.LIZJ == c964390b5u.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionStyle(color=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public C964390b5u(String color, String str, boolean z) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = color;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
