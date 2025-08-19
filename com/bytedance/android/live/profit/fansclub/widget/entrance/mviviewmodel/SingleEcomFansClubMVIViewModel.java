package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC1652570szs;
import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635710sYg;
import X.C1651970syu;
import X.C17X3;
import X.C17XG;
import X.C17XJ;
import X.C17YI;
import X.C17YP;
import X.C17Z6;
import X.C17ZE;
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
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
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
public final class SingleEcomFansClubMVIViewModel extends AbstractC21113517d4<C17ZE, C17Z6, AbstractC21084817Wh> implements C07VH {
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
        return new C17Z6();
    }

    public SingleEcomFansClubMVIViewModel(InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.u = inst;
        this.v = new CompositeDisposable();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZE, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(20);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public static void LJJIJIL(C1651970syu c1651970syu, C17Z6 c17z6) {
        boolean z;
        int i;
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        C17XJ c17xj;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        boolean zLJIILJJIL = entranceDataSourceLIZ.LJIILJJIL();
        if (!entranceDataSourceLIZ.LJIJ()) {
            InterfaceC21118517ds<C17Z6, Boolean> show = c17z6.getShow();
            int i2 = 0;
            if (entranceDataSourceLIZ.LJIJJ() && !entranceDataSourceLIZ.LJJI()) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show, boolValueOf);
            ReadOnlyProperty readOnlyProperty = c17z6.LIZIZ;
            KProperty<?>[] kPropertyArr = C17Z6.LJII;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c17z6, kPropertyArr[1]);
            if (zLJIILJJIL) {
                i = R.drawable.__res_0x7f087239;
            } else {
                i = R.drawable.__res_0x7f08723d;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds, Integer.valueOf(i));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z6.LIZJ.getValue(c17z6, kPropertyArr[2]), Boolean.TRUE);
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z6.LIZLLL.getValue(c17z6, kPropertyArr[3]), Integer.valueOf(R.drawable.__res_0x7f08723a));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z6.LJ.getValue(c17z6, kPropertyArr[4]), Boolean.valueOf(zLJIILJJIL));
            InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) c17z6.LJFF.getValue(c17z6, kPropertyArr[5]);
            InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(entranceDataSourceLIZ.a).LIZ();
            if (interfaceC1614080rznLIZ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && (c17xj = value.LIZ) != null) {
                i2 = c17xj.LIZ;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds2, Integer.valueOf(i2));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z6.LJI.getValue(c17z6, kPropertyArr[6]), EntranceAnimState.NONE);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        String str;
        boolean z;
        EntranceDataSource entranceDataSourceLIZ;
        C17Z6 state = (C17Z6) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if ((action instanceof C21085517Wo) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            if (entranceDataSourceLIZ.LJIJ()) {
                InterfaceC21118517ds<C17Z6, Boolean> show = state.getShow();
                Boolean boolValueOf = Boolean.valueOf(entranceDataSourceLIZ.LJIJJ());
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, boolValueOf);
                ReadOnlyProperty readOnlyProperty = state.LIZIZ;
                KProperty<?>[] kPropertyArr = C17Z6.LJII;
                C1651970syu.LJIIIZ((InterfaceC21118517ds) readOnlyProperty.getValue(state, kPropertyArr[1]), Integer.valueOf(R.drawable.__res_0x7f087239));
                C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZLLL.getValue(state, kPropertyArr[3]), Integer.valueOf(R.drawable.__res_0x7f08723b));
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
                InterfaceC21118517ds<C17Z6, Boolean> show2 = state.getShow();
                if (entranceDataSourceLIZ2.LJIJJ() && !entranceDataSourceLIZ2.LJJI()) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show2, boolValueOf2);
                ReadOnlyProperty readOnlyProperty2 = state.LIZJ;
                KProperty<?>[] kPropertyArr2 = C17Z6.LJII;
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
                RxUtilKt.LIZIZ(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 130), 108)), this.v);
            }
        }
        if (action instanceof C17X3) {
            InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.u).LIZ();
            if (interfaceC1614080rznLIZ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && (str = value.LIZIZ) != null && str.length() > 0) {
                InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                interfaceC824070WEg.S(contextLJI, str);
            }
            C21086317Ww.LJI();
        }
    }
}
