package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.0pPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514720pPX extends XCoreBridgeMethod {
    public final String a = "x.share";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        Context contextLIZJ = C1513410pNQ.LIZJ(getContextProviderFactory());
        if (contextLIZJ == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "context is null", null, 8, null);
            return;
        }
        String strOptString = XCollectionsKt.optString(xReadableMap, "url", "");
        try {
            JSONObject jSONObjectLIZ = C20694415rf.LIZ(xReadableMap).LIZ();
            InterfaceC1514710pPW interfaceC1514710pPW = C1256270igg.LIZJ.LIZIZ().LIZJ;
            if (interfaceC1514710pPW != null) {
                interfaceC1514710pPW.LIZIZ(contextLIZJ, new C1514730pPY(strOptString, jSONObjectLIZ));
            }
            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.xsh4", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params parse fail, exception :: ");
            sb.append(e.getMessage());
            XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb), null, 8, null);
        }
    }
}
