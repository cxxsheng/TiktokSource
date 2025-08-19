package com.bytedance.android.live.broadcast.preview.viewmodel;

import X.AbstractC1441160nUt;
import X.C1441170nUu;
import X.C1441220nUz;
import X.C1441270nV4;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1441250nV2;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.model.UserFollowList;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS46S0301000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FollowingRepository extends AbstractC1441160nUt {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingRepository(C1441170nUu monitor) {
        super(monitor);
        Intrinsics.checkNotNullParameter(monitor, "monitor");
    }

    @Override // X.AbstractC1441160nUt
    public final void LIZIZ(int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        C1441270nV4.LIZIZ(i, interfaceC1441250nV2, interfaceC1441250nV22);
        Observable<C941030aUE<UserFollowList>> followList = ((StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class)).getFollowList(this.LIZIZ, 20, 1);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJII.add(followList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS46S0301000_30(this, (FollowingRepository) i, (int) interfaceC1441250nV2, interfaceC1441250nV22, (InterfaceC1441250nV2<C1441220nUz>) 2), 137), new AConsumerS117S0100000_30((Function1) new ALambdaS46S0301000_30(this, (FollowingRepository) i, (int) interfaceC1441250nV2, interfaceC1441250nV22, (InterfaceC1441250nV2<C1441220nUz>) 3), 137)));
    }
}
