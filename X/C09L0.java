package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* renamed from: X.09L0, reason: invalid class name */
/* loaded from: classes45.dex */
public class C09L0 extends RecyclerView.ViewHolder implements LayoutContainer {
    public final int a;
    public boolean b;
    public boolean c;
    public boolean d;

    public void LLJILJIL() {
    }

    public void onDetached() {
    }

    public void onViewRecycled() {
    }

    public int T() {
        return this.a;
    }

    @Override // kotlinx.android.extensions.LayoutContainer
    public final View getContainerView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09L0(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = -1;
    }
}
