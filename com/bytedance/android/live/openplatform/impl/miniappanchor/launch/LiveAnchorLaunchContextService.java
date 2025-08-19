package com.bytedance.android.live.openplatform.impl.miniappanchor.launch;

import X.AbstractC1469590oEk;
import X.C12M5;
import X.C1469600oEl;
import X.C1469630oEo;
import X.C1469650oEq;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C2494409jH;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.constant.OpenPlatformConstants$LaunchSource;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.OpenInfoApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetMicroAppOpenInfoResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS97S1300000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveAnchorLaunchContextService extends AnchorLaunchContextService {
    public static final C1469630oEo Companion = new Object() { // from class: X.0oEo
    };
    public OpenPlatformConstants$LaunchSource launchSource;
    public final Map<String, Boolean> requestMicroAppOpenInfoMap;

    public final OpenPlatformConstants$LaunchSource getLaunchSource() {
        return this.launchSource;
    }

    public final boolean shouldLaunchInHostProcess() {
        if (getOpenPlatformContext().LIZLLL()) {
            return true;
        }
        return false;
    }

    public final void openLiveCastingMiniApp() {
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        String schema;
        ShelfInfo curShelfInfo = ((AnchorShelfContextService) getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).getCurShelfInfo();
        if (curShelfInfo != null && (list = curShelfInfo.b) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (schema = shelfCardInfo.getSchema()) != null) {
            AbstractC1469590oEk.openMiniApp$default(this, schema, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "live", "connection_panel", "solid_entrance", "connection_panel", "connection_panel", null, null, null, false, false, null, 16320), null, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnchorLaunchContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.launchSource = OpenPlatformConstants$LaunchSource.Panel;
        this.requestMicroAppOpenInfoMap = new LinkedHashMap();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.launch.AnchorLaunchContextService, X.AbstractC1469590oEk
    public void openMiniApp(String schema, C1469600oEl launchParams, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        getMicroAppOpenInfo(schema, launchParams, new ALambdaS97S1300000_30(this, (LiveAnchorLaunchContextService) launchParams, (C1469600oEl) schema, (String) function0, (Function0<Unit>) 3));
    }

    private final void getMicroAppOpenInfo(String str, C1469600oEl c1469600oEl, Function0<Unit> function0) {
        if (c1469600oEl.LJIIL.isEmpty()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        String strLIZ = C1469650oEq.LIZ(str);
        if (Intrinsics.areEqual(this.requestMicroAppOpenInfoMap.get(strLIZ), Boolean.TRUE)) {
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
            Observable<C12M5<GetMicroAppOpenInfoResponse>> microAppOpenInfo = ((OpenInfoApi) C1474120oM3.LIZ().LIZ(OpenInfoApi.class)).getMicroAppOpenInfo(new C2494409jH(strLIZ, c1469600oEl.LJIIL));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = microAppOpenInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, (LiveAnchorLaunchContextService) strLIZ, (String) function0, (Function0<Unit>) 8), 392), new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 31), 392));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
    }
}
