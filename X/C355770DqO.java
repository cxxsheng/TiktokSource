package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C355770DqO extends AbstractC356380DrN {
    public final View LIZIZ;

    @Override // X.AbstractC356380DrN
    public final View LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C355770DqO(View platformView) {
        Intrinsics.checkNotNullParameter(platformView, "platformView");
        Context context = platformView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context);
        this.LIZIZ = platformView;
    }

    public final void LIZIZ(C356480DrX viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel.LIZ) {
            this.LIZIZ.setVisibility(0);
        } else {
            this.LIZIZ.setVisibility(8);
        }
    }
}
