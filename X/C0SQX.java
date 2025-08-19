package X;

import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQX, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SQX {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ToolsSeekBarState.Action LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SQX) {
            return CheckNpe.checkEqual(((C0SQX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullScreenState:%s,%s,%s,%s", LIZIZ());
    }

    public C0SQX(boolean z, int i, int i2, ToolsSeekBarState.Action progressAction) {
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = progressAction;
    }

    public static C0SQX LIZ(C0SQX c0sqx, boolean z, int i, int i2, ToolsSeekBarState.Action progressAction, int i3) {
        if ((i3 & 1) != 0) {
            z = c0sqx.LIZ;
        }
        if ((i3 & 2) != 0) {
            i = c0sqx.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i2 = c0sqx.LIZJ;
        }
        if ((i3 & 8) != 0) {
            progressAction = c0sqx.LIZLLL;
        }
        c0sqx.getClass();
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        return new C0SQX(z, i, i2, progressAction);
    }
}
