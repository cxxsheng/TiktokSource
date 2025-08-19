package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GEZ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GEZ {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final boolean LJII;
    public final Bitmap LJIIIIZZ;
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GEZ)) {
            return false;
        }
        C1GEZ c1gez = (C1GEZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1gez.LIZ) && this.LIZIZ == c1gez.LIZIZ && this.LIZJ == c1gez.LIZJ && this.LIZLLL == c1gez.LIZLLL && Intrinsics.areEqual(this.LJ, c1gez.LJ) && Intrinsics.areEqual(this.LJFF, c1gez.LJFF) && this.LJI == c1gez.LJI && this.LJII == c1gez.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1gez.LJIIIIZZ) && this.LJIIIZ == c1gez.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Bitmap bitmap = this.LJIIIIZZ;
        return ((iHashCode3 + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaskSrc(name=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(", text=");
        sb.append(this.LJ);
        sb.append(", textColor=");
        sb.append(this.LJFF);
        sb.append(", textSize=");
        sb.append(this.LJI);
        sb.append(", isBold=");
        sb.append(this.LJII);
        sb.append(", bitmap=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isUseBitmapSize=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1GEZ(String name, int i, int i2, int i3, String str, String str2, int i4, Bitmap bitmap, int i5) {
        boolean z;
        str = (i5 & 16) != 0 ? null : str;
        str2 = (i5 & 32) != 0 ? null : str2;
        i4 = (i5 & 64) != 0 ? 0 : i4;
        bitmap = (i5 & 256) != 0 ? null : bitmap;
        if ((i5 & 512) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = i4;
        this.LJII = false;
        this.LJIIIIZZ = bitmap;
        this.LJIIIZ = z;
    }
}
