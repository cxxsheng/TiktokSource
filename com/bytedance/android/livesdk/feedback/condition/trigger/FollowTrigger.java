package com.bytedance.android.livesdk.feedback.condition.trigger;

import X.AbstractC903970ZRo;
import X.C1485210odw;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FollowTrigger extends AbstractC903970ZRo {
    public final String c;
    public final TriggerId d;

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.d;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        super.startObserve();
        Observable<C1485210odw> observableFollowStateChanged = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().followStateChanged(this.c);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFollowStateChanged.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 199), 83));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZIZ(disposableSubscribe);
    }

    public FollowTrigger(String roomOwnerId) {
        Intrinsics.checkNotNullParameter(roomOwnerId, "roomOwnerId");
        this.c = roomOwnerId;
        this.d = TriggerId.FOLLOW;
    }
}
