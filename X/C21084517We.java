package X;

import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.DoubleEntranceMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.FollowMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleEntranceMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.TipMVIViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21084517We extends BaseMVIComposableViewModel<C17ZI, AbstractC21084817Wh> implements C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel, com.bytedance.android.anya.BaseMVIViewModel
    public final boolean LJJIIZ(InterfaceC289520BGh action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return true;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21084517We(FollowMVIViewModel followVM, SingleEntranceMVIViewModel singleEntranceVM, DoubleEntranceMVIViewModel doubleEntranceVM, TipMVIViewModel tipVM) {
        super(CollectionsKt__CollectionsKt.listOf(followVM, singleEntranceVM, doubleEntranceVM, tipVM));
        Intrinsics.checkNotNullParameter(followVM, "followVM");
        Intrinsics.checkNotNullParameter(singleEntranceVM, "singleEntranceVM");
        Intrinsics.checkNotNullParameter(doubleEntranceVM, "doubleEntranceVM");
        Intrinsics.checkNotNullParameter(tipVM, "tipVM");
        LJIJI();
    }
}
