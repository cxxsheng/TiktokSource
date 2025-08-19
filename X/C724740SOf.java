package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724740SOf {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Position LJ;
    public final Function0<Unit> LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final View LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;

    public C724740SOf() {
        this(false, 0, null, false, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C724740SOf)) {
            return false;
        }
        C724740SOf c724740SOf = (C724740SOf) obj;
        return this.LIZ == c724740SOf.LIZ && this.LIZIZ == c724740SOf.LIZIZ && this.LIZJ == c724740SOf.LIZJ && this.LIZLLL == c724740SOf.LIZLLL && this.LJ == c724740SOf.LJ && Intrinsics.areEqual(this.LJFF, c724740SOf.LJFF) && this.LJI == c724740SOf.LJI && this.LJII == c724740SOf.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c724740SOf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c724740SOf.LJIIIZ) && this.LJIIJ == c724740SOf.LJIIJ && this.LJIIJJI == c724740SOf.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        Function0<Unit> function0 = this.LJFF;
        int iHashCode2 = (((((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        View view = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (view == null ? 0 : view.hashCode())) * 31;
        Function0<Unit> function02 = this.LJIIIZ;
        return ((((iHashCode3 + (function02 != null ? function02.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "MultiTabConfig(enableNullButton=" + this.LIZ + ", tabIndicatorColor=" + this.LIZIZ + ", tabTextColor=" + this.LIZJ + ", tabSelectedColor=" + this.LIZLLL + ", multiTabPosition=" + this.LJ + ", onNullButtonClick=" + this.LJFF + ", isFromCover=" + this.LJI + ", enableExtendFunction=" + this.LJII + ", extendFunctionView=" + this.LJIIIIZZ + ", onExtendViewClick=" + this.LJIIIZ + ", disableTabIndicator=" + this.LJIIJ + ", hideClearLayout=" + this.LJIIJJI + ')';
    }

    public C724740SOf(boolean z, int i, Function0 function0, boolean z2, int i2) {
        int i3;
        int i4;
        Position multiTabPosition;
        z = (i2 & 1) != 0 ? true : z;
        if ((i2 & 2) != 0) {
            i3 = R.color.__res_0x7f0623c5;
        } else {
            i3 = 0;
        }
        i = (i2 & 4) != 0 ? R.color.__res_0x7f0602e3 : i;
        if ((i2 & 8) != 0) {
            i4 = R.color.white;
        } else {
            i4 = 0;
        }
        if ((i2 & 16) != 0) {
            multiTabPosition = Position.UP;
        } else {
            multiTabPosition = null;
        }
        function0 = (i2 & 32) != 0 ? null : function0;
        z2 = (i2 & 1024) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(multiTabPosition, "multiTabPosition");
        this.LIZ = z;
        this.LIZIZ = i3;
        this.LIZJ = i;
        this.LIZLLL = i4;
        this.LJ = multiTabPosition;
        this.LJFF = function0;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = z2;
        this.LJIIJJI = false;
    }
}
