package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879820yuP {
    public final ByteBuffer LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;
    public final List<Long> LJIIIIZZ;
    public final Bitmap LJIIIZ;

    public C1879820yuP() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1879820yuP)) {
            return false;
        }
        C1879820yuP c1879820yuP = (C1879820yuP) obj;
        return Intrinsics.areEqual(this.LIZ, c1879820yuP.LIZ) && this.LIZIZ == c1879820yuP.LIZIZ && this.LIZJ == c1879820yuP.LIZJ && this.LIZLLL == c1879820yuP.LIZLLL && this.LJ == c1879820yuP.LJ && this.LJFF == c1879820yuP.LJFF && this.LJI == c1879820yuP.LJI && this.LJII == c1879820yuP.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1879820yuP.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1879820yuP.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        Bitmap bitmap = this.LJIIIZ;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameModel(frameBuffer=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", timeStamp=");
        sb.append(this.LIZLLL);
        sb.append(", rotation=");
        sb.append(this.LJ);
        sb.append(", isLastFrame=");
        sb.append(this.LJFF);
        sb.append(", isSpecialFrame=");
        sb.append(this.LJI);
        sb.append(", index=");
        sb.append(this.LJII);
        sb.append(", timeStampList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bitmap=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1879820yuP(ByteBuffer frameBuffer, int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, List timeStampList, Bitmap bitmap, int i6) {
        i = (i6 & 2) != 0 ? 0 : i;
        i2 = (i6 & 4) != 0 ? 0 : i2;
        i3 = (i6 & 8) != 0 ? -1 : i3;
        i4 = (i6 & 16) != 0 ? 0 : i4;
        z = (i6 & 32) != 0 ? false : z;
        z2 = (i6 & 64) != 0 ? false : z2;
        i5 = (i6 & 128) != 0 ? 0 : i5;
        timeStampList = (i6 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : timeStampList;
        bitmap = (i6 & 512) != 0 ? null : bitmap;
        Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        Intrinsics.checkNotNullParameter(timeStampList, "timeStampList");
        this.LIZ = frameBuffer;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = i5;
        this.LJIIIIZZ = timeStampList;
        this.LJIIIZ = bitmap;
    }
}
