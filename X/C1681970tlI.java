package X;

import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681970tlI {
    public final PadMultiScreenState LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1681970tlI() {
        this((PadMultiScreenState) null, 0, (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1681970tlI) {
            return CheckNpe.checkEqual(((C1681970tlI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InternalSplitStatus:%s,%s,%s,%s,%s", LIZ());
    }

    public C1681970tlI(PadMultiScreenState status, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
    }

    public /* synthetic */ C1681970tlI(PadMultiScreenState padMultiScreenState, int i, int i2, boolean z, int i3) {
        this((i3 & 1) != 0 ? PadMultiScreenState.PAD_MULTI_STATE_CLOSED : padMultiScreenState, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z, false);
    }
}
