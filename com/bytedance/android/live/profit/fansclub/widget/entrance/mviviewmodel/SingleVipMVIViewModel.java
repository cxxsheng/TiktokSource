package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1584160rDX;
import X.C1651970syu;
import X.C17YO;
import X.C17ZB;
import X.C17ZE;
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
public final class SingleVipMVIViewModel extends AbstractC21113517d4<C17ZE, C17ZB, AbstractC21084817Wh> implements C07VH {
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
        return new C17ZB();
    }

    public SingleVipMVIViewModel(InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.u = inst;
        this.v = new CompositeDisposable();
        this.w = -1;
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZE, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(23);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public final void LJJIJLIJ(C17YO c17yo) {
        RxUtilKt.LIZIZ(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c17yo, 21), 110)), this.v);
    }

    public final void LJJIL(C1651970syu<C17ZB> c1651970syu, C17ZB c17zb) {
        int i;
        boolean z;
        int i2;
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
        if (!entranceDataSourceLIZ.LJIJ()) {
            if (entranceDataSourceLIZ.LJIJI()) {
                InterfaceC21118517ds<C17ZB, Boolean> show = c17zb.getShow();
                Boolean bool = Boolean.FALSE;
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(show, bool);
                return;
            }
            InterfaceC21118517ds<C17ZB, Boolean> show2 = c17zb.getShow();
            Boolean boolValueOf = Boolean.valueOf(entranceDataSourceLIZ.LJJI());
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(show2, boolValueOf);
            C1651970syu.LJIIIZ(c17zb.LIZJ(), Integer.valueOf(LJJIJL(iLJIILIIL, z, LJJIJIL())));
            C1651970syu.LJIIIZ((InterfaceC21118517ds) c17zb.LIZJ.getValue(c17zb, C17ZB.LJFF[2]), Boolean.TRUE);
            InterfaceC21118517ds<C17ZB, Integer> interfaceC21118517dsLIZIZ = c17zb.LIZIZ();
            boolean zLJJIJIL = LJJIJIL();
            if (iLJIILIIL == 2 && zLJJIJIL) {
                i2 = R.drawable.__res_0x7f087250;
            } else {
                i2 = R.drawable.__res_0x7f08724f;
            }
            C1651970syu.LJIIIZ(interfaceC21118517dsLIZIZ, Integer.valueOf(i2));
            C1651970syu.LJIIIZ(c17zb.LIZ(), EntranceAnimState.NONE);
            return;
        }
        C1584160rDX c1584160rDXLJIIJJI2 = entranceDataSourceLIZ.LJIIJJI();
        if (c1584160rDXLJIIJJI2 != null && c1584160rDXLJIIJJI2.LJIIJJI != 0) {
            InterfaceC21118517ds<C17ZB, Integer> interfaceC21118517dsLIZIZ2 = c17zb.LIZIZ();
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f087255);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517dsLIZIZ2, numValueOf);
            C1651970syu.LJIIIZ(c17zb.LIZJ(), Integer.valueOf(R.drawable.__res_0x7f08724c));
            return;
        }
        InterfaceC21118517ds<C17ZB, Integer> interfaceC21118517dsLIZIZ3 = c17zb.LIZIZ();
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f087254);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517dsLIZIZ3, numValueOf2);
        C1651970syu.LJIIIZ(c17zb.LIZJ(), Integer.valueOf(R.drawable.__res_0x7f087253));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0174  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r13, com.bytedance.android.anya.MVIState r14, X.InterfaceC289520BGh r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleVipMVIViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }
}
