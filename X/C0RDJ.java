package X;

import android.animation.AnimatorSet;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RDJ, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RDJ extends C0RDH {
    public final String LJ = "TOOL_BAR_TAG";

    @Override // X.C0RDH
    public final float LJII(C0RDL iUpdateView) {
        Intrinsics.checkNotNullParameter(iUpdateView, "iUpdateView");
        if (Intrinsics.areEqual(this.LJ, "TOOL_BAR_TAG")) {
            View iconView = iUpdateView.getIconView();
            if (iconView != null) {
                return iconView.getRotation();
            }
            return 0.0f;
        }
        return iUpdateView.LLJLLL().getRotation();
    }

    @Override // X.C0RDH
    public final void LIZ(AnimatorSet.Builder builder, List<? extends C0RDL> iUpdateViewList) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(iUpdateViewList, "iUpdateViewList");
        int i = this.LIZIZ;
        if (i == 0) {
            builder.before(C0RDH.LIZJ(iUpdateViewList));
        } else {
            if (i != 270) {
                return;
            }
            builder.with(C0RDH.LIZLLL(iUpdateViewList));
        }
    }

    @Override // X.C0RDH
    public final void LJIIIIZZ(C0RDL iUpdateView, boolean z) {
        Intrinsics.checkNotNullParameter(iUpdateView, "iUpdateView");
        if (Intrinsics.areEqual(this.LJ, "TOOL_BAR_TAG")) {
            View iconView = iUpdateView.getIconView();
            if (iconView != null) {
                iconView.setEnabled(z);
                return;
            }
            return;
        }
        iUpdateView.LLJLLL().setEnabled(z);
    }

    @Override // X.C0RDH
    public final void LJIIIZ(C0RDL iUpdateView, float f) {
        Intrinsics.checkNotNullParameter(iUpdateView, "iUpdateView");
        if (Intrinsics.areEqual(this.LJ, "TOOL_BAR_TAG")) {
            View iconView = iUpdateView.getIconView();
            if (iconView != null) {
                iconView.setRotation(f);
                return;
            }
            return;
        }
        iUpdateView.LLJLLL().setRotation(f);
    }
}
