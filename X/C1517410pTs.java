package X;

import O.O;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517410pTs extends C1538060q1B implements InterfaceC1517400pTr {
    public final ConcurrentHashMap<String, InterfaceC1508420pFN<JSONObject>> LIZIZ;
    public JsBridge2 LIZJ;

    public C1517410pTs() {
        super(null);
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    @Override // X.C1538060q1B
    public final void LJIIL(String str) {
        LJJIIJZLJL(str);
    }

    public final void LJJIIJ(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        try {
            objCreateFailure = JSONObjectProtectorUtils.getString(jSONObject, "__callback_id");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.web.jsb2.pia2", "inv1cal1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__params");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("__data")) {
                    jSONObjectOptJSONObject.put("data", jSONObjectOptJSONObject.get("__data"));
                }
            } else {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObjectOptJSONObject.put("code", -4);
                jSONObjectOptJSONObject.put("msg", "[GLUE] invalid result format!");
            }
            InterfaceC1508420pFN<JSONObject> interfaceC1508420pFNRemove = this.LIZIZ.remove(objCreateFailure);
            if (interfaceC1508420pFNRemove != null) {
                interfaceC1508420pFNRemove.accept(jSONObjectOptJSONObject);
            }
        }
    }

    public final void LJJIIJZLJL(String str) {
        Object objCreateFailure;
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "._handleMessageFromToutiao(", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "__pia_jsb2_glue__", false, 2, (Object) null)) {
            return;
        }
        try {
            LJJIIJ(new JSONObject(StringsKt__StringsKt.substringBeforeLast$default(StringsKt__StringsKt.substringAfter$default(str, "._handleMessageFromToutiao(", (String) null, 2, (Object) null), ")", (String) null, 2, (Object) null)));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.web.jsb2.pia2", "trintwor2brcal1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
    }

    @Override // X.C1538060q1B
    public final void LJIIZILJ(WebView webView, String str) {
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "javascript", false, 2, null)) {
            LJJIIJZLJL(str);
        }
    }

    @Override // X.InterfaceC1517400pTr
    public final void LIZJ(String str, JSONObject jSONObject, C1517460pTx c1517460pTx) throws JSONException {
        Object objCreateFailure;
        AbstractBridge abstractBridge;
        Js2JavaCall js2JavaCall = null;
        if (jSONObject != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "func");
                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "params");
                String string3 = JSONObjectProtectorUtils.getString(jSONObject, "JSSDK");
                String string4 = JSONObjectProtectorUtils.getString(jSONObject, "__msg_type");
                String strC = O.C("__pia_jsb2_glue__", jSONObject.optString("__callback_id"));
                String strOptString = jSONObject.optString("namespace");
                Js2JavaCall.Builder builder = Js2JavaCall.builder();
                builder.setMethodName(string);
                builder.setParams(string2);
                builder.setVersion(string3);
                builder.setType(string4);
                builder.setCallbackId(strC);
                builder.setNamespace(strOptString);
                objCreateFailure = builder.build();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.web.jsb2.pia2", "ccal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            js2JavaCall = (Js2JavaCall) objCreateFailure;
        }
        JsBridge2 jsBridge2 = this.LIZJ;
        if (jsBridge2 != null && (abstractBridge = jsBridge2.LIZ) != null && js2JavaCall != null) {
            ConcurrentHashMap<String, InterfaceC1508420pFN<JSONObject>> concurrentHashMap = this.LIZIZ;
            String str2 = js2JavaCall.callbackId;
            Intrinsics.checkNotNullExpressionValue(str2, "call.callbackId");
            concurrentHashMap.put(str2, c1517460pTx);
            abstractBridge.LJIILJJIL(js2JavaCall);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", -2);
        c1517460pTx.accept(jSONObject2);
    }
}
