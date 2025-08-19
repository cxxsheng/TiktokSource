package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420990GVy {
    public final Function0<Unit> LIZ;
    public final Function1<List<String>, Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Function1<List<C421110GWk>, Unit> LIZLLL;
    public final Function0<Boolean> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420990GVy) {
            return CheckNpe.checkEqual(((C420990GVy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationAddKeywordsPanelAction:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C420990GVy(Function0<Unit> clickBack, Function1<? super List<String>, Unit> clickFinish, Function1<? super Boolean, Unit> enableOrDisableFinishButton, Function1<? super List<C421110GWk>, Unit> setInitialKeywords, Function0<Boolean> isEditingMode) {
        Intrinsics.checkNotNullParameter(clickBack, "clickBack");
        Intrinsics.checkNotNullParameter(clickFinish, "clickFinish");
        Intrinsics.checkNotNullParameter(enableOrDisableFinishButton, "enableOrDisableFinishButton");
        Intrinsics.checkNotNullParameter(setInitialKeywords, "setInitialKeywords");
        Intrinsics.checkNotNullParameter(isEditingMode, "isEditingMode");
        this.LIZ = clickBack;
        this.LIZIZ = clickFinish;
        this.LIZJ = enableOrDisableFinishButton;
        this.LIZLLL = setInitialKeywords;
        this.LJ = isEditingMode;
    }
}
