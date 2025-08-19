package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377850lqm {
    public final Function1<Long, Unit> LIZ;
    public final Function1<Long, Unit> LIZIZ;
    public final Function1<Long, Unit> LIZJ;
    public final Function1<Long, Unit> LIZLLL;
    public final Function1<Long, Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1377850lqm) {
            return CheckNpe.checkEqual(((C1377850lqm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameTextReporterListeners:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1377850lqm(Function1<? super Long, Unit> selectMVTextListener, Function1<? super Long, Unit> editMVTextListener, Function1<? super Long, Unit> completeMVTextListener, Function1<? super Long, Unit> saveMVTextListener, Function1<? super Long, Unit> cancelMVTextListener) {
        Intrinsics.checkNotNullParameter(selectMVTextListener, "selectMVTextListener");
        Intrinsics.checkNotNullParameter(editMVTextListener, "editMVTextListener");
        Intrinsics.checkNotNullParameter(completeMVTextListener, "completeMVTextListener");
        Intrinsics.checkNotNullParameter(saveMVTextListener, "saveMVTextListener");
        Intrinsics.checkNotNullParameter(cancelMVTextListener, "cancelMVTextListener");
        this.LIZ = selectMVTextListener;
        this.LIZIZ = editMVTextListener;
        this.LIZJ = completeMVTextListener;
        this.LIZLLL = saveMVTextListener;
        this.LJ = cancelMVTextListener;
    }
}
