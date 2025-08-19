package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0pQ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515040pQ3 extends AbstractC1513900pOD {
    public final String b = "adInfo";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.bytedance.ies.xbridge.XBridgeMethod$Callback] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        InterfaceC1515050pQ4 interfaceC1515050pQ4 = (InterfaceC1515050pQ4) provideContext(InterfaceC1515050pQ4.class);
        int i = 0;
        if (interfaceC1515050pQ4 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ?? longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(interfaceC1515050pQ4.getCreativeId());
            if (longOrNull != 0) {
                i = longOrNull;
            }
            linkedHashMap.put("cid", i);
            String logExtra = interfaceC1515050pQ4.getLogExtra();
            if (logExtra != null) {
                linkedHashMap.put("log_extra", logExtra);
            }
            Integer numLIZLLL = interfaceC1515050pQ4.LIZLLL();
            if (numLIZLLL != null) {
                linkedHashMap.put("ad_type", Integer.valueOf(numLIZLLL.intValue()));
            }
            String downloadUrl = interfaceC1515050pQ4.getDownloadUrl();
            if (downloadUrl != null) {
                linkedHashMap.put("download_url", downloadUrl);
            }
            String strLIZJ = interfaceC1515050pQ4.LIZJ();
            if (strLIZJ != null) {
                linkedHashMap.put(Constants.PACKAGE_NAME, strLIZJ);
            }
            String downloadAppName = interfaceC1515050pQ4.getDownloadAppName();
            if (downloadAppName != null) {
                linkedHashMap.put("app_name", downloadAppName);
            }
            String groupId = interfaceC1515050pQ4.getGroupId();
            if (groupId != null) {
                linkedHashMap.put("group_id", groupId);
            }
            String strLIZIZ = interfaceC1515050pQ4.LIZIZ();
            if (strLIZIZ != null) {
                linkedHashMap.put("track_url_list", strLIZIZ);
            }
            interfaceC1515050pQ4.LIZ();
            AbstractC1149410fuK.LIZ(callback, linkedHashMap);
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.putAll(linkedHashMap2);
        linkedHashMap3.put("code", 0);
        linkedHashMap3.put("msg", "ad info provider is missing");
        linkedHashMap3.put("data", linkedHashMap2);
        callback.invoke(linkedHashMap3);
    }
}
