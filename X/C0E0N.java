package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.list.yata.ability.OrderListYataApiProtocol;
import com.bytedance.android.shopping.orderlist.list.yata.ability.OrderListYataTrackerAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0N, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E0N extends AbstractC352270Dkk {
    public final Activity LIZ;
    public final OrderListFragment LIZIZ;
    public final OrderListViewModel LIZJ;
    public final OrderListYataTrackerAbility LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (OrderCommonYataPageCallbackImpl) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (OrderListYataApiProtocol) this.LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (AnonymousClass0563) ((C358130DuC) this.LJ.getValue()).LIZLLL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (InterfaceC363160E5n) ((C358130DuC) this.LJ.getValue()).LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return (InterfaceC363180E5p) ((C358130DuC) this.LJ.getValue()).LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (InterfaceC363440E6p) ((C358130DuC) this.LJ.getValue()).LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C0E61) ((C358130DuC) this.LJ.getValue()).LJ.getValue();
    }

    public C0E0N(FragmentActivity activity, OrderListFragment fragment, OrderListViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = viewModel;
        this.LIZLLL = new OrderListYataTrackerAbility(viewModel);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 889));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 891));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 890));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 887));
    }
}
