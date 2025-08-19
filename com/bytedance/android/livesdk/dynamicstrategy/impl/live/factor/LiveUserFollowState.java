package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveUserFollowState extends AbstractC1620380s9x<Integer> {
    public final DataCenter b;
    public Disposable c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_user_has_followed";
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // X.AbstractC1620380s9x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LIZ() {
        /*
            r2 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r2.b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.middlewareRoom(r0)
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L18
            boolean r1 = r0.isFollowing()
            r0 = 1
            if (r1 != r0) goto L18
        L13:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L18:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveUserFollowState.LIZ():java.lang.Object");
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        this.c = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().followStateChanged(DataCenterMiddlewareExKt.middlewareRoom(this.b).getOwnerUserIdString()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 267), 172));
    }

    public LiveUserFollowState(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }
}
