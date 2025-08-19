package com.bytedance.android.live.openplatform.impl.miniappanchor.launch;

import X.C12M5;
import X.C1469600oEl;
import X.C1469650oEq;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C2494409jH;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.OpenInfoApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetMicroAppOpenInfoResponse;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS158S1200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewAnchorLaunchContextService extends AnchorLaunchContextService {
    public final Map<String, Boolean> requestMicroAppOpenInfoMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAnchorLaunchContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.requestMicroAppOpenInfoMap = new LinkedHashMap();
    }

    public final void clickMiniApp(String schema, C1469600oEl launchParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        getMicroAppOpenInfo(schema, launchParams, new ALambdaS861S0100000_30(this, 596), new ALambdaS158S1200000_30(this, schema, launchParams, 6));
    }

    private final void getMicroAppOpenInfo(String str, C1469600oEl c1469600oEl, Function0<Unit> function0, Function0<Unit> function02) {
        if (c1469600oEl.LJIIL.isEmpty()) {
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        String strLIZ = C1469650oEq.LIZ(str);
        if (Intrinsics.areEqual(this.requestMicroAppOpenInfoMap.get(strLIZ), Boolean.TRUE)) {
            if (function02 != null) {
                function02.invoke();
            }
        } else {
            Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
            Observable<C12M5<GetMicroAppOpenInfoResponse>> microAppOpenInfo = ((OpenInfoApi) C1474120oM3.LIZ().LIZ(OpenInfoApi.class)).getMicroAppOpenInfo(new C2494409jH(strLIZ, c1469600oEl.LJIIL));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = microAppOpenInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, (PreviewAnchorLaunchContextService) strLIZ, (String) function0, (Function0<Unit>) 9), 393), new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(function02, (Function0<Unit>) 32), 393));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
    }
}
