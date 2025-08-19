package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738490SrE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final int LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C738490SrE)) {
            return false;
        }
        C738490SrE c738490SrE = (C738490SrE) obj;
        return Intrinsics.areEqual(this.LIZ, c738490SrE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c738490SrE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c738490SrE.LIZJ) && this.LIZLLL == c738490SrE.LIZLLL && this.LJ == c738490SrE.LJ && Float.compare(this.LJFF, c738490SrE.LJFF) == 0 && this.LJI == c738490SrE.LJI && Intrinsics.areEqual(this.LJII, c738490SrE.LJII) && this.LJIIIIZZ == c738490SrE.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + this.LJI) * 31;
        String str = this.LJII;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectTextParam(stickerId=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", jsonParams=");
        sb.append(this.LIZJ);
        sb.append(", layerWeight=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", offSetY=");
        sb.append(this.LJFF);
        sb.append(", type=");
        sb.append(this.LJI);
        sb.append(", fontPath=");
        sb.append(this.LJII);
        sb.append(", isItalic=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C738490SrE(String stickerId, String path, String jsonParams, int i, float f, int i2, String str) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        this.LIZ = stickerId;
        this.LIZIZ = path;
        this.LIZJ = jsonParams;
        this.LIZLLL = 100;
        this.LJ = i;
        this.LJFF = f;
        this.LJI = i2;
        this.LJII = str;
        this.LJIIIIZZ = true;
    }
}
