package com.bytedance.android.live.room.navi.userinfo_p.viewmodel;

import X.C0ZSR;
import X.C1612190rwk;
import X.C1612600rxP;
import X.C1627510sLS;
import X.InterfaceC1612480rxD;
import Y.AActionS592S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class UserInfoVM extends C1627510sLS implements InterfaceC1612480rxD {
    public static final /* synthetic */ int f = 0;
    public final CompositeDisposable b;
    public final C1612600rxP c;
    public final C1612600rxP d;
    public final C1612600rxP e;

    @Override // X.InterfaceC1612480rxD
    public final ElementMiddleVM ng0() {
        return (ElementMiddleVM) this.d.getValue();
    }

    @Override // X.InterfaceC1612480rxD
    public final C0ZSR nh1() {
        return (C0ZSR) this.c.getValue();
    }

    @Override // X.InterfaceC1612480rxD
    public final C1612190rwk zG0() {
        return (C1612190rwk) this.e.getValue();
    }

    public UserInfoVM() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS592S0100000_32(this, 7)), compositeDisposable);
        this.c = new C1612600rxP(this, C0ZSR.class, AFLambdaS320S0000000_22.get$arr$(420));
        this.d = new C1612600rxP(this, ElementMiddleVM.class, AFLambdaS330S0000000_32.get$arr$(48));
        this.e = new C1612600rxP(this, C1612190rwk.class, AFLambdaS330S0000000_32.get$arr$(47));
    }
}
