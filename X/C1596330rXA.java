package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596330rXA {
    public final int LIZ;
    public final int LIZIZ;
    public final RenderPiece LIZJ;
    public final IImageModel LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public final C1596460rXN LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1596330rXA)) {
            return false;
        }
        C1596330rXA c1596330rXA = (C1596330rXA) obj;
        return this.LIZ == c1596330rXA.LIZ && this.LIZIZ == c1596330rXA.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1596330rXA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1596330rXA.LIZLLL) && this.LJ == c1596330rXA.LJ && this.LJFF == c1596330rXA.LJFF && Float.compare(this.LJI, c1596330rXA.LJI) == 0 && Intrinsics.areEqual(this.LJII, c1596330rXA.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        IImageModel iImageModel = this.LIZLLL;
        int iHashCode2 = (((((((iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + Float.floatToIntBits(this.LJI)) * 31;
        C1596460rXN c1596460rXN = this.LJII;
        return iHashCode2 + (c1596460rXN != null ? c1596460rXN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncPieceInfo(startIndex=");
        sb.append(this.LIZ);
        sb.append(", endIndex=");
        sb.append(this.LIZIZ);
        sb.append(", tar=");
        sb.append(this.LIZJ);
        sb.append(", toloadImg=");
        sb.append(this.LIZLLL);
        sb.append(", w=");
        sb.append(this.LJ);
        sb.append(", h=");
        sb.append(this.LJFF);
        sb.append(", scale=");
        sb.append(this.LJI);
        sb.append(", placeHolderSpan=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1596330rXA(int i, int i2, RenderPiece tar, IImageModel iImageModel, int i3, int i4, float f, C1596460rXN c1596460rXN) {
        Intrinsics.checkNotNullParameter(tar, "tar");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = tar;
        this.LIZLLL = iImageModel;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = f;
        this.LJII = c1596460rXN;
    }
}
