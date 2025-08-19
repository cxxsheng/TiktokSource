package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816950VuU extends RecyclerView.ViewHolder {
    public final Function2<Integer, C806850VeC, Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C816950VuU(View itemView, Function2<? super Integer, ? super C806850VeC, Unit> onClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = onClickListener;
    }
}
