package X;

import com.bytedance.sdk.bridge.model.BridgeMonitorInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0pUE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517630pUE {
    public static Map<String, Object> LIZ(BridgeMonitorInfo bridgeMonitorInfo, String str) {
        HashMap map = new HashMap();
        map.put("bridge_name", bridgeMonitorInfo.bridgeName);
        map.put("error_code", Integer.valueOf(bridgeMonitorInfo.errorCode));
        map.put(PushMessageHelper.ERROR_MESSAGE, Integer.valueOf(bridgeMonitorInfo.errorCode));
        map.put("error_activity", bridgeMonitorInfo.errorActivity);
        map.put("error_url", bridgeMonitorInfo.errorUrl);
        map.put("event_type", bridgeMonitorInfo.eventType);
        map.put("is_sync", Integer.valueOf(bridgeMonitorInfo.isSync));
        map.put("container", str);
        return map;
    }
}
