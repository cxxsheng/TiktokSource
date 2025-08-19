package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC1652570szs;
import X.AbstractC21084817Wh;
import X.AbstractC21113417d3;
import X.C07VH;
import X.C1647210srE;
import X.C1651970syu;
import X.C17PT;
import X.C17SV;
import X.C17YI;
import X.C17YQ;
import X.C17ZE;
import X.C17ZI;
import X.C21068617Qb;
import X.C21084717Wg;
import X.C21085317Wm;
import X.C21085517Wo;
import X.C21085817Wr;
import X.C21108617cH;
import X.C21108717cI;
import X.C658270Pl8;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.commonui.LIVE_FOLLOW_ANCHORSELF_ENABLE;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SingleEntranceMVIViewModel extends AbstractC21113417d3<C17ZI, C17ZE, AbstractC21084817Wh> implements C07VH {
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
        return new C17ZE();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZI, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(21);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleEntranceMVIViewModel(SingleLiveFansClubMVIViewModel liveFansClubVM, SingleEcomFansClubMVIViewModel ecomFansClubVM, SingleVipMVIViewModel vipVM, SingleCommonVipViewModel commonVipVM) {
        super(CollectionsKt__CollectionsKt.listOf(liveFansClubVM, ecomFansClubVM, vipVM, commonVipVM));
        Intrinsics.checkNotNullParameter(liveFansClubVM, "liveFansClubVM");
        Intrinsics.checkNotNullParameter(ecomFansClubVM, "ecomFansClubVM");
        Intrinsics.checkNotNullParameter(vipVM, "vipVM");
        Intrinsics.checkNotNullParameter(commonVipVM, "commonVipVM");
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJLIJ(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action, Function1 dispatchReduce) {
        EntranceDataSource entranceDataSourceLIZ;
        boolean z;
        EntranceDataSource entranceDataSourceLIZ2;
        C17ZE state = (C17ZE) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchReduce, "dispatchReduce");
        boolean z2 = action instanceof C21085517Wo;
        boolean z3 = false;
        if ((z2 || (action instanceof C21084717Wg)) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            if (C17SV.LIZIZ()) {
                entranceDataSourceLIZ.LJJ(entranceDataSourceLIZ.getRoom().getOwner(), "SingleEntranceMVIViewModel", true, new ALambdaS266S0300000_43(entranceDataSourceLIZ, (EntranceDataSource) state, (C17ZE) c1651970syu, (C1651970syu<C17ZE>) 9));
            } else {
                if (entranceDataSourceLIZ.LJIL() && ((!entranceDataSourceLIZ.LJIILLIIL() && C1647210srE.LIZ(entranceDataSourceLIZ.getRoom())) || entranceDataSourceLIZ.LJJI())) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC21118517ds<C17ZE, Boolean> show = state.getShow();
                if (LIVE_FOLLOW_ANCHORSELF_ENABLE.INSTANCE.getValue().booleanValue()) {
                    if (!entranceDataSourceLIZ.LJIJ() && z) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, boolValueOf);
            }
        }
        if (action instanceof C21085317Wm) {
            InterfaceC21118517ds<C17ZE, Boolean> show2 = state.getShow();
            Boolean bool = Boolean.FALSE;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show2, bool);
        }
        if ((action instanceof C17YQ) && (entranceDataSourceLIZ2 = C21068617Qb.LIZ()) != null && !C1647210srE.LIZ(entranceDataSourceLIZ2.getRoom()) && !entranceDataSourceLIZ2.LJIILLIIL()) {
            ((C17PT) C658270Pl8.LIZ(C17PT.class)).V10();
        }
        if (action instanceof C17YI) {
            EntranceDataSource entranceDataSourceLIZ3 = C21068617Qb.LIZ();
            if (entranceDataSourceLIZ3 != null) {
                boolean zLIZ = C1647210srE.LIZ(entranceDataSourceLIZ3.getRoom());
                InterfaceC21118517ds<C17ZE, Boolean> show3 = state.getShow();
                if ((!entranceDataSourceLIZ3.LJIILLIIL() && zLIZ) || entranceDataSourceLIZ3.LJJI()) {
                    z3 = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show3, boolValueOf2);
            } else {
                return;
            }
        }
        InterfaceC21118517ds<C17ZE, Boolean> show4 = state.getShow();
        c1651970syu.getClass();
        if (((Boolean) AbstractC1652570szs.LIZIZ(show4)).booleanValue() || z2) {
            dispatchReduce.invoke(action);
        }
        if (action instanceof C21085817Wr) {
            C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZIZ.getValue(state, C17ZE.LJI[1]), AbstractC1652570szs.LIZIZ(state.getShow()));
        }
    }
}
