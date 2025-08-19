package X;

import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10HN, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10HN extends C1DXP {
    public final View L0;
    public final Lazy P0;
    public final Lazy V0;
    public final Lazy b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10HN(View view, InterfaceC1477705jg clickListener) {
        super(view, "recommend_collection_folder", clickListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.L0 = view;
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 258));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 259));
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 220));
    }
}
