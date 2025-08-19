package X;

import android.view.View;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194924117v {
    public final View LIZ;
    public final C378970Emi LIZIZ;
    public final MateApplyViewModel LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194924117v) {
            return CheckNpe.checkEqual(((C194924117v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnClickRightBtnParam:%s,%s,%s", LIZ());
    }

    public C194924117v(View view, C378970Emi item, MateApplyViewModel viewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = view;
        this.LIZIZ = item;
        this.LIZJ = viewModel;
    }
}
