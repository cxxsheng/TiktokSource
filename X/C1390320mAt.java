package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390320mAt {
    public final ViewGroup LIZ;
    public final InterfaceC1390530mBE LIZIZ;
    public View LIZJ;
    public RecyclerView LIZLLL;
    public RecyclerView LJ;
    public int LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final int LIZ() {
        return ((Number) this.LJIIIZ.getValue()).intValue();
    }

    public C1390320mAt(ViewGroup parentView, C1390480mB9 beautyListAction) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(beautyListAction, "beautyListAction");
        this.LIZ = parentView;
        this.LIZIZ = beautyListAction;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 844));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 842));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 845));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 843));
    }
}
