package X;

import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.store.common.p005const.LiveStyles;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.preload.data.AIPreloadType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NVT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVT {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }

    public final void LIZIZ(JSONObject jSONObject, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        Object obj5;
        String str2 = "0";
        if (storeTabConfig != null) {
            jSONObject.put("tab_name", storeTabConfig.getTabName());
            jSONObject.put("tab_type", storeTabConfig.getTabType());
            if (!storeTabConfig.getDefaultSelected()) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            jSONObject.put("flag_default_selected", obj5);
        }
        if (eCStoreParam != null) {
            if (!eCStoreParam.isPreview()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("flag_is_preview", obj);
            if (!eCStoreParam.getStoreUIParam().getHasHeaderLive()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            jSONObject.put("flag_has_header_live", obj2);
            if (!eCStoreParam.getStoreUIParam().getHasHeaderVideo()) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            jSONObject.put("flag_has_header_video", obj3);
            Integer liveStyle = eCStoreParam.getStoreUIParam().getLiveStyle();
            int type = LiveStyles.FLOATWINDOW.getType();
            if ((liveStyle != null && liveStyle.intValue() == type) || !eCStoreParam.getStoreUIParam().getHasHeaderLive()) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            jSONObject.put("live_show", obj4);
            if (eCStoreParam.isCroppedStyle()) {
                str = "split";
            } else {
                str = "full";
            }
            jSONObject.put("modal", str);
            jSONObject.put("sec_shop_id", eCStoreParam.getSecShopId());
            jSONObject.put("shop_id", eCStoreParam.getShopId());
            jSONObject.put("entrance_location", eCStoreParam.getEntranceLocation());
            AIPreloadType infoAIPreloadType = eCStoreParam.getInfoAIPreloadType();
            AIPreloadType aIPreloadType = AIPreloadType.AI_PRELOAD_EXPIRED;
            if (infoAIPreloadType == aIPreloadType && eCStoreParam.getTabAIPreloadType() == aIPreloadType) {
                jSONObject.put("ai_preload_cache_invalid", ProfileManager.VERSION);
            }
            AIPreloadType infoAIPreloadType2 = eCStoreParam.getInfoAIPreloadType();
            AIPreloadType aIPreloadType2 = AIPreloadType.AI_PRELOAD_SUCCESS;
            if (infoAIPreloadType2 == aIPreloadType2 && eCStoreParam.getTabAIPreloadType() == aIPreloadType2) {
                jSONObject.put("flag_hit_ai_preload", ProfileManager.VERSION);
            }
            jSONObject.put("flag_api_preload_type", eCStoreParam.getApiPreloadType().getValue());
            if (Intrinsics.areEqual(eCStoreParam.getFlagHasActivityFloat(), Boolean.TRUE)) {
                str2 = ProfileManager.VERSION;
            } else if (!Intrinsics.areEqual(eCStoreParam.getFlagHasActivityFloat(), Boolean.FALSE)) {
                str2 = null;
            }
            jSONObject.put("flag_has_activity_float", str2);
            jSONObject.put("shop_type", eCStoreParam.getShopType());
            Map<String, String> logExtra = eCStoreParam.getLogExtra();
            if (logExtra != null) {
                for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> tabPerfLogExtra = eCStoreParam.getTabPerfLogExtra();
            if (tabPerfLogExtra != null) {
                for (Map.Entry<String, String> entry2 : tabPerfLogExtra.entrySet()) {
                    jSONObject.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        for (Map.Entry<String, String> entry3 : this.LIZ.entrySet()) {
            jSONObject.put(entry3.getKey(), entry3.getValue());
        }
    }

    public static void LIZJ(C0NVT c0nvt, String eventName, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        if ((i & 2) != 0) {
            storeTabConfig = null;
        }
        if ((i & 4) != 0) {
            eCStoreParam = null;
        }
        if ((i & 8) != 0) {
            jSONObject = null;
        }
        if ((i & 16) != 0) {
            jSONObject2 = null;
        }
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        c0nvt.LIZIZ(jSONObject, storeTabConfig, eCStoreParam);
        companion.monitorEvent(eventName, jSONObject, jSONObject2, null);
    }
}
