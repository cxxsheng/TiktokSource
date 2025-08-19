package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.category.view.DmtStatusKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGO, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AGO<Item> implements InterfaceC2180211AEe<Item, C1AGQ<Item>> {
    public final Function2<? super Context, ? super C2180391AEw<Item, ?, ?>, ? extends DmtStatusView.Builder> LIZ;
    public final boolean LIZIZ;

    public Function2<Context, C2180391AEw<Item, ?, ?>, DmtStatusView.Builder> LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2180191AEc
    public final void LJI(RecyclerView.ViewHolder viewHolder) {
        C2180341AEr.LIZ(this, viewHolder);
    }

    @Override // X.InterfaceC2180191AEc
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C2180341AEr.LIZIZ(this, viewHolder);
    }

    public C1AGO(int i) {
        Function2<Context, C2180391AEw<?, ?, ?>, DmtStatusView.Builder> creator = DmtStatusKt.LIZ;
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        this.LIZIZ = false;
    }

    @Override // X.InterfaceC2180191AEc
    public final boolean LJII(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }

    @Override // X.InterfaceC2180191AEc
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        Object holder = (C1AGQ) viewHolder;
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC2180361AEt) {
            ((InterfaceC2180361AEt) holder).LIZIZ();
        }
    }

    @Override // X.InterfaceC2180191AEc
    public final RecyclerView.ViewHolder LJIIIIZZ(ViewGroup parent, final C2180391AEw manager) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Context context = parent.getContext();
        final DmtStatusView dmtStatusView = new DmtStatusView(context);
        Function2<Context, C2180391AEw<Item, ?, ?>, DmtStatusView.Builder> function2LIZLLL = LIZLLL();
        Intrinsics.checkNotNull(context);
        dmtStatusView.setBuilder(function2LIZLLL.invoke(context, manager));
        dmtStatusView.setForceDarkTheme(Boolean.valueOf(this.LIZIZ));
        return new RecyclerView.ViewHolder(dmtStatusView, manager) { // from class: X.1AGQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dmtStatusView);
                Intrinsics.checkNotNullParameter(dmtStatusView, "view");
                Intrinsics.checkNotNullParameter(manager, "manager");
            }
        };
    }

    @Override // X.InterfaceC2180211AEe
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public void LIZ(C1AGQ<Item> holder, C1ADX c1adx, C2180391AEw<Item, ?, ?> manager) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(manager, "manager");
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        dmtStatusView.reset();
        if (c1adx instanceof C1ADG) {
            dmtStatusView.showEmpty();
            return;
        }
        if (c1adx instanceof C1ADJ) {
            dmtStatusView.showError();
            return;
        }
        if (c1adx instanceof C1ADF) {
            dmtStatusView.showLoading();
        } else {
            if (c1adx instanceof C1ADH) {
                return;
            }
            if (c1adx == null) {
                dmtStatusView.showLoading();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
