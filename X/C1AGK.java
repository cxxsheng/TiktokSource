package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AGK<Item> extends C1AGL<Item, C1AGN<Item>> implements InterfaceC2180211AEe<Item, C1AGN<Item>> {
    public C1AGK(int i) {
        super(i);
    }

    @Override // X.InterfaceC2180191AEc
    public final void LJI(RecyclerView.ViewHolder viewHolder) {
        C2180341AEr.LIZ(this, viewHolder);
    }

    @Override // X.InterfaceC2180191AEc
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C2180341AEr.LIZIZ(this, viewHolder);
    }

    @Override // X.InterfaceC2180191AEc
    public final boolean LJII(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }

    @Override // X.InterfaceC2180191AEc
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        Object holder = (C1AGN) viewHolder;
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC2180361AEt) {
            ((InterfaceC2180361AEt) holder).LIZIZ();
        }
    }

    @Override // X.C1AGL
    public final C1AGN<Item> LJIIIZ(View view, C2180391AEw<Item, ?, ?> manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        return new C1AGN<>(view, manager);
    }

    @Override // X.InterfaceC2180211AEe
    public final void LIZ(RecyclerView.ViewHolder viewHolder, C1ADX c1adx, C2180391AEw manager) {
        Function1<? super VH, Unit> function1;
        C1AGN holder = (C1AGN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(manager, "manager");
        holder.h2(c1adx);
        if (c1adx instanceof C1ADG) {
            Function1<? super VH, Unit> function12 = this.LJI;
            if (function12 != 0) {
                function12.invoke(holder);
                return;
            }
            return;
        }
        if (c1adx instanceof C1ADJ) {
            Function2<? super VH, ? super Throwable, Unit> function2 = this.LJFF;
            if (function2 == 0) {
                return;
            }
            function2.invoke(holder, ((C1ADJ) c1adx).LIZIZ);
            return;
        }
        if ((c1adx instanceof C1ADF) || !(c1adx instanceof C1ADH) || (function1 = this.LJII) == 0) {
            return;
        }
        function1.invoke(holder);
    }
}
