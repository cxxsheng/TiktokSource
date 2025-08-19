package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* renamed from: X.05K2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05K2 extends RecyclerView.ViewHolder implements LayoutContainer {
    public final Function1<Challenge, Unit> a;
    public final Function2<Challenge, Integer, Unit> b;

    @Override // kotlinx.android.extensions.LayoutContainer
    public final View getContainerView() {
        return this.itemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C05K2(View itemView, Function1<? super Challenge, Unit> function1, Function2<? super Challenge, ? super Integer, Unit> function2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = function1;
        this.b = function2;
    }
}
