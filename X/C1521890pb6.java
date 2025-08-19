package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDependV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521890pb6 extends C1550090qKa implements IHostLogDependV2 {
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDependV2
    public final void onEventV3Map(String eventName, Map<String, String> map, IBDXBridgeContext bridgeContext) {
        Map<String, String> mapEmptyMap;
        String str;
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = map;
        }
        linkedHashMap.putAll(mapEmptyMap);
        if (map != null) {
            str = map.get("btm");
            str2 = map.get("btm_show_id");
        } else {
            str = null;
            str2 = null;
        }
        if (str != null && str.length() != 0 && (str2 == null || str2.length() == 0)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(bridgeContext.getEngineView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(str, pageFinderVia).entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                linkedHashMap.put(key, string);
            }
        }
        GameCPManager.LIZ.getClass();
        if (GameCPManager.LIZIZ && (Intrinsics.areEqual(eventName, "dygame_module_show") || Intrinsics.areEqual(eventName, "dygame_module_click"))) {
            IGameCPService gameCPService = GameCPManager.getGameCPService();
            if (gameCPService != null) {
                gameCPService.U(UGFileUtilsKt.getContext(), eventName, linkedHashMap);
                return;
            }
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, linkedHashMap, "com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostLogDependV2Impl", "com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostLogDependV2Impl", "onEventV3Map", "(Ljava/lang/String;Ljava/util/Map;Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;)V", "0");
    }
}
