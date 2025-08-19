package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.core.vmsdk.module.BaseWorkerBridgeModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.subjects.MaybeSubject;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517530pU4 extends AbstractBridge {
    public final Context LJIILIIL;
    public final C1517540pU5 LJIILJJIL;
    public final CopyOnWriteArrayList<BaseWorkerBridgeModule> LJIILL;
    public final CopyOnWriteArrayList<JsWorkerWrapper> LJIILLIIL;
    public final Set<String> LJIIZILJ;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIIIZZ();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILLIIL() {
        super.LJIILLIIL();
        Iterator<BaseWorkerBridgeModule> it = this.LJIILL.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.LJIILL.clear();
        this.LJIILLIIL.clear();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJJI(JSONObject jSONObject) throws JSONException {
        LJIJ(jSONObject);
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        Context context;
        if (environment == null || (context = environment.getContext()) == null) {
            return this.LJIILIIL;
        }
        return context;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            LJIJ(new JSONObject(params));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.js.wor4", "inv1js", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILJJIL(Js2JavaCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.released) {
            return;
        }
        C1517540pU5 c1517540pU5 = this.LJIILJJIL;
        c1517540pU5.getClass();
        c1517540pU5.LIZ.put(call.callbackId, MaybeSubject.create());
        if (this.LJIIZILJ.contains(call.methodName)) {
            LJII(call);
        } else {
            super.LJIILJJIL(call);
        }
    }

    public final void LJIJ(JSONObject jSONObject) throws JSONException {
        Object objRemove = jSONObject.remove("__event_id");
        if ((objRemove instanceof String) && objRemove != null && jSONObject.remove("__params") != null) {
            Iterator<JsWorkerWrapper> it = this.LJIILLIIL.iterator();
            while (it.hasNext()) {
                JsWorkerWrapper next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", objRemove);
                jSONObject2.put("code", 1);
                jSONObject2.put("data", next);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                next.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String data, Js2JavaCall js2JavaCall) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            jSONObject = new JSONObject(data);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.js.wor4", "inv1jscal1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            jSONObject = null;
        }
        LJIILIIL(jSONObject, js2JavaCall);
    }

    public C1517530pU4(Context androidContext, C1517540pU5 methodListenerStore) {
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        this.LJIILIIL = androidContext;
        this.LJIILJJIL = methodListenerStore;
        this.LJIILL = new CopyOnWriteArrayList<>();
        this.LJIILLIIL = new CopyOnWriteArrayList<>();
        this.LJIIZILJ = new LinkedHashSet();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILIIL(JSONObject jSONObject, Js2JavaCall js2JavaCall) {
        JSONObject jSONObject2;
        if (js2JavaCall == null || jSONObject == null) {
            return;
        }
        C1517540pU5 c1517540pU5 = this.LJIILJJIL;
        c1517540pU5.getClass();
        String callbackId = js2JavaCall.callbackId;
        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
        MaybeSubject<JSONObject> maybeSubject = c1517540pU5.LIZ.get(callbackId);
        if (maybeSubject != null) {
            MaybeSubject<JSONObject> maybeSubject2 = maybeSubject;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__params");
            if (jSONObjectOptJSONObject != null) {
                jSONObject2 = new JSONObject(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", jSONObjectOptJSONObject), TuplesKt.to("__callback_id", js2JavaCall.callbackId), TuplesKt.to("__type", "jsb")));
            } else {
                jSONObject2 = new JSONObject();
            }
            maybeSubject2.onSuccess(jSONObject2);
            Iterator<BaseWorkerBridgeModule> it = this.LJIILL.iterator();
            while (it.hasNext()) {
                it.next().invokeCallback(jSONObject, js2JavaCall);
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to find call with __callback_id: ");
        sb.append(callbackId);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
