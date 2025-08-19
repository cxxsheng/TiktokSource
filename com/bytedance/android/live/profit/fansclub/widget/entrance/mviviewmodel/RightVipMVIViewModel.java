package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1584160rDX;
import X.C1651970syu;
import X.C17YO;
import X.C17ZA;
import X.C17ZD;
import X.C21068617Qb;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1605870rmY;
import X.InterfaceC21118517ds;
import Y.AConsumerS130S0100000_43;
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
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RightVipMVIViewModel extends AbstractC21113517d4<C17ZD, C17ZA, AbstractC21084817Wh> implements C07VH {
    public final InterfaceC1605870rmY u;
    public final CompositeDisposable v;
    public int w;

    public final int LJJIJL(int i, boolean z, boolean z2) {
        return i != 0 ? i != 1 ? (i == 2 && z2) ? z ? R.drawable.__res_0x7f087244 : R.drawable.__res_0x7f087256 : R.drawable.__res_0x7f08724c : z ? R.drawable.__res_0x7f087243 : R.drawable.__res_0x7f087253 : R.drawable.__res_0x7f08724c;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.v.clear();
    }

    public final boolean LJJIJIL() {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return false;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - entranceDataSourceLIZ.LJIIJ();
        if (1 > jCurrentTimeMillis || jCurrentTimeMillis >= 1209600) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZA();
    }

    public RightVipMVIViewModel(InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.u = inst;
        this.v = new CompositeDisposable();
        this.w = -1;
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZD, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(18);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public final void LJJIJLIJ(C17YO c17yo) {
        RxUtilKt.LIZIZ(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c17yo, 20), 107)), this.v);
    }

    public final void LJJIL(C1651970syu<C17ZA> c1651970syu, C17ZA c17za) {
        int i;
        boolean z;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        int iLJIILIIL = entranceDataSourceLIZ.LJIILIIL();
        this.w = iLJIILIIL;
        C1584160rDX c1584160rDXLJIIJJI = entranceDataSourceLIZ.LJIIJJI();
        if (c1584160rDXLJIIJJI != null) {
            i = c1584160rDXLJIIJJI.LJIIIIZZ;
        } else {
            i = 0;
        }
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJIJ = entranceDataSourceLIZ.LJIJ();
        int i2 = R.drawable.__res_0x7f087255;
        if (!zLJIJ) {
            if (entranceDataSourceLIZ.LJIJI()) {
                InterfaceC21118517ds<C17ZA, Boolean> show = c17za.getShow();
                Boolean bool = Boolean.FALSE;
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, bool);
                return;
            }
            InterfaceC21118517ds<C17ZA, Boolean> show2 = c17za.getShow();
            Boolean bool2 = Boolean.TRUE;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show2, bool2);
            C1651970syu.LJIIIZ(c17za.LIZJ(), Integer.valueOf(LJJIJL(iLJIILIIL, z, LJJIJIL())));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17za.LIZJ.getValue(c17za, C17ZA.LJFF[2]), bool2);
            InterfaceC21118517ds<C17ZA, Integer> interfaceC21118517dsLIZIZ = c17za.LIZIZ();
            boolean zLJJIJIL = LJJIJIL();
            if (iLJIILIIL != 2 || !zLJJIJIL) {
                i2 = R.drawable.__res_0x7f087254;
            }
            C1651970syu.LJIIIZ(interfaceC21118517dsLIZIZ, Integer.valueOf(i2));
            C1651970syu.LJIIIZ(c17za.LIZ(), EntranceAnimState.NONE);
            return;
        }
        C1584160rDX c1584160rDXLJIIJJI2 = entranceDataSourceLIZ.LJIIJJI();
        if (c1584160rDXLJIIJJI2 != null && c1584160rDXLJIIJJI2.LJIIJJI != 0) {
            InterfaceC21118517ds<C17ZA, Integer> interfaceC21118517dsLIZJ = c17za.LIZJ();
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f08724c);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517dsLIZJ, numValueOf);
            C1651970syu.LJIIIZ(c17za.LIZIZ(), Integer.valueOf(R.drawable.__res_0x7f087255));
            return;
        }
        InterfaceC21118517ds<C17ZA, Integer> interfaceC21118517dsLIZJ2 = c17za.LIZJ();
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f087253);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517dsLIZJ2, numValueOf2);
        C1651970syu.LJIIIZ(c17za.LIZIZ(), Integer.valueOf(R.drawable.__res_0x7f087254));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0195  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r22, com.bytedance.android.anya.MVIState r23, X.InterfaceC289520BGh r24) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.RightVipMVIViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }
}
