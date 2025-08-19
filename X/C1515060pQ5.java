package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0pQ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515060pQ5 extends AbstractC1513900pOD {
    public final String b = "ad.adInfo";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        InterfaceC1515050pQ4 interfaceC1515050pQ4 = (InterfaceC1515050pQ4) provideContext(InterfaceC1515050pQ4.class);
        if (interfaceC1515050pQ4 == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "ad params is null", null, 8, null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(interfaceC1515050pQ4.getCreativeId());
        if (longOrNull == null) {
            longOrNull = 0;
        }
        linkedHashMap.put("cid", longOrNull);
        interfaceC1515050pQ4.getAdId();
        linkedHashMap.put("adId", 0L);
        int iLIZLLL = interfaceC1515050pQ4.LIZLLL();
        if (iLIZLLL == null) {
            iLIZLLL = 0;
        }
        linkedHashMap.put("adType", iLIZLLL);
        String logExtra = interfaceC1515050pQ4.getLogExtra();
        if (logExtra != null) {
            linkedHashMap.put("logExtra", logExtra);
        }
        String groupId = interfaceC1515050pQ4.getGroupId();
        if (groupId != null) {
            linkedHashMap.put("groupId", groupId);
        }
        onSuccess(callback, linkedHashMap, C1523130pd6.LIZ(1));
    }
}
