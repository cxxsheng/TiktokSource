package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.AnchorPrivateMsgApi;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472920oK7 extends AbstractC1465370o7w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1472920oK7(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public static void LJI(C1472920oK7 c1472920oK7, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<C1472910oK6>> privateMsgTab = ((AnchorPrivateMsgApi) C1474120oM3.LIZ().LIZ(AnchorPrivateMsgApi.class)).getPrivateMsgTab(appId, c1472920oK7.getOpenPlatformContext().f);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = privateMsgTab.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30((Function1) null, (Function1<? super C1472910oK6, Unit>) null, (Function0<Unit>) 98), 402), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((Function0) null, (Function0<Unit>) 905), 402));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        c1472920oK7.autoDispose(disposableSubscribe);
    }

    public final void LJII(String appId, Function0 onSuccess, Function0 onFail, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        AnchorPrivateMsgApi anchorPrivateMsgApi = (AnchorPrivateMsgApi) C1474120oM3.LIZ().LIZ(AnchorPrivateMsgApi.class);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        Observable<C12M5<C2489509iU>> observableUpdatePrivateMsgTabStatus = anchorPrivateMsgApi.updatePrivateMsgTabStatus(appId, i, getOpenPlatformContext().f);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableUpdatePrivateMsgTabStatus.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS54S0210000_30(z, (boolean) onSuccess, (Function0<Unit>) onFail, (Function0<Unit>) 8), 402), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(onFail, (Function0<Unit>) 906), 402));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }
}
