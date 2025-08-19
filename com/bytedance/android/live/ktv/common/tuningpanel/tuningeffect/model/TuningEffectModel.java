package com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.model;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.api.KtvCommonApi;
import com.bytedance.android.live.ktv.common.model.bean.GetTuningInfoResponse;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TuningEffectModel {
    public static final /* synthetic */ int LIZ = 0;

    public final Disposable LIZ(long j, Function1<? super C12M5<GetTuningInfoResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<GetTuningInfoResponse>> tuningInfoList = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).getTuningInfoList();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return tuningInfoList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 22), 6), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 23), 6));
    }
}
