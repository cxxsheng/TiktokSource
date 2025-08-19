package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.lynx.bridge.LiveLynxBridgeModule;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.WritableMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516100pRl extends AbstractBridge {
    public LiveLynxBridgeModule LJIILIIL;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return null;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        throw null;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final View getHybridView() {
        Intrinsics.throwUninitializedPropertyAccessException("lynxView");
        return null;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String str) throws JSONException {
        LJIJ(new JSONObject(str));
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJJI(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LJIJ(jsonObject);
    }

    public final void LJIJ(JSONObject jSONObject) throws JSONException {
        Object objRemove;
        Object objRemove2 = jSONObject.remove("__event_id");
        if ((objRemove2 instanceof String) && objRemove2 != null && (objRemove = jSONObject.remove("__params")) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("data", objRemove);
            WritableMap writableMapLIZLLL = C1516590pSY.LIZLLL(jSONObject2);
            if (writableMapLIZLLL != null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                JavaOnlyArray.of(writableMapLIZLLL);
                throw null;
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String data, Js2JavaCall js2JavaCall) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (js2JavaCall == null) {
            return;
        }
        LiveLynxBridgeModule liveLynxBridgeModule = this.LJIILIIL;
        if (liveLynxBridgeModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeModule");
            liveLynxBridgeModule = null;
        }
        liveLynxBridgeModule.invokeCallback$livehybrid_impl_release(new JSONObject(data), js2JavaCall);
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILIIL(JSONObject data, Js2JavaCall js2JavaCall) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (js2JavaCall == null) {
            return;
        }
        LiveLynxBridgeModule liveLynxBridgeModule = this.LJIILIIL;
        if (liveLynxBridgeModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeModule");
            liveLynxBridgeModule = null;
        }
        liveLynxBridgeModule.invokeCallback$livehybrid_impl_release(data, js2JavaCall);
    }
}
