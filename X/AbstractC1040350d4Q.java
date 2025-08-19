package X;

import X.InterfaceC961310b0w;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1040350d4Q<S extends InterfaceC961310b0w> implements InterfaceC788970UqS {
    public InterfaceC1040380d4T LIZ;
    public InterfaceC788980UqT LIZIZ;
    public Context LIZJ;
    public S LIZLLL;
    public RecyclerView.ViewHolder LJ;
    public View LJFF;

    public boolean LJIIJ() {
        return false;
    }

    public abstract void LJIILL(S s);

    public S LJIJI(Object obj) {
        return null;
    }

    public S LJIJJ(Object obj, Object obj2) {
        return null;
    }

    @Deprecated(message = "仅用于特殊情况下，不改变ViewState而更新UI的场景")
    public void LJIJJLI() {
    }

    public final Context LJIIIZ() {
        Context context = this.LIZJ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final RecyclerView.ViewHolder LJIIJJI() {
        RecyclerView.ViewHolder viewHolder = this.LJ;
        if (viewHolder != null) {
            return viewHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("holder");
        return null;
    }

    public final View LJIIL() {
        View view = this.LJFF;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemView");
        return null;
    }

    public <T> void LJIILLIIL(T t2) {
        LJIL(LJIJI(t2));
    }

    public final <SS extends InterfaceC961310b0w, T extends AbstractC1040350d4Q<SS>> T LJIIIIZZ(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        InterfaceC1040380d4T interfaceC1040380d4T = this.LIZ;
        if (interfaceC1040380d4T != null) {
            return (T) interfaceC1040380d4T.get(c);
        }
        return null;
    }

    public final <T extends InterfaceC788970UqS> T LJIILIIL(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        InterfaceC788980UqT interfaceC788980UqT = this.LIZIZ;
        if (interfaceC788980UqT != null) {
            return (T) interfaceC788980UqT.getService(c);
        }
        return null;
    }

    public final void LJIJ(Function1<? super S, ? extends S> reducer) {
        S sInvoke;
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        S s = this.LIZLLL;
        if (s != null) {
            sInvoke = reducer.invoke(s);
        } else {
            sInvoke = null;
        }
        LJIL(sInvoke);
    }

    public final void LJIL(S s) {
        if (s == null) {
            return;
        }
        if (LJIIJ()) {
            this.LIZLLL = s;
        }
        if (LJIIJ() || !Intrinsics.areEqual(this.LIZLLL, s)) {
            LJIILL(s);
            this.LIZLLL = s;
        }
    }

    public <S, T> void LJIIZILJ(S s, T t2) {
        LJIL(LJIJJ(s, t2));
    }

    public void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LJFF = itemView;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZJ = context;
        this.LJ = holder;
    }
}
