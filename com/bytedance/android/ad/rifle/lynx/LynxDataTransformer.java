package com.bytedance.android.ad.rifle.lynx;

import X.InterfaceC1515270pQQ;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxDataTransformer implements InterfaceC1515270pQQ {
    public final LynxPlatformDataProcessor processor = new LynxPlatformDataProcessor();

    public XReadableMap json2ReadableMap(JSONObject jSONObject) {
        LynxPlatformDataProcessor lynxPlatformDataProcessor = this.processor;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return lynxPlatformDataProcessor.transformJSONObjectToXReadableMap(jSONObject);
    }

    @Override // X.InterfaceC1515270pQQ
    public JSONObject readableMap2Json(XReadableMap xReadableMap) {
        Map<String, Object> mapEmptyMap;
        if (xReadableMap == null || (mapEmptyMap = xReadableMap.toMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return new JSONObject(mapEmptyMap);
    }
}
