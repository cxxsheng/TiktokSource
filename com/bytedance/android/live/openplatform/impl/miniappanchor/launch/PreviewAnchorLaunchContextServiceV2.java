package com.bytedance.android.live.openplatform.impl.miniappanchor.launch;

import X.C12M5;
import X.C1412410mkW;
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
import com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS97S1300000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewAnchorLaunchContextServiceV2 extends CommonLaunchContextService {
    public final Map<String, Boolean> requestMicroAppOpenInfoMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAnchorLaunchContextServiceV2(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.requestMicroAppOpenInfoMap = new LinkedHashMap();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService
    public void openMicroApp(String schema, C1412410mkW c1412410mkW, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        getMicroAppOpenInfo(schema, c1412410mkW, new ALambdaS861S0100000_30(this, 597), new ALambdaS97S1300000_30(this, (PreviewAnchorLaunchContextServiceV2) schema, (String) c1412410mkW, (C1412410mkW) function0, (Function0<Unit>) 4));
    }

    private final void getMicroAppOpenInfo(String str, C1412410mkW c1412410mkW, Function0<Unit> function0, Function0<Unit> function02) {
        List<String> listLIZ;
        if (c1412410mkW != null && (listLIZ = c1412410mkW.LIZ()) != null && !listLIZ.isEmpty()) {
            String strLIZ = C1469650oEq.LIZ(str);
            if (Intrinsics.areEqual(this.requestMicroAppOpenInfoMap.get(strLIZ), Boolean.TRUE)) {
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            }
            Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
            OpenInfoApi openInfoApi = (OpenInfoApi) C1474120oM3.LIZ().LIZ(OpenInfoApi.class);
            Intrinsics.checkNotNull(c1412410mkW);
            Observable<C12M5<GetMicroAppOpenInfoResponse>> microAppOpenInfo = openInfoApi.getMicroAppOpenInfo(new C2494409jH(strLIZ, c1412410mkW.LIZ()));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = microAppOpenInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, (PreviewAnchorLaunchContextServiceV2) strLIZ, (String) function0, (Function0<Unit>) 10), 394), new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(function02, (Function0<Unit>) 33), 394));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        if (function02 != null) {
            function02.invoke();
        }
    }
}
