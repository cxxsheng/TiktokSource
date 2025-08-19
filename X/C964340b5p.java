package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964340b5p {

    @SerializedName("color")
    public final C964330b5o LIZ;

    @SerializedName("size")
    public final C959300axh LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964340b5p)) {
            return false;
        }
        C964340b5p c964340b5p = (C964340b5p) obj;
        return Intrinsics.areEqual(this.LIZ, c964340b5p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964340b5p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964340b5p.LIZJ);
    }

    public final int hashCode() {
        C964330b5o c964330b5o = this.LIZ;
        int iHashCode = (c964330b5o == null ? 0 : c964330b5o.hashCode()) * 31;
        C959300axh c959300axh = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c959300axh == null ? 0 : c959300axh.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delimiter(color=");
        sb.append(this.LIZ);
        sb.append(", size=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964330b5o LIZ() {
        return this.LIZ;
    }

    public final C959300axh LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C964340b5p() {
        this(null, null, null);
    }

    public C964340b5p(C964330b5o c964330b5o, C959300axh c959300axh, String str) {
        this.LIZ = c964330b5o;
        this.LIZIZ = c959300axh;
        this.LIZJ = str;
    }
}
