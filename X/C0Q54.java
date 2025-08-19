package X;

import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q54, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q54 extends C668770Q4y {
    public final List<Integer> LJIIJ;
    public final List<Integer> LJIIJJI;

    public C0Q54() {
        throw null;
    }

    @Override // X.C668770Q4y
    public final List<Integer> LIZ() {
        return this.LJIIJJI;
    }

    public C0Q54(int i, List list, int i2, boolean z, int i3, boolean z2, C0CD0 c0cd0, Triple mAbsContainerWHAndReason, List list2, int i4) {
        C0Q5F traceInfo;
        C0CD0 c0cd02 = c0cd0;
        boolean z3 = z2;
        boolean z4 = z;
        int i5 = (i4 & 4) != 0 ? 0 : i2;
        if ((i4 & 8) != 0) {
            traceInfo = new C0Q5F(new StringBuilder());
        } else {
            traceInfo = null;
        }
        z4 = (i4 & 16) != 0 ? true : z4;
        z3 = (i4 & 64) != 0 ? false : z3;
        c0cd02 = (i4 & 128) != 0 ? null : c0cd02;
        List list3 = (i4 & 512) == 0 ? list2 : null;
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(mAbsContainerWHAndReason, "mAbsContainerWHAndReason");
        super(i, i5, traceInfo, z4, i3, z3, c0cd02, mAbsContainerWHAndReason, list3, null, 512);
        this.LJIIJ = list;
        this.LJIIJJI = list3;
    }
}
