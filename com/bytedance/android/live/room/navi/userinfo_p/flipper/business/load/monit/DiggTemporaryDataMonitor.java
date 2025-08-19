package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit;

import X.AbstractC1613000ry3;
import X.C1613010ry4;
import X.C1613180ryL;
import X.C1627510sLS;
import X.InterfaceC1162204Zt;
import X.InterfaceC1612780rxh;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DiggTemporaryDataMonitor extends AbstractC1613000ry3 {
    public Disposable h;
    public final C1613010ry4 i;
    public final Lazy j;
    public final Lazy k;

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void reset() {
        super.reset();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
    }

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void LIZ() {
        InterfaceC1612780rxh diggContext;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZIZ;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (diggContext = iNavigationProxyService.getDiggContext()) != null && (interfaceC1162204ZtLIZIZ = diggContext.LIZIZ(this.a)) != null && (observableOnValueChanged = interfaceC1162204ZtLIZIZ.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 107), 87))) != null) {
            this.e.add(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggTemporaryDataMonitor(int i, int i2, C1627510sLS c1627510sLS, DataCenter dataCenter, IRoom iRoom) {
        super(c1627510sLS, dataCenter, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1613010ry4 c1613010ry4 = new C1613010ry4(new C1613180ryL() { // from class: X.0ryT
        });
        c1613010ry4.LIZIZ = i;
        c1613010ry4.LIZLLL = i2;
        c1613010ry4.LIZJ = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.i = c1613010ry4;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 47));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 48));
    }
}
