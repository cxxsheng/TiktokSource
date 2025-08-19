package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744140T0v {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C744140T0v)) {
            return false;
        }
        C744140T0v c744140T0v = (C744140T0v) obj;
        return Intrinsics.areEqual(this.LIZ, c744140T0v.LIZ) && this.LIZIZ == c744140T0v.LIZIZ && this.LIZJ == c744140T0v.LIZJ && this.LIZLLL == c744140T0v.LIZLLL && this.LJ == c744140T0v.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerCompileParam(draftDir=");
        sb.append(this.LIZ);
        sb.append(", targetWidth=");
        sb.append(this.LIZIZ);
        sb.append(", targetHeight=");
        sb.append(this.LIZJ);
        sb.append(", videoWidth=");
        sb.append(this.LIZLLL);
        sb.append(", videoHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C744140T0v(String str, int i, int i2, int i3, int i4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
