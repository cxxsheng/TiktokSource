package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC1652570szs;
import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1651970syu;
import X.C17SV;
import X.C17X1;
import X.C17X5;
import X.C17X9;
import X.C17YI;
import X.C17YP;
import X.C17Z7;
import X.C17ZE;
import X.C21068617Qb;
import X.C21085517Wo;
import X.C21086017Wt;
import X.C21086317Ww;
import X.C21086617Wz;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1605870rmY;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.live.profit.fansclub.GuardStatus;
import com.bytedance.android.live.profit.fansclub.widget.entrance.EntranceUtilsKt;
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
public final class SingleLiveFansClubMVIViewModel extends AbstractC21113517d4<C17ZE, C17Z7, AbstractC21084817Wh> implements C07VH {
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
        return new C17Z7();
    }

    public SingleLiveFansClubMVIViewModel(InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.u = inst;
        this.v = new CompositeDisposable();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZE, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(22);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public final int LJJIJIL(GuardStatus guardStatus) {
        C17X1 c17x1LJFF;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        int i = 0;
        if (entranceDataSourceLIZ != null && (c17x1LJFF = entranceDataSourceLIZ.LJFF()) != null) {
            i = c17x1LJFF.LIZIZ;
        }
        if (C17X5.LIZIZ[guardStatus.ordinal()] == 1) {
            if (i <= C17SV.LIZLLL()) {
                return R.drawable.__res_0x7f086869;
            }
            return R.drawable.__res_0x7f086867;
        }
        if (i <= C17SV.LIZLLL()) {
            return R.drawable.__res_0x7f08686a;
        }
        return R.drawable.__res_0x7f086868;
    }

    public final void LJJIJL(boolean z) {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        if (z || entranceDataSourceLIZ.LIZ()) {
            if (entranceDataSourceLIZ.LJII().LIZ == FansClubUserStatus.Unknown) {
                RxUtilKt.LIZIZ(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 131), 109)), this.v);
            } else {
                if (entranceDataSourceLIZ.LJII().LIZ != FansClubUserStatus.Inactive) {
                    return;
                }
                RxUtilKt.LIZIZ(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 132), 109)), this.v);
            }
        }
    }

    public final void LJJIJLIJ(C1651970syu<C17Z7> c1651970syu, C17Z7 c17z7) {
        boolean z;
        int iLJJIJIL;
        int i;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        C21086617Wz c21086617WzLJII = entranceDataSourceLIZ.LJII();
        entranceDataSourceLIZ.LJJIFFI();
        if (!entranceDataSourceLIZ.LJIJ()) {
            InterfaceC21118517ds<C17Z7, Boolean> show = c17z7.getShow();
            boolean z2 = true;
            int i2 = 0;
            if (!entranceDataSourceLIZ.LJIJJ() && !entranceDataSourceLIZ.LJJI()) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show, boolValueOf);
            ReadOnlyProperty readOnlyProperty = c17z7.LIZIZ;
            KProperty<?>[] kPropertyArr = C17Z7.LJII;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c17z7, kPropertyArr[1]);
            GuardStatus guardStatus = c21086617WzLJII.LIZIZ;
            int i3 = C17X5.LIZ[c21086617WzLJII.LIZ.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (guardStatus == GuardStatus.ActiveGuard) {
                        iLJJIJIL = LJJIJIL(GuardStatus.InactiveGuard);
                    } else {
                        iLJJIJIL = R.drawable.__res_0x7f08724d;
                    }
                } else if (c21086617WzLJII.LIZIZ == GuardStatus.ActiveGuard) {
                    iLJJIJIL = LJJIJIL(GuardStatus.InactiveGuard);
                } else {
                    iLJJIJIL = R.drawable.__res_0x7f08723f;
                }
            } else {
                GuardStatus guardStatus2 = GuardStatus.ActiveGuard;
                if (guardStatus == guardStatus2) {
                    iLJJIJIL = LJJIJIL(guardStatus2);
                } else {
                    iLJJIJIL = R.drawable.__res_0x7f087248;
                }
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds, Integer.valueOf(iLJJIJIL));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z7.LIZJ.getValue(c17z7, kPropertyArr[2]), Boolean.TRUE);
            InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) c17z7.LIZLLL.getValue(c17z7, kPropertyArr[3]);
            FansClubUserStatus fansClubUserStatus = c21086617WzLJII.LIZ;
            if (fansClubUserStatus == FansClubUserStatus.Inactive || (fansClubUserStatus == FansClubUserStatus.Unknown && c21086617WzLJII.LIZIZ == GuardStatus.ActiveGuard)) {
                i = R.drawable.__res_0x7f087245;
            } else {
                i = R.drawable.__res_0x7f087247;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds2, Integer.valueOf(i));
            InterfaceC21118517ds interfaceC21118517ds3 = (InterfaceC21118517ds) c17z7.LJ.getValue(c17z7, kPropertyArr[4]);
            if (c21086617WzLJII.LIZ == FansClubUserStatus.Unknown) {
                z2 = false;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds3, Boolean.valueOf(z2));
            InterfaceC21118517ds interfaceC21118517ds4 = (InterfaceC21118517ds) c17z7.LJFF.getValue(c17z7, kPropertyArr[5]);
            C17X1 c17x1LJFF = entranceDataSourceLIZ.LJFF();
            if (c17x1LJFF != null) {
                i2 = c17x1LJFF.LIZIZ;
            }
            C1651970syu.LJIIIZ(interfaceC21118517ds4, Integer.valueOf(i2));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17z7.LJI.getValue(c17z7, kPropertyArr[6]), EntranceAnimState.NONE);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        EntranceDataSource entranceDataSourceLIZ;
        C17Z7 state = (C17Z7) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if ((action instanceof C21085517Wo) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            if (entranceDataSourceLIZ.LJIJ()) {
                InterfaceC21118517ds<C17Z7, Boolean> show = state.getShow();
                Boolean boolValueOf = Boolean.valueOf(!entranceDataSourceLIZ.LJIJJ());
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, boolValueOf);
                ReadOnlyProperty readOnlyProperty = state.LIZIZ;
                KProperty<?>[] kPropertyArr = C17Z7.LJII;
                C1651970syu.LJIIIZ((InterfaceC21118517ds) readOnlyProperty.getValue(state, kPropertyArr[1]), Integer.valueOf(R.drawable.__res_0x7f08723e));
                C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZLLL.getValue(state, kPropertyArr[3]), Integer.valueOf(R.drawable.__res_0x7f087246));
            } else {
                LJJIJLIJ(c1651970syu, state);
            }
        }
        boolean z = false;
        if (action instanceof C21086017Wt) {
            LJJIJLIJ(c1651970syu, state);
            LJJIJL(false);
        }
        if (action instanceof C17YI) {
            EntranceDataSource entranceDataSourceLIZ2 = C21068617Qb.LIZ();
            if (entranceDataSourceLIZ2 != null) {
                InterfaceC21118517ds<C17Z7, Boolean> show2 = state.getShow();
                if (!entranceDataSourceLIZ2.LJIJJ() && !entranceDataSourceLIZ2.LJJI()) {
                    z = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show2, boolValueOf2);
                ReadOnlyProperty readOnlyProperty2 = state.LIZJ;
                KProperty<?>[] kPropertyArr2 = C17Z7.LJII;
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
            LJJIJLIJ(c1651970syu, state);
            LJJIJL(true);
        }
        if (action instanceof C17X9) {
            EntranceUtilsKt.LIZIZ(this.u);
            C21086317Ww.LJIIIZ();
        }
    }
}
