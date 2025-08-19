package com.bytedance.android.live.revlink.impl.multianchor.connect;

import X.C1486800ogV;
import X.C15979067i;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C20950916rw;
import X.C20954316sU;
import X.C20982716x4;
import X.C21223317um;
import X.C2481609hD;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1641580si9;
import X.InterfaceC20981816wv;
import X.InterfaceC20983616xD;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS2S0200100_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RelinkBackendService extends C1627510sLS {
    public final InterfaceC20983616xD b;
    public final C20950916rw c;
    public final CompositeDisposable d;
    public final InterfaceC1641580si9 e;

    public final void Zk1(C20982716x4 params) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchChannelCancel ");
        sb.append(params);
        C21223317um.LIZLLL("ttlive_anchor_link_relink", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable observableLJIIL = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJIIL(params.LIZLLL, params.LIZIZ, params.LIZ, params.LIZJ, params.LJ);
        if (observableLJIIL != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJIIL.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(params, this, jCurrentTimeMillis, 21), 980), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(params, this, jCurrentTimeMillis, 22), 982))) != null) {
                this.d.add(disposableSubscribe);
            }
        }
    }

    public RelinkBackendService(InterfaceC20983616xD apiListener, C20950916rw dataContext) {
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = apiListener;
        this.c = dataContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.e = interfaceC1641580si9;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Disposable disposableSubscribe = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new RelinkBackendService$1$1(this), 973));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            }
        }
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 59)), compositeDisposable);
    }
}
