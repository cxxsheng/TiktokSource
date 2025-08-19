package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import java.util.LinkedHashMap;

/* renamed from: X.0qKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550100qKb extends AbstractC539010KyG {
    public final String b = "x.reportADLog";
    public final XBridgeMethod.Access c = XBridgeMethod.Access.PROTECT;

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    public static void LIZIZ(XBridgeMethod.Callback callback, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", 0);
        linkedHashMap.put("msg", str);
        callback.invoke(linkedHashMap);
    }

    public static void LIZJ(C1550100qKb c1550100qKb, XBridgeMethod.Callback callback) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c1550100qKb.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("code", 1);
        linkedHashMap2.put("data", linkedHashMap);
        callback.invoke(linkedHashMap2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e5 A[Catch: Exception -> 0x00eb, TRY_LEAVE, TryCatch #0 {Exception -> 0x00eb, blocks: (B:3:0x0024, B:5:0x003c, B:6:0x0041, B:8:0x004c, B:10:0x005e, B:11:0x0065, B:12:0x0083, B:14:0x008c, B:17:0x0097, B:19:0x00c8, B:21:0x00ce, B:23:0x00d2, B:24:0x00e1, B:25:0x00e5), top: B:30:0x0024 }] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r12, com.bytedance.ies.xbridge.XBridgeMethod.Callback r13, com.bytedance.ies.xbridge.XBridgePlatformType r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1550100qKb.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
