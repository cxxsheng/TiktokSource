package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC1652570szs;
import X.AbstractC21084817Wh;
import X.AbstractC21113417d3;
import X.C07VH;
import X.C1651970syu;
import X.C17SV;
import X.C17YI;
import X.C17ZD;
import X.C17ZI;
import X.C21068617Qb;
import X.C21084717Wg;
import X.C21085317Wm;
import X.C21085517Wo;
import X.C21085817Wr;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleEntranceMVIViewModel extends AbstractC21113417d3<C17ZI, C17ZD, AbstractC21084817Wh> implements C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static boolean LJJIL() {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null && entranceDataSourceLIZ.LJIILLIIL() && !entranceDataSourceLIZ.LJJI()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel, com.bytedance.android.anya.BaseMVIViewModel
    public final boolean LJJIIZ(InterfaceC289520BGh action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return true;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZD();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZI, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(13);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleEntranceMVIViewModel(LeftLiveFansClubMVIViewModel leftLiveFansClubVM, LeftEcomFansClubMVIViewModel leftEcomFansClubVM, RightVipMVIViewModel rightVipVM, RightCommonVipViewModel commonRightVipVM) {
        super(CollectionsKt__CollectionsKt.listOf(leftLiveFansClubVM, leftEcomFansClubVM, rightVipVM, commonRightVipVM));
        Intrinsics.checkNotNullParameter(leftLiveFansClubVM, "leftLiveFansClubVM");
        Intrinsics.checkNotNullParameter(leftEcomFansClubVM, "leftEcomFansClubVM");
        Intrinsics.checkNotNullParameter(rightVipVM, "rightVipVM");
        Intrinsics.checkNotNullParameter(commonRightVipVM, "commonRightVipVM");
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJLIJ(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action, Function1 dispatchReduce) {
        EntranceDataSource entranceDataSourceLIZ;
        boolean z;
        C17ZD state = (C17ZD) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchReduce, "dispatchReduce");
        boolean z2 = action instanceof C21085517Wo;
        if ((z2 || (action instanceof C21084717Wg)) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            if (C17SV.LIZIZ()) {
                entranceDataSourceLIZ.LJJ(entranceDataSourceLIZ.getRoom().getOwner(), "DoubleEntranceMVIViewModel", true, new ALambdaS266S0300000_43(state, (C17ZD) c1651970syu, (C1651970syu<C17ZD>) this, (DoubleEntranceMVIViewModel) 6));
            } else {
                InterfaceC21118517ds<C17ZD, Boolean> show = state.getShow();
                if (entranceDataSourceLIZ.LJIL() && LJJIL()) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, boolValueOf);
            }
        }
        if (action instanceof C21085317Wm) {
            InterfaceC21118517ds<C17ZD, Boolean> show2 = state.getShow();
            Boolean bool = Boolean.FALSE;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show2, bool);
        }
        if (action instanceof C17YI) {
            InterfaceC21118517ds<C17ZD, Boolean> show3 = state.getShow();
            Boolean boolValueOf2 = Boolean.valueOf(LJJIL());
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show3, boolValueOf2);
        }
        InterfaceC21118517ds<C17ZD, Boolean> show4 = state.getShow();
        c1651970syu.getClass();
        if (((Boolean) AbstractC1652570szs.LIZIZ(show4)).booleanValue() || z2) {
            dispatchReduce.invoke(action);
        }
        if (action instanceof C21085817Wr) {
            C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZIZ.getValue(state, C17ZD.LJI[1]), AbstractC1652570szs.LIZIZ(state.getShow()));
        }
    }
}
