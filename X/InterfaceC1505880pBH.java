package X;

import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import org.json.JSONObject;

/* renamed from: X.0pBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1505880pBH extends IGenericBridgeMethod.ICallback {
    void onComplete(JSONObject jSONObject);

    void onError(int i, String str);

    void onError(int i, String str, JSONObject jSONObject);
}
