package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.mannor.api.mob.MannorComponentLoadLifecycle;
import com.ss.android.mannor.method.UrlModel;
import com.ss.android.mannor_data.model.AdData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21503218yp {
    public static void LIZ(C21505818zF c21505818zF, InterfaceC21506818zP currentComponent, MannorComponentLoadLifecycle currentLifecycle) throws JSONException {
        C21503318yq c21503318yq;
        String trackUrlList;
        UrlModel urlModel;
        List<String> urlList;
        InterfaceC21502718yk interfaceC21502718yk;
        Long creativeId;
        InterfaceC21502718yk interfaceC21502718yk2;
        String string;
        String string2;
        Long groupId;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(currentComponent, "currentComponent");
        Intrinsics.checkNotNullParameter(currentLifecycle, "currentLifecycle");
        String trackUrlList2 = null;
        if (c21505818zF != null && (c21503318yq = c21505818zF.LJJI) != null && !Intrinsics.areEqual(c21503318yq, C21503318yq.LJI) && c21503318yq.LIZ.length() != 0 && c21503318yq.LIZIZ != MannorComponentLoadLifecycle.NotAvailable && Intrinsics.areEqual(c21503318yq.LIZ, currentComponent.getType()) && c21503318yq.LIZIZ == currentLifecycle) {
            JSONObject jSONObject = new JSONObject();
            Map<String, Object> map = c21503318yq.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!TypeIntrinsics.isFunctionOfArity(entry.getValue(), 0)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                jSONObject.put((String) entry2.getKey(), entry2.getValue());
            }
            Map<String, Object> map2 = c21503318yq.LJ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry3 : map2.entrySet()) {
                if (TypeIntrinsics.isFunctionOfArity(entry3.getValue(), 0)) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                String str = (String) entry4.getKey();
                Object value = entry4.getValue();
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(value, 0);
                jSONObject.put(str, ((Function0) value).invoke());
            }
            JSONObject jSONObject2 = new JSONObject();
            Map<String, Object> map3 = c21503318yq.LJFF;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry5 : map3.entrySet()) {
                if (!TypeIntrinsics.isFunctionOfArity(entry5.getValue(), 0)) {
                    linkedHashMap3.put(entry5.getKey(), entry5.getValue());
                }
            }
            for (Map.Entry entry6 : linkedHashMap3.entrySet()) {
                jSONObject2.put((String) entry6.getKey(), entry6.getValue());
            }
            Map<String, Object> map4 = c21503318yq.LJFF;
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry7 : map4.entrySet()) {
                if (TypeIntrinsics.isFunctionOfArity(entry7.getValue(), 0)) {
                    linkedHashMap4.put(entry7.getKey(), entry7.getValue());
                }
            }
            for (Map.Entry entry8 : linkedHashMap4.entrySet()) {
                String str2 = (String) entry8.getKey();
                Object value2 = entry8.getValue();
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(value2, 0);
                jSONObject2.put(str2, ((Function0) value2).invoke());
            }
            C190B c190bLIZ = C21505118z8.LIZ.LIZ();
            if (c190bLIZ != null && (interfaceC21502718yk2 = c190bLIZ.LIZIZ) != null) {
                String str3 = c21503318yq.LIZJ;
                String str4 = c21503318yq.LIZLLL;
                AdData adData = c21505818zF.LIZIZ;
                if (adData != null && (creativeId2 = adData.getCreativeId()) != null) {
                    string = creativeId2.toString();
                } else {
                    string = null;
                }
                String str5 = c21505818zF.LJ;
                AdData adData2 = c21505818zF.LIZIZ;
                if (adData2 != null && (groupId = adData2.getGroupId()) != null) {
                    string2 = groupId.toString();
                } else {
                    string2 = null;
                }
                interfaceC21502718yk2.LIZ("show", str3, "umeng", str4, string, str5, string2, jSONObject2, jSONObject);
            }
            C557801zh.LIZ("自动发送show埋点: " + c21503318yq.LIZJ + ", refer: " + c21503318yq.LIZLLL + ", extra: " + jSONObject + ", adExtra: " + jSONObject2);
            AdData adData3 = c21505818zF.LIZIZ;
            if (adData3 != null && (trackUrlList = adData3.getTrackUrlList()) != null && trackUrlList.length() > 0 && (urlModel = (UrlModel) GsonProtectorUtils.fromJson(new Gson(), trackUrlList, UrlModel.class)) != null && (urlList = urlModel.getUrlList()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : urlList) {
                    String str6 = (String) obj;
                    if (str6 != null && str6.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                C190B c190bLIZ2 = C21505118z8.LIZ.LIZ();
                if (c190bLIZ2 != null && (interfaceC21502718yk = c190bLIZ2.LIZIZ) != null) {
                    AdData adData4 = c21505818zF.LIZIZ;
                    if (adData4 == null) {
                        creativeId = null;
                    } else {
                        creativeId = adData4.getCreativeId();
                    }
                    String str7 = c21505818zF.LJ;
                    AdData adData5 = c21505818zF.LIZIZ;
                    if (adData5 != null) {
                        adData5.getGroupId();
                    }
                    AdData adData6 = c21505818zF.LIZIZ;
                    if (adData6 != null) {
                        adData6.getAdId();
                    }
                    interfaceC21502718yk.track("show", arrayList, creativeId, str7);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            AdData adData7 = c21505818zF.LIZIZ;
            if (adData7 != null) {
                trackUrlList2 = adData7.getTrackUrlList();
            }
            C557801zh.LIZ(Intrinsics.stringPlus("自动发送show三方监测失败, track url: ", trackUrlList2));
        }
    }
}
