package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastBridgeResult;
import com.bytedance.ott.sourceui.api.interfaces.ICastBridgeCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.coremedia.iso.boxes.UserBox;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C509401rt extends AbstractC509101rq implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public static List LIZ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                objOpt = LIZIZ((JSONObject) objOpt);
            }
            if (objOpt instanceof JSONArray) {
                objOpt = LIZ((JSONArray) objOpt);
            }
            arrayList.add(objOpt);
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLIZ = jSONObject.get(next);
            if (objLIZ instanceof JSONObject) {
                objLIZ = LIZIZ((JSONObject) objLIZ);
            }
            if (objLIZ instanceof JSONArray) {
                objLIZ = LIZ((JSONArray) objLIZ);
            }
            map.put(next, objLIZ);
        }
        return map;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) throws JSONException {
        InterfaceC509301rs params = (InterfaceC509301rs) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", params.getAction());
        jSONObject.put(UserBox.TYPE, params.getUuid());
        Map<String, Object> params2 = params.getParams();
        if (params2 == null) {
            params2 = new LinkedHashMap<>();
        }
        try {
            jSONObject.put("params", new JSONObject(params2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.tem21.pro49.web90", "con1tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        castSourceUIManager.sendWebCastEventWithResult(jSONObject, new ICastBridgeCallback() { // from class: X.01rv
            @Override // com.bytedance.ott.sourceui.api.interfaces.ICastBridgeCallback
            public final void onResult(CastBridgeResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getCode() == CastBridgeResult.CODE.SUCCESS.getValue()) {
                    CompletionBlock<InterfaceC509001rp> completionBlock = callback;
                    C509401rt c509401rt = this;
                    c509401rt.getClass();
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, new InterfaceC509001rp(result) { // from class: X.01ru
                        public Map<String, ? extends Object> LIZ;
                        public final /* synthetic */ CastBridgeResult LIZJ;

                        @Override // X.InterfaceC509001rp
                        public final Map<String, Object> getData() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            JSONObject data = this.LIZJ.getData();
                            if (data == null) {
                                return new JSONObject();
                            }
                            return data;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() throws JSONException {
                            C509401rt c509401rt2 = this.LIZIZ;
                            JSONObject data = this.LIZJ.getData();
                            c509401rt2.getClass();
                            Map mapLIZIZ = C509401rt.LIZIZ(data);
                            HashMap map = new HashMap();
                            map.put("data", mapLIZIZ);
                            return map;
                        }

                        @Override // X.InterfaceC509001rp
                        public final void setData(Map<String, ? extends Object> map) {
                            this.LIZ = map;
                        }

                        {
                            this.LIZJ = result;
                            this.LIZ = C509401rt.LIZIZ(result.getData());
                        }
                    }, null, 2, null);
                    return;
                }
                CompletionBlock<InterfaceC509001rp> completionBlock2 = callback;
                int code = result.getCode();
                String message = result.getMessage();
                if (message == null) {
                    message = "";
                }
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, code, message, null, 4, null);
            }
        });
    }
}
