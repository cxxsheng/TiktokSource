package com.bytedance.android.live.room.navi.userinfo.viewmodel;

import X.C06OZ;
import X.C06Y1;
import X.C06Y2;
import X.C0ZSP;
import X.C1612200rwl;
import X.C1612610rxQ;
import X.C1613500ryr;
import X.C1613510rys;
import X.C1613520ryt;
import X.C1613530ryu;
import X.C1613540ryv;
import X.C1613550ryw;
import X.C1613560ryx;
import X.C1613570ryy;
import X.C1627510sLS;
import X.InterfaceC1612580rxN;
import Y.AActionS592S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class UserInfoVM extends C1627510sLS implements InterfaceC1612580rxN {
    public static final /* synthetic */ int d = 0;
    public final CompositeDisposable b;
    public final C1612610rxQ c;

    @Override // X.InterfaceC1612580rxN
    public final C1612200rwl pZ() {
        return (C1612200rwl) this.c.getValue();
    }

    public UserInfoVM() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS592S0100000_32(this, 4)), compositeDisposable);
        this.c = new C1612610rxQ(this, C1612200rwl.class, AFLambdaS330S0000000_32.get$arr$(36));
        new C1612610rxQ(this, C1613500ryr.class, AFLambdaS330S0000000_32.get$arr$(35));
        new C1612610rxQ(this, C0ZSP.class, AFLambdaS320S0000000_22.get$arr$(419));
        new C1612610rxQ(this, C1613530ryu.class, AFLambdaS330S0000000_32.get$arr$(39));
        new C1612610rxQ(this, C1613520ryt.class, AFLambdaS330S0000000_32.get$arr$(38));
        new C1612610rxQ(this, C1613510rys.class, AFLambdaS330S0000000_32.get$arr$(37));
        new C1612610rxQ(this, C1613550ryw.class, AFLambdaS330S0000000_32.get$arr$(41));
        new C1612610rxQ(this, C1613570ryy.class, AFLambdaS330S0000000_32.get$arr$(43));
        new C1612610rxQ(this, C1613560ryx.class, AFLambdaS330S0000000_32.get$arr$(42));
        new C1612610rxQ(this, C1613540ryv.class, AFLambdaS330S0000000_32.get$arr$(40));
        new C1612610rxQ(this, C06OZ.class, AFLambdaS299S0000000_3.get$arr$(41));
        new C1612610rxQ(this, C06Y1.class, AFLambdaS299S0000000_3.get$arr$(42));
        new C1612610rxQ(this, C06Y2.class, AFLambdaS299S0000000_3.get$arr$(43));
    }
}
