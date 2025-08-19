package X;

import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.SelectActionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GRW {
    public final SelectActionType LIZ;
    public final int LIZIZ;
    public final List<C0GRV> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GRW) {
            return CheckNpe.checkEqual(((C0GRW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectAction:%s,%s,%s,%s,%s", LIZ());
    }

    public C0GRW(SelectActionType actionType, int i, List<C0GRV> selectedList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        this.LIZ = actionType;
        this.LIZIZ = i;
        this.LIZJ = selectedList;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
