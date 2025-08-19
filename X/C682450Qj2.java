package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682450Qj2 {
    public final List<AbstractC682440Qj1> LIZ;
    public final Pair<AbstractC682440Qj1, Boolean> LIZIZ;
    public final Pair<AbstractC682440Qj1, Boolean> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C682450Qj2) {
            return CheckNpe.checkEqual(((C682450Qj2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordDockBarStatus:%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C682450Qj2(List<? extends AbstractC682440Qj1> slotItems, Pair<? extends AbstractC682440Qj1, Boolean> showingLeftSlotItem, Pair<? extends AbstractC682440Qj1, Boolean> showingRightSlotItem, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(slotItems, "slotItems");
        Intrinsics.checkNotNullParameter(showingLeftSlotItem, "showingLeftSlotItem");
        Intrinsics.checkNotNullParameter(showingRightSlotItem, "showingRightSlotItem");
        this.LIZ = slotItems;
        this.LIZIZ = showingLeftSlotItem;
        this.LIZJ = showingRightSlotItem;
        this.LIZLLL = z;
        this.LJ = z2;
    }

    public static C682450Qj2 LIZ(C682450Qj2 c682450Qj2, List list, Pair pair, Pair pair2, boolean z, boolean z2, int i) {
        boolean z3 = z2;
        boolean z4 = z;
        Pair showingRightSlotItem = pair2;
        Pair showingLeftSlotItem = pair;
        List slotItems = list;
        if ((i & 1) != 0) {
            slotItems = c682450Qj2.LIZ;
        }
        if ((i & 2) != 0) {
            showingLeftSlotItem = c682450Qj2.LIZIZ;
        }
        if ((i & 4) != 0) {
            showingRightSlotItem = c682450Qj2.LIZJ;
        }
        if ((i & 8) != 0) {
            z4 = c682450Qj2.LIZLLL;
        }
        if ((i & 16) != 0) {
            z3 = c682450Qj2.LJ;
        }
        c682450Qj2.getClass();
        Intrinsics.checkNotNullParameter(slotItems, "slotItems");
        Intrinsics.checkNotNullParameter(showingLeftSlotItem, "showingLeftSlotItem");
        Intrinsics.checkNotNullParameter(showingRightSlotItem, "showingRightSlotItem");
        return new C682450Qj2(slotItems, showingLeftSlotItem, showingRightSlotItem, z4, z3);
    }
}
