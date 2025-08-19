package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965030b6w {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965030b6w)) {
            return false;
        }
        C965030b6w c965030b6w = (C965030b6w) obj;
        return Intrinsics.areEqual(this.LIZ, c965030b6w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965030b6w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965030b6w.LIZJ) && this.LIZLLL == c965030b6w.LIZLLL && this.LJ == c965030b6w.LJ && this.LJFF == c965030b6w.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECanvasData(type=");
        sb.append(this.LIZ);
        sb.append(", blur=");
        sb.append(this.LIZIZ);
        sb.append(", image=");
        sb.append(this.LIZJ);
        sb.append(", colorAndroid=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965030b6w(String type, int i, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = null;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
