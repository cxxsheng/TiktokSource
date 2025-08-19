package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.InterfaceC1584170rDY;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class LiveUserWatchMonth extends AbstractC1620380s9x<Integer> {
    public Disposable b;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_watch_duration_month";
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        String str;
        HashMap<String, String> mapLIZ = InterfaceC1584170rDY.LIZIZ.LIZ();
        if (mapLIZ == null || (str = mapLIZ.get("watch")) == null) {
            return 0;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        Disposable disposableSubscribe;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends IBaseUser> observableObserveCurrentUser;
        Observable observableLJ;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUser = iMiddlewareUserCenterUser.observeCurrentUser()) != null && (observableLJ = RxUtilKt.LJ(observableObserveCurrentUser)) != null) {
            disposableSubscribe = observableLJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 269), 174));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }
}
