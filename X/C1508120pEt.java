package X;

import com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508120pEt extends BaseBridgeHandler<JSONObject, JSONObject> {
    public final WebPlatformDataProcessor LIZIZ = new WebPlatformDataProcessor();

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler
    public final InterfaceC1508160pEx<JSONObject, JSONObject> LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler
    public final JSONObject LIZIZ(int i, String message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("msg", message);
        return jSONObject;
    }
}
