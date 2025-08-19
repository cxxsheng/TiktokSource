package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1637570sbg;
import X.C2467609ex;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S0110100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvComponentModel {
    public static final /* synthetic */ int LIZ = 0;

    public final Disposable LIZ(long j, long j2, boolean z, Function1<? super C12M5<UpdateAudienceAddSongSettingResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<UpdateAudienceAddSongSettingResponse>> observableUpdateAudienceSingEnableSetting = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).updateAudienceSingEnableSetting(j2, z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableUpdateAudienceSingEnableSetting.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 81), 39), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 82), 39));
    }

    public final Disposable LIZIZ(long j, long j2, Boolean bool, Function1<? super C12M5<C2467609ex>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<C2467609ex>> observableUpdateKtvComponentSetting = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).updateKtvComponentSetting(j2, bool);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableUpdateKtvComponentSetting.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 83), 39), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 84), 39));
    }

    public final Disposable LIZJ(long j, long j2, boolean z, Function1<? super C12M5<UpdateMultiChorusSettingResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<UpdateMultiChorusSettingResponse>> observableUpdateMultiChorusEnableSetting = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).updateMultiChorusEnableSetting(j2, z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableUpdateMultiChorusEnableSetting.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 85), 39), new AConsumerS93S0100000_5((Function1) new ALambdaS2S0110100_5(j, (long) z, (boolean) failCallback, (Function1<? super Throwable, Unit>) 1), 39));
    }
}
