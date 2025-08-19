package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pan, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651860Pan extends RecyclerView.ViewHolder {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C651860Pan(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 441));
    }
}
