package X;

import android.view.View;
import com.bytedance.android.live.core.widget.HSImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659260Pmj {
    public final View LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final String LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C659260Pmj)) {
            return false;
        }
        C659260Pmj c659260Pmj = (C659260Pmj) obj;
        return Intrinsics.areEqual(this.LIZ, c659260Pmj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c659260Pmj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c659260Pmj.LIZJ) && this.LIZLLL == c659260Pmj.LIZLLL && Float.compare(this.LJ, c659260Pmj.LJ) == 0 && Float.compare(this.LJFF, c659260Pmj.LJFF) == 0 && Intrinsics.areEqual(this.LJI, c659260Pmj.LJI) && this.LJII == c659260Pmj.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c659260Pmj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c659260Pmj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c659260Pmj.LJIIJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        View view2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view2 == null ? 0 : view2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31;
        String str2 = this.LJI;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "TakeOverInfo(takeOverView=" + this.LIZ + ", takeOverBgView=" + this.LIZIZ + ", uid=" + this.LIZJ + ", useCustomVector=" + this.LIZLLL + ", customX=" + this.LJ + ", customY=" + this.LJFF + ", avatarUrl=" + this.LJI + ", noAvatar=" + this.LJII + ", shape=" + this.LJIIIIZZ + ", radius=" + this.LJIIIZ + ", linkType=" + this.LJIIJ + ')';
    }

    public C659260Pmj(View view, HSImageView hSImageView, String str, boolean z, float f, float f2, String str2, boolean z2, String str3, Integer num, String linkType, int i) {
        z = (i & 8) != 0 ? false : z;
        f = (i & 16) != 0 ? 0.0f : f;
        f2 = (i & 32) != 0 ? 0.0f : f2;
        str2 = (i & 64) != 0 ? null : str2;
        z2 = (i & 128) != 0 ? false : z2;
        str3 = (i & 256) != 0 ? "circle" : str3;
        num = (i & 512) != 0 ? 0 : num;
        linkType = (i & 1024) != 0 ? "" : linkType;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        this.LIZ = view;
        this.LIZIZ = hSImageView;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = str2;
        this.LJII = z2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = num;
        this.LJIIJ = linkType;
    }
}
