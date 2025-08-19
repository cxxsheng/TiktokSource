package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.sdk.bridge.js.delegate.JsCallHandler;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.xbridge.BridgeScheduleStrategy;
import org.json.JSONObject;

/* renamed from: X.0pKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511890pKy implements JsCallHandler {
    public final String LIZ;
    public final XBridgeMethod LIZIZ;
    public final C1511870pKw LIZJ;

    @Override // com.bytedance.sdk.bridge.js.delegate.JsCallHandler
    public final void onTerminate() {
        this.LIZIZ.release();
    }

    @Override // com.bytedance.sdk.bridge.js.delegate.JsCallHandler
    public final void invoke(JSONObject jSONObject, JsBridgeContext jsBridgeContext) {
        BridgeScheduleStrategy.INSTANCE.schedule(this.LIZ, new RunnableC1511880pKx(this, jSONObject, jsBridgeContext));
    }

    public C1511890pKy(String str, XBridgeMethod xBridgeMethod, C1511870pKw c1511870pKw) {
        this.LIZ = str;
        this.LIZIZ = xBridgeMethod;
        this.LIZJ = c1511870pKw;
    }
}
