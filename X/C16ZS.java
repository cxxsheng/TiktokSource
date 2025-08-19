package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* renamed from: X.16ZS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZS extends RecyclerView.ViewHolder implements LayoutContainer {
    public final C16ZW a;
    public final Function1<C16ZF, Unit> b;

    @Override // kotlinx.android.extensions.LayoutContainer
    public final View getContainerView() {
        return this.itemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C16ZS(C16ZW marketingToolsInjection, View itemView, Function1<? super C16ZF, Unit> onItemClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(marketingToolsInjection, "marketingToolsInjection");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = marketingToolsInjection;
        this.b = onItemClickListener;
    }
}
