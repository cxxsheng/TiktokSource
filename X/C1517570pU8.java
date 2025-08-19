package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.jsb2.internal.WorkerBridgeModuleForJsb2Impl;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.vmsdk.worker.JsWorker;
import io.reactivex.subjects.MaybeSubject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pU8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517570pU8 extends AbstractBridge {
    public final Context LJIILIIL;
    public final LatchOptions LJIILJJIL;
    public final String LJIILL;
    public final C1517590pUA LJIILLIIL;
    public final C2145308Lw LJIIZILJ;
    public WorkerBridgeModuleForJsb2Impl LJIJ;
    public JsWorker LJIJI;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        return this.LJIILL;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJJI(JSONObject jSONObject) throws JSONException {
        LJIJ(jSONObject);
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
        this.LJFF = new AbstractC1520060pY9() { // from class: X.0pU9
            @Override // X.AbstractC1520060pY9
            public final View LIZIZ() {
                return this.LIZJ.LJIIZILJ;
            }
        };
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIJ(new JSONObject(params));
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILJJIL(Js2JavaCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.released) {
            return;
        }
        C1517590pUA c1517590pUA = this.LJIILLIIL;
        c1517590pUA.getClass();
        C1537200pzn c1537200pzn = c1517590pUA.LIZ;
        if (c1537200pzn != null) {
            String str = call.callbackId;
            Intrinsics.checkNotNullExpressionValue(str, "js2JavaCall.callbackId");
            String str2 = call.methodName;
            Intrinsics.checkNotNullExpressionValue(str2, "js2JavaCall.methodName");
            c1537200pzn.LJFF(str, str2);
        }
        ConcurrentHashMap<String, MaybeSubject<JSONObject>> concurrentHashMap = c1517590pUA.LIZIZ;
        String str3 = call.callbackId;
        Intrinsics.checkNotNullExpressionValue(str3, "js2JavaCall.callbackId");
        MaybeSubject<JSONObject> maybeSubjectCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeSubjectCreate, "create()");
        concurrentHashMap.put(str3, maybeSubjectCreate);
        if (this.LJIILJJIL.LIZJ.contains(call.methodName)) {
            LJII(call);
        } else {
            super.LJIILJJIL(call);
        }
    }

    public final void LJIJ(JSONObject jSONObject) throws JSONException {
        Object objRemove;
        if (this.LJIJI == null) {
            return;
        }
        Object objRemove2 = jSONObject.remove("__event_id");
        JsWorker jsWorker = null;
        if ((objRemove2 instanceof String) && objRemove2 != null && (objRemove = jSONObject.remove("__params")) != null) {
            JsWorker jsWorker2 = this.LJIJI;
            if (jsWorker2 != null) {
                jsWorker = jsWorker2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("jsWorker");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", objRemove2);
            jSONObject2.put("code", 1);
            jSONObject2.put("data", objRemove);
            jsWorker.postMessage(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String data, Js2JavaCall js2JavaCall) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILIIL(new JSONObject(data), js2JavaCall);
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILIIL(JSONObject data, Js2JavaCall js2JavaCall) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (js2JavaCall == null) {
            return;
        }
        C1517590pUA c1517590pUA = this.LJIILLIIL;
        c1517590pUA.getClass();
        C1537200pzn c1537200pzn = c1517590pUA.LIZ;
        if (c1537200pzn != null) {
            String str = js2JavaCall.callbackId;
            Intrinsics.checkNotNullExpressionValue(str, "js2JavaCall.callbackId");
            String str2 = js2JavaCall.methodName;
            Intrinsics.checkNotNullExpressionValue(str2, "js2JavaCall.methodName");
            c1537200pzn.LJ(str, str2);
        }
        String str3 = js2JavaCall.callbackId;
        Intrinsics.checkNotNullExpressionValue(str3, "js2JavaCall.callbackId");
        MaybeSubject<JSONObject> maybeSubjectLIZ = c1517590pUA.LIZ(str3);
        String str4 = js2JavaCall.callbackId;
        Intrinsics.checkNotNullExpressionValue(str4, "js2JavaCall.callbackId");
        maybeSubjectLIZ.onSuccess(AbstractC1517550pU6.LIZIZ(str4, data));
        WorkerBridgeModuleForJsb2Impl workerBridgeModuleForJsb2Impl = this.LJIJ;
        if (workerBridgeModuleForJsb2Impl != null) {
            workerBridgeModuleForJsb2Impl.invokeCallback$latch_jsb2_release(data, js2JavaCall);
        }
    }

    public C1517570pU8(Context androidContext, LatchOptions options, String url, C1517590pUA methodListenerStore) {
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        this.LJIILIIL = androidContext;
        this.LJIILJJIL = options;
        this.LJIILL = url;
        this.LJIILLIIL = methodListenerStore;
        C2145308Lw c2145308Lw = new C2145308Lw(androidContext);
        c2145308Lw.setUrl(url);
        this.LJIIZILJ = c2145308Lw;
    }
}
