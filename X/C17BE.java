package X;

import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BE, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BE {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final View LIZLLL;
    public final boolean LJ;
    public final C17NH LJFF;
    public final String LJI;
    public final C171D LJII;
    public final C902250ZKy LJIIIIZZ;
    public final C17CN LJIIIZ;
    public final C21031617Bv LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17BE)) {
            return false;
        }
        C17BE c17be = (C17BE) obj;
        return this.LIZ == c17be.LIZ && this.LIZIZ == c17be.LIZIZ && this.LIZJ == c17be.LIZJ && Intrinsics.areEqual(this.LIZLLL, c17be.LIZLLL) && this.LJ == c17be.LJ && Intrinsics.areEqual(this.LJFF, c17be.LJFF) && Intrinsics.areEqual(this.LJI, c17be.LJI) && Intrinsics.areEqual(this.LJII, c17be.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c17be.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c17be.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c17be.LJIIJ) && this.LJIIJJI == c17be.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C171D c171d = this.LJII;
        int iHashCode3 = (iHashCode2 + (c171d == null ? 0 : c171d.hashCode())) * 31;
        C902250ZKy c902250ZKy = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (c902250ZKy == null ? 0 : c902250ZKy.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        C21031617Bv c21031617Bv = this.LJIIJ;
        return ((iHashCode4 + (c21031617Bv != null ? c21031617Bv.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[containerWidth = ");
        sb.append(this.LIZ);
        sb.append(", containerHeight = ");
        sb.append(this.LIZIZ);
        sb.append(", isFullScreen = ");
        sb.append(this.LIZJ);
        sb.append(", isPortrait = ");
        sb.append(this.LJ);
        sb.append(", seiRaw = ");
        sb.append(this.LJI);
        sb.append(", statusBarOption = ");
        sb.append(this.LJIIIZ);
        sb.append(", componentsOption = ");
        C21031617Bv c21031617Bv = this.LJIIJ;
        String strRelease = null;
        if (c21031617Bv != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pkProgressBarOption = ");
            C903360ZPf c903360ZPf = c21031617Bv.LIZ;
            if (c903360ZPf != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PkProgressBarOption(transForPkBar=");
                sb3.append(c903360ZPf.LIZ);
                sb3.append(", pkBarHeight=");
                sb3.append(c903360ZPf.LIZIZ);
                sb3.append(')');
                strRelease = StringBuilderCache.release(sb3);
            }
            sb2.append(strRelease);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C17BE(int i, int i2, boolean z, View playerView, boolean z2, LiveMode liveMode, String str, C902250ZKy c902250ZKy, C17CN statusBarOption, C21031617Bv c21031617Bv, boolean z3) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(statusBarOption, "statusBarOption");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = playerView;
        this.LJ = z2;
        this.LJFF = liveMode;
        this.LJI = str;
        this.LJII = null;
        this.LJIIIIZZ = c902250ZKy;
        this.LJIIIZ = statusBarOption;
        this.LJIIJ = c21031617Bv;
        this.LJIIJJI = z3;
    }
}
