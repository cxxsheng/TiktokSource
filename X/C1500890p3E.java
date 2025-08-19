package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500890p3E extends XCoreBridgeMethod {
    public final String a = "x.share";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        InterfaceC1500900p3F interfaceC1500900p3F;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) C1513110pMw.LIZIZ(getContextProviderFactory(), Context.class);
        if (context == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "context is null", null, 8, null);
            return;
        }
        String strOptString = XCollectionsKt.optString(params, "url", "");
        try {
            JSONObject jSONObjectLIZ = C20694515rg.LIZ(params).LIZ();
            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
            if (contextProviderFactory != null && (interfaceC1500900p3F = (InterfaceC1500900p3F) contextProviderFactory.provideInstance(InterfaceC1500900p3F.class)) != null) {
                interfaceC1500900p3F.LIZIZ(context, new C1500910p3G(strOptString, jSONObjectLIZ));
            }
            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.xb.xsh4", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params parse fail, exception :: ");
            sb.append(e.getMessage());
            XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb), null, 8, null);
        }
    }
}
