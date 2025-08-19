package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.lynx.open.OpenLynxBridgeModule;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.lynx.jsbridge.JSModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516110pRm extends AbstractBridge {
    public final Context LJIILIIL;
    public final Function0<String> LJIILJJIL;
    public OpenLynxBridgeModule LJIILL;
    public LynxView LJIILLIIL;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        return this.LJIILJJIL.invoke();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final View getHybridView() {
        LynxView lynxView = this.LJIILLIIL;
        if (lynxView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxView");
            return null;
        }
        return lynxView;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return this.LJIILIIL;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String str) throws JSONException {
        String str2;
        Object objRemove;
        JSONObject jSONObject = new JSONObject(str);
        Object objRemove2 = jSONObject.remove("__event_id");
        LynxView lynxView = null;
        if ((objRemove2 instanceof String) && (str2 = (String) objRemove2) != null && (objRemove = jSONObject.remove("__params")) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("data", objRemove);
            WritableMap writableMapLIZLLL = C1516590pSY.LIZLLL(jSONObject2);
            if (writableMapLIZLLL != null) {
                JavaOnlyArray javaOnlyArrayOf = JavaOnlyArray.of(writableMapLIZLLL);
                Intrinsics.checkNotNullExpressionValue(javaOnlyArrayOf, "of(...)");
                LynxView lynxView2 = this.LJIILLIIL;
                if (lynxView2 != null) {
                    lynxView = lynxView2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                }
                JSModule jSModule = lynxView.getJSModule("BDLynxAPIModule");
                if (jSModule != null) {
                    JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                    javaOnlyArray.pushString(str2);
                    javaOnlyArray.pushArray(javaOnlyArrayOf);
                    jSModule.fire("emit", javaOnlyArray);
                }
            }
        }
    }

    public C1516110pRm(Context androidContext, Function0<String> url) {
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJIILIIL = androidContext;
        this.LJIILJJIL = url;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String str, Js2JavaCall js2JavaCall) {
        if (js2JavaCall == null) {
            return;
        }
        OpenLynxBridgeModule openLynxBridgeModule = this.LJIILL;
        if (openLynxBridgeModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeModule");
            openLynxBridgeModule = null;
        }
        openLynxBridgeModule.invokeCallback$livehybrid_impl_release(new JSONObject(str), js2JavaCall);
    }

    public final Js2JavaCall LJIJ(String methodName, String params, String namespace, String callbackId) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Js2JavaCall.Builder builder = Js2JavaCall.builder();
        builder.setMethodName(methodName);
        builder.setParams(params);
        builder.setCallbackId(callbackId);
        builder.setNamespace(namespace);
        Js2JavaCall js2JavaCallBuild = builder.build();
        LJIILJJIL(js2JavaCallBuild);
        return js2JavaCallBuild;
    }
}
