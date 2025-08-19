package X;

import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183510gnK extends C0KD1 implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
        Map map;
        String str;
        long jValueOf;
        int iIntValue;
        int iIntValue2;
        Map map2;
        Object objEmptyMap;
        Integer num;
        String str2;
        Integer intOrNull;
        C0KD4 model = (C0KD4) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object params = model.getParams();
        if ((params instanceof Map) && (map = (Map) params) != null) {
            Object orDefault = map.getOrDefault("doc_id", "");
            if (!(orDefault instanceof String) || (str = (String) orDefault) == null) {
                str = "";
            }
            if (str.length() == 0) {
                jValueOf = 0L;
            } else {
                jValueOf = Long.valueOf(DataTransferHelperKt.LJFF(str));
            }
            Object orDefault2 = map.getOrDefault("index", "");
            if ((orDefault2 instanceof String) && (str2 = (String) orDefault2) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            Object orDefault3 = map.getOrDefault("show_format", "");
            Object orDefault4 = map.getOrDefault("trigger_source", "");
            Object orDefault5 = map.getOrDefault("button_type", "");
            Object orDefault6 = map.getOrDefault("doc_type", "");
            if ((orDefault6 instanceof Integer) && (num = (Integer) orDefault6) != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            Object orDefault7 = map.getOrDefault("product_id", "");
            Object orDefault8 = map.getOrDefault("card_biz_info", MapsKt__MapsKt.emptyMap());
            Object orDefault9 = map.getOrDefault("is_lynx_ad", Boolean.FALSE);
            Object orDefault10 = map.getOrDefault("cover_image_url", "");
            if (orDefault8 instanceof Map) {
                map2 = (Map) orDefault8;
            } else {
                map2 = null;
            }
            if (map2 == null || (objEmptyMap = map2.getOrDefault("client_alg_data", MapsKt__MapsKt.emptyMap())) == null) {
                objEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            String event = model.getEvent();
            if (Intrinsics.areEqual(event, "realtime_push_click")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("doc_id", jValueOf);
                jSONObject.put("index", iIntValue);
                jSONObject.put("show_format", orDefault3);
                jSONObject.put("trigger_source", orDefault4);
                jSONObject.put("button_type", orDefault5);
                jSONObject.put("doc_type", iIntValue2);
                jSONObject.put("product_id", orDefault7);
                jSONObject.put("client_alg_data", objEmptyMap);
                jSONObject.put("cover_image_url", orDefault10);
                InterfaceC1183520gnL interfaceC1183520gnL = C901830ZJi.LIZLLL;
                if (interfaceC1183520gnL != null) {
                    interfaceC1183520gnL.qc(jSONObject);
                }
            } else if (Intrinsics.areEqual(event, "realtime_push_show")) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("doc_id", jValueOf);
                jSONObject2.put("index", iIntValue);
                jSONObject2.put("product_id", orDefault7);
                jSONObject2.put("client_alg_data", objEmptyMap);
                jSONObject2.put("is_lynx_ad", orDefault9);
                InterfaceC1183520gnL interfaceC1183520gnL2 = C901830ZJi.LIZLLL;
                if (interfaceC1183520gnL2 != null) {
                    interfaceC1183520gnL2.Km(jSONObject2);
                }
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KD2.class)), null, 2, null);
        }
    }
}
