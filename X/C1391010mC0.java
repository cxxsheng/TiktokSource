package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mC0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391010mC0 {
    public final ViewGroup LIZ;
    public final C1391150mCE LIZIZ;
    public final InterfaceC1390750mBa LIZJ;
    public View LIZLLL;
    public RecyclerView LJ;
    public RecyclerView LJFF;
    public RecyclerView LJI;
    public int LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public boolean LJIILIIL;

    public final int LIZ() {
        return ((Number) this.LJIIL.getValue()).intValue();
    }

    public final C1390730mBY LIZIZ() {
        return (C1390730mBY) this.LJIIIIZZ.getValue();
    }

    public C1391010mC0(ViewGroup parentView, C1391150mCE viewConfig, C1391050mC4 listViewAction) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(listViewAction, "listViewAction");
        this.LIZ = parentView;
        this.LIZIZ = viewConfig;
        this.LIZJ = listViewAction;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1157));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1159));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1155));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1158));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1156));
    }
}
