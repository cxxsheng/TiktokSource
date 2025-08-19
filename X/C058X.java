package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058X, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C058X {
    public static final /* synthetic */ int LJIIJ = 0;
    public final InterfaceC724980SPd LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final View LJFF = null;
    public boolean LJI;
    public final View.OnClickListener LJII;
    public final BottomBarMenu LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C058X)) {
            return false;
        }
        C058X c058x = (C058X) obj;
        return Intrinsics.areEqual(this.LIZ, c058x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c058x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c058x.LIZJ) && this.LIZLLL == c058x.LIZLLL && this.LJ == c058x.LJ && Intrinsics.areEqual(this.LJFF, c058x.LJFF) && this.LJI == c058x.LJI && Intrinsics.areEqual(this.LJII, c058x.LJII) && this.LJIIIIZZ == c058x.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c058x.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        View view = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (view == null ? 0 : view.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        View.OnClickListener onClickListener = this.LJII;
        return ((((iHashCode4 + (onClickListener != null ? onClickListener.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarItemModel(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", contentDesc=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", state=");
        sb.append(this.LJ);
        sb.append(", tagView=");
        sb.append(this.LJFF);
        sb.append(", showTag=");
        sb.append(this.LJI);
        sb.append(", onClick=");
        sb.append(this.LJII);
        sb.append(", belong=");
        sb.append(this.LJIIIIZZ);
        sb.append(", disableToast=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C058X(InterfaceC724980SPd interfaceC724980SPd, String str, String str2, int i, int i2, boolean z, View.OnClickListener onClickListener, BottomBarMenu bottomBarMenu, String str3) {
        this.LIZ = interfaceC724980SPd;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJI = z;
        this.LJII = onClickListener;
        this.LJIIIIZZ = bottomBarMenu;
        this.LJIIIZ = str3;
    }
}
