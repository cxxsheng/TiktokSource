package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* renamed from: X.05K7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05K7 extends RecyclerView.ViewHolder implements LayoutContainer {
    public final View a;

    @Override // kotlinx.android.extensions.LayoutContainer
    public final View getContainerView() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05K7(View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }
}
