package X;

import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373200ljH {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ToolsSeekBarState.Action LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373200ljH) {
            return CheckNpe.checkEqual(((C1373200ljH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesProcessStates:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1373200ljH(boolean z, boolean z2, int i, int i2, ToolsSeekBarState.Action progressAction, boolean z3, boolean z4, int i3) {
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = progressAction;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = i3;
    }

    public static C1373200ljH LIZ(C1373200ljH c1373200ljH, boolean z, int i, int i2, ToolsSeekBarState.Action action, boolean z2, int i3, int i4) {
        boolean z3;
        int i5 = i3;
        boolean z4 = z2;
        ToolsSeekBarState.Action progressAction = action;
        int i6 = i2;
        int i7 = i;
        boolean z5 = z;
        boolean z6 = false;
        if ((i4 & 1) != 0) {
            z3 = c1373200ljH.LIZ;
        } else {
            z3 = false;
        }
        if ((i4 & 2) != 0) {
            z5 = c1373200ljH.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            i7 = c1373200ljH.LIZJ;
        }
        if ((i4 & 8) != 0) {
            i6 = c1373200ljH.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            progressAction = c1373200ljH.LJ;
        }
        if ((i4 & 32) != 0) {
            z4 = c1373200ljH.LJFF;
        }
        if ((i4 & 64) != 0) {
            z6 = c1373200ljH.LJI;
        }
        if ((i4 & 128) != 0) {
            i5 = c1373200ljH.LJII;
        }
        c1373200ljH.getClass();
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        return new C1373200ljH(z3, z5, i7, i6, progressAction, z4, z6, i5);
    }
}
