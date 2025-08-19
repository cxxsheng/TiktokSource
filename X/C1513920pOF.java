package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashMap;

/* renamed from: X.0pOF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513920pOF extends AbstractC1513890pOC {
    public static final Gson c = new Gson();
    public final String b = "sendAdLog";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00ba: INVOKE 
      (r11 I:com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod)
      (r12 I:com.bytedance.ies.xbridge.XBridgeMethod$Callback)
      (r13 I:int)
      (r14 I:java.lang.String)
      (r15 I:java.util.Map)
      (r16 I:int)
      (r17 I:java.lang.Object)
     STATIC call: com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void A[MD:(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void (m)] (LINE:50725050), block:B:23:0x00b5 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00ba: INVOKE 
      (r11v0 ?? I:com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod)
      (r12 I:com.bytedance.ies.xbridge.XBridgeMethod$Callback)
      (r13 I:int)
      (r14 I:java.lang.String)
      (r15 I:java.util.Map)
      (r16 I:int)
      (r17 I:java.lang.Object)
     STATIC call: com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void A[MD:(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void (m)] (LINE:50725050), block:B:23:0x00b5 */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        XCoreBridgeMethod xCoreBridgeMethodOnFailure$default;
        XBridgeMethod.Callback callbackOnFailure$default;
        try {
            String strOptString = XCollectionsKt.optString(xReadableMap, "tag", "");
            String strOptString2 = XCollectionsKt.optString(xReadableMap, "label", "");
            String strOptString3 = XCollectionsKt.optString(xReadableMap, "refer", "");
            String strOptString4 = XCollectionsKt.optString(xReadableMap, "category", "");
            XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "extParam", null);
            if (XCollectionsKt.optBoolean(xReadableMap, "has_ad_info", false)) {
                String strOptString5 = XCollectionsKt.optString(xReadableMap, "creative_id", "");
                String strOptString6 = XCollectionsKt.optString(xReadableMap, "log_extra", "");
                if (TextUtils.isEmpty(strOptString5)) {
                    XCoreBridgeMethod.onFailure$default(this, callback, -3, "empty creativeId", null, 8, null);
                    return;
                }
                C1513910pOE c1513910pOE = new C1513910pOE();
                c1513910pOE.LIZ = strOptString;
                c1513910pOE.LIZJ = strOptString2;
                c1513910pOE.LIZIZ = strOptString4;
                if (!TextUtils.isEmpty(strOptString3)) {
                    c1513910pOE.LJ.put("refer", strOptString3);
                }
                c1513910pOE.LIZLLL = strOptString5;
                c1513910pOE.LJ.put("log_extra", strOptString6);
                String json = c.toJson(xReadableMapOptMap);
                if (json != null) {
                    c1513910pOE.LJ.put("ad_extra_data", json);
                }
                c1513910pOE.LIZ();
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                return;
            }
            XCoreBridgeMethod.onFailure$default(this, callback, -3, "has no ad info", null, 8, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.rif.br.v1.sen40", "h", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            XCoreBridgeMethod.onFailure$default(xCoreBridgeMethodOnFailure$default, callbackOnFailure$default, -1000, message, null, 8, null);
        }
    }
}
