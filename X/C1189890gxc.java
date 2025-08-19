package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189890gxc {
    public final String LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189890gxc)) {
            return false;
        }
        C1189890gxc c1189890gxc = (C1189890gxc) obj;
        return Intrinsics.areEqual(this.LIZ, c1189890gxc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1189890gxc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1189890gxc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1189890gxc.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditTextInfo(text=");
        sb.append(this.LIZ);
        sb.append(", requestFocus=");
        sb.append(this.LIZIZ);
        sb.append(", showKeyboard=");
        sb.append(this.LIZJ);
        sb.append(", setSelection=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1189890gxc(String text, Boolean bool, Boolean bool2, int i) {
        Integer numValueOf;
        bool = (i & 2) != 0 ? Boolean.TRUE : bool;
        bool2 = (i & 4) != 0 ? Boolean.TRUE : bool2;
        if ((i & 8) != 0) {
            numValueOf = Integer.valueOf(text.length());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = numValueOf;
    }
}
