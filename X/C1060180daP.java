package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060180daP extends AbstractC1038750d1q<C961790b1i, C1060140daL> {
    public final C1055690dTA LJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0b1i] */
    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1060140daL(this.LJ, new InterfaceC374110Ees() { // from class: X.0b1i
            public final boolean LIZ = false;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C961790b1i) {
                    return CheckNpe.checkEqual(((C961790b1i) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("InputPanelHolderState:%s", LIZ());
            }
        });
    }

    public C1060180daP(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        final C1060140daL viewModel = (C1060140daL) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C1055690dTA c1055690dTA = this.LJ;
        return new BaseCmtInputModule<C961790b1i, C1060140daL>(c1055690dTA, viewModel) { // from class: X.0daR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1055690dTA, viewModel);
                Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            }
        };
    }
}
