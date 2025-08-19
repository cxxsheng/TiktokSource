package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveUserAge extends AbstractC1620380s9x<Integer> {
    public Disposable b;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_user_age";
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
        int ageRange;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
            ageRange = currentUser.getAgeRange();
        } else {
            ageRange = -1;
        }
        return Integer.valueOf(ageRange);
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        Observable<? extends IBaseUser> observableObserveCurrentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().observeCurrentUser();
        Intrinsics.checkNotNullExpressionValue(observableObserveCurrentUser, "observeCurrentUser(...)");
        this.b = RxUtilKt.LJ(observableObserveCurrentUser).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 266), 171));
    }
}
