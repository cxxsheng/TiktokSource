package X;

import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373580ljt {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ToolsSeekBarState.Action LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Pair<Integer, Integer> LJII;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373580ljt) {
            return CheckNpe.checkEqual(((C1373580ljt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniBeautyPanelStates:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1373580ljt(boolean z, boolean z2, int i, int i2, ToolsSeekBarState.Action progressAction, boolean z3, boolean z4, Pair<Integer, Integer> previewMargin) {
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        Intrinsics.checkNotNullParameter(previewMargin, "previewMargin");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = progressAction;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = previewMargin;
    }

    public static C1373580ljt LIZ(C1373580ljt c1373580ljt, boolean z, boolean z2, int i, int i2, ToolsSeekBarState.Action action, boolean z3, boolean z4, Pair pair, int i3) {
        Pair previewMargin = pair;
        boolean z5 = z4;
        boolean z6 = z3;
        ToolsSeekBarState.Action progressAction = action;
        int i4 = i2;
        int i5 = i;
        boolean z7 = z2;
        boolean z8 = z;
        if ((i3 & 1) != 0) {
            z8 = c1373580ljt.LIZ;
        }
        if ((i3 & 2) != 0) {
            z7 = c1373580ljt.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i5 = c1373580ljt.LIZJ;
        }
        if ((i3 & 8) != 0) {
            i4 = c1373580ljt.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            progressAction = c1373580ljt.LJ;
        }
        if ((i3 & 32) != 0) {
            z6 = c1373580ljt.LJFF;
        }
        if ((i3 & 64) != 0) {
            z5 = c1373580ljt.LJI;
        }
        if ((i3 & 128) != 0) {
            previewMargin = c1373580ljt.LJII;
        }
        c1373580ljt.getClass();
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        Intrinsics.checkNotNullParameter(previewMargin, "previewMargin");
        return new C1373580ljt(z8, z7, i5, i4, progressAction, z6, z5, previewMargin);
    }
}
