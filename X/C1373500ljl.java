package X;

import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373500ljl {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ToolsSeekBarState.Action LJ;
    public final boolean LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373500ljl) {
            return CheckNpe.checkEqual(((C1373500ljl) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneClickFilmProgressBarState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1373500ljl(boolean z, boolean z2, int i, int i2, ToolsSeekBarState.Action progressAction, boolean z3, int i3, int i4, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = progressAction;
        this.LJFF = z3;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = z5;
    }

    public static C1373500ljl LIZ(C1373500ljl c1373500ljl, boolean z, boolean z2, int i, int i2, ToolsSeekBarState.Action action, boolean z3, int i3, int i4, boolean z4, boolean z5, int i5) {
        boolean z6 = z5;
        boolean z7 = z4;
        int i6 = i4;
        int i7 = i3;
        boolean z8 = z3;
        ToolsSeekBarState.Action progressAction = action;
        int i8 = i2;
        int i9 = i;
        boolean z9 = z2;
        boolean z10 = z;
        if ((i5 & 1) != 0) {
            z10 = c1373500ljl.LIZ;
        }
        if ((i5 & 2) != 0) {
            z9 = c1373500ljl.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            i9 = c1373500ljl.LIZJ;
        }
        if ((i5 & 8) != 0) {
            i8 = c1373500ljl.LIZLLL;
        }
        if ((i5 & 16) != 0) {
            progressAction = c1373500ljl.LJ;
        }
        if ((i5 & 32) != 0) {
            z8 = c1373500ljl.LJFF;
        }
        if ((i5 & 64) != 0) {
            i7 = c1373500ljl.LJI;
        }
        if ((i5 & 128) != 0) {
            i6 = c1373500ljl.LJII;
        }
        if ((i5 & 256) != 0) {
            z7 = c1373500ljl.LJIIIIZZ;
        }
        if ((i5 & 512) != 0) {
            z6 = c1373500ljl.LJIIIZ;
        }
        c1373500ljl.getClass();
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        return new C1373500ljl(z10, z9, i9, i8, progressAction, z8, i7, i6, z7, z6);
    }
}
