package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698100RJt {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Bitmap LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public Integer LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C698100RJt)) {
            return false;
        }
        C698100RJt c698100RJt = (C698100RJt) obj;
        return this.LIZ == c698100RJt.LIZ && this.LIZIZ == c698100RJt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c698100RJt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c698100RJt.LIZLLL) && Intrinsics.areEqual(this.LJ, c698100RJt.LJ) && Intrinsics.areEqual(this.LJFF, c698100RJt.LJFF) && this.LJI == c698100RJt.LJI && this.LJII == c698100RJt.LJII && this.LJIIIIZZ == c698100RJt.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c698100RJt.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Bitmap bitmap = this.LIZLLL;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIIIZZ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Integer num = this.LJIIIZ;
        return i3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDPhotoEffectResult(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", localPath=");
        sb.append(this.LIZJ);
        sb.append(", bmp=");
        sb.append(this.LIZLLL);
        sb.append(", textureDesc=");
        sb.append(this.LJ);
        sb.append(", shootBy=");
        sb.append(this.LJFF);
        sb.append(", startTime=");
        sb.append(this.LJI);
        sb.append(", endTime=");
        sb.append(this.LJII);
        sb.append(", duration=");
        sb.append(this.LJIIIIZZ);
        sb.append(", iso=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C698100RJt(int i, int i2, String localPath, Bitmap bitmap, String str, String shootBy, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(shootBy, "shootBy");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = localPath;
        this.LIZLLL = bitmap;
        this.LJ = str;
        this.LJFF = shootBy;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = j3;
        this.LJIIIZ = null;
    }
}
