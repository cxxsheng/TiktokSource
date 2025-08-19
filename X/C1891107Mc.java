package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1891107Mc {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final ImageModel LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1891107Mc)) {
            return false;
        }
        C1891107Mc c1891107Mc = (C1891107Mc) obj;
        return this.LIZ == c1891107Mc.LIZ && this.LIZIZ == c1891107Mc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1891107Mc.LIZJ) && this.LIZLLL == c1891107Mc.LIZLLL && this.LJ == c1891107Mc.LJ && this.LJFF == c1891107Mc.LJFF && Intrinsics.areEqual(this.LJI, c1891107Mc.LJI);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        ImageModel imageModel = this.LJI;
        return iHashCode + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptionDescVO(imageResId=");
        sb.append(this.LIZ);
        sb.append(", textResId=");
        sb.append(this.LIZIZ);
        sb.append(", textStr=");
        sb.append(this.LIZJ);
        sb.append(", showDot=");
        sb.append(this.LIZLLL);
        sb.append(", isEmpty=");
        sb.append(this.LJ);
        sb.append(", forceShowDot=");
        sb.append(this.LJFF);
        sb.append(", imageModel=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(C1891107Mc vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        if (vo.LIZ != this.LIZ || vo.LIZIZ != this.LIZIZ || !Intrinsics.areEqual(vo.LIZJ, this.LIZJ) || vo.LIZLLL != this.LIZLLL || vo.LJ != this.LJ || vo.LJFF != this.LJFF) {
            return false;
        }
        return true;
    }

    public C1891107Mc(int i, int i2, String str, boolean z, boolean z2, boolean z3, ImageModel imageModel, int i3) {
        str = (i3 & 4) != 0 ? "" : str;
        z = (i3 & 8) != 0 ? false : z;
        z2 = (i3 & 16) != 0 ? false : z2;
        z3 = (i3 & 32) != 0 ? false : z3;
        imageModel = (i3 & 64) != 0 ? null : imageModel;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = imageModel;
    }
}
