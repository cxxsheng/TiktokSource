package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC1652570szs;
import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635710sYg;
import X.C1651970syu;
import X.C17SV;
import X.C17X3;
import X.C17XG;
import X.C17XJ;
import X.C17YI;
import X.C17YP;
import X.C17Z8;
import X.C17ZD;
import X.C21068617Qb;
import X.C21085517Wo;
import X.C21085717Wq;
import X.C21086317Ww;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1605870rmY;
import X.InterfaceC1614080rzn;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import X.InterfaceC824070WEg;
import X.InterfaceC957220auL;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class LeftEcomFansClubMVIViewModel extends AbstractC21113517d4<C17ZD, C17Z8, AbstractC21084817Wh> implements C07VH {
    public final InterfaceC1605870rmY u;
    public final CompositeDisposable v;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.v.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17Z8();
    }

    public LeftEcomFansClubMVIViewModel(InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.u = inst;
        this.v = new CompositeDisposable();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZD, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(15);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public static void LJJIJIL(C1651970syu c1651970syu, C17Z8 c17z8) {
        int i;
        int i2;
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        C17XJ c17xj;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null && !entranceDataSourceLIZ.LJIJ()) {
            InterfaceC21118517ds<C17Z8, Boolean> show = c17z8.getShow();
            Boolean boolValueOf = Boolean.valueOf(entranceDataSourceLIZ.LJIJJ());
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show, boolValueOf);
            ReadOnlyProperty readOnlyProperty = c17z8.LIZIZ;
            KProperty<?>[] kPropertyArr = C17Z8.LJII;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c17z8, kPropertyArr[1]);
            if (entranceDataSourceLIZ.LJIILJJIL()) {
                i = R.drawable.__res_0x7f087257;
            } else {
                i = R.drawable.__res_0x7f087258;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds, Integer.valueOf(i));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z8.LIZJ.getValue(c17z8, kPropertyArr[2]), Boolean.TRUE);
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z8.LIZLLL.getValue(c17z8, kPropertyArr[3]), Integer.valueOf(R.drawable.__res_0x7f08723c));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z8.LJ.getValue(c17z8, kPropertyArr[4]), Boolean.valueOf(entranceDataSourceLIZ.LJIILJJIL()));
            InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) c17z8.LJFF.getValue(c17z8, kPropertyArr[5]);
            InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(entranceDataSourceLIZ.a).LIZ();
            if (interfaceC1614080rznLIZ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && (c17xj = value.LIZ) != null) {
                i2 = c17xj.LIZ;
            } else {
                i2 = 0;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds2, Integer.valueOf(i2));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z8.LJI.getValue(c17z8, kPropertyArr[6]), EntranceAnimState.NONE);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        InterfaceC957220auL interfaceC957220auLSD;
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        String str;
        EntranceDataSource entranceDataSourceLIZ;
        C17Z8 state = (C17Z8) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if ((action instanceof C21085517Wo) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            if (entranceDataSourceLIZ.LJIJ()) {
                InterfaceC21118517ds<C17Z8, Boolean> show = state.getShow();
                Boolean boolValueOf = Boolean.valueOf(entranceDataSourceLIZ.LJIJJ());
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, boolValueOf);
                ReadOnlyProperty readOnlyProperty = state.LIZIZ;
                KProperty<?>[] kPropertyArr = C17Z8.LJII;
                C1651970syu.LJIIIZ((InterfaceC21118517ds) readOnlyProperty.getValue(state, kPropertyArr[1]), Integer.valueOf(R.drawable.__res_0x7f087257));
                C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZLLL.getValue(state, kPropertyArr[3]), Integer.valueOf(R.drawable.__res_0x7f08724b));
            } else {
                LJJIJIL(c1651970syu, state);
            }
        }
        if (action instanceof C21085717Wq) {
            LJJIJIL(c1651970syu, state);
        }
        if (action instanceof C17YI) {
            EntranceDataSource entranceDataSourceLIZ2 = C21068617Qb.LIZ();
            if (entranceDataSourceLIZ2 != null) {
                InterfaceC21118517ds<C17Z8, Boolean> show2 = state.getShow();
                Boolean boolValueOf2 = Boolean.valueOf(entranceDataSourceLIZ2.LJIJJ());
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show2, boolValueOf2);
                ReadOnlyProperty readOnlyProperty2 = state.LIZJ;
                KProperty<?>[] kPropertyArr2 = C17Z8.LJII;
                InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty2.getValue(state, kPropertyArr2[2]);
                Boolean bool = Boolean.FALSE;
                C1651970syu.LJIIIZ(interfaceC21118517ds, bool);
                C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LJ.getValue(state, kPropertyArr2[4]), bool);
                if (((Boolean) AbstractC1652570szs.LIZIZ(state.getShow())).booleanValue()) {
                    C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LJI.getValue(state, kPropertyArr2[6]), EntranceAnimState.FOLLOWED_SHOWING);
                }
            } else {
                return;
            }
        }
        if (action instanceof C17YP) {
            LJJIJIL(c1651970syu, state);
            EntranceDataSource entranceDataSourceLIZ3 = C21068617Qb.LIZ();
            if (entranceDataSourceLIZ3 != null && !entranceDataSourceLIZ3.LJIILJJIL()) {
                RxUtilKt.LIZIZ(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 128), 105)), this.v);
            }
        }
        if (action instanceof C17X3) {
            if (C17SV.LIZ()) {
                InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.u).LIZ();
                if (interfaceC1614080rznLIZ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && (str = value.LIZIZ) != null && str.length() > 0) {
                    InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                    Context contextLJI = C1621630sBy.LJI();
                    Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                    interfaceC824070WEg.S(contextLJI, str);
                }
            } else {
                EntranceDataSource entranceDataSourceLIZ4 = C21068617Qb.LIZ();
                if (entranceDataSourceLIZ4 == null || !entranceDataSourceLIZ4.LJIJ() || ((Boolean) C17SV.LJFF.getValue(null, C17SV.LIZ[4])).booleanValue()) {
                    FansClubEntranceParams fansClubEntranceParams = new FansClubEntranceParams(FansClubEntranceParams.Page.Default, false, (String) null, (String) null, FansClubEntranceParams.Entrance.UserInfoEcomFansClubWidget, false, (String) null, 158);
                    InterfaceC1614080rzn interfaceC1614080rznLIZ2 = C1635710sYg.LIZ(this.u).LIZ();
                    if (interfaceC1614080rznLIZ2 != null && (interfaceC957220auLSD = interfaceC1614080rznLIZ2.SD(fansClubEntranceParams)) != null) {
                        interfaceC957220auLSD.show();
                    }
                }
            }
            C21086317Ww.LJI();
        }
    }
}
