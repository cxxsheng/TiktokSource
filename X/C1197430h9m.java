package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateApi;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.repo.VideoSearchApi;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197430h9m {
    public final VideoSearchApi LIZ;
    public Call<C1197550h9y> LIZIZ;
    public PhotoEnterModel LIZJ;

    public C1197430h9m() {
        ISearchBusinessService.LIZ.getClass();
        Object objCreate = C877210YMq.LIZ().LJJJ().create(VideoSearchApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (VideoSearchApi) objCreate;
    }

    public final void LIZ(C1197730hAG request, String str, final InterfaceC1198660hBl<C1197550h9y> onRequestListener) {
        String strLIZIZ;
        JSONObject jSONObject;
        String extra;
        String str2;
        String clientExtra;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(onRequestListener, "onRequestListener");
        Call<C1197550h9y> call = this.LIZIZ;
        if (call != null) {
            call.cancel();
        }
        if (SearchBcmChainSettings.LIZ() && request.LJIIJ == 0) {
            strLIZIZ = C1211500hWT.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        String str3 = request.LJIIJJI;
        if (str3 != null) {
            try {
                jSONObject = new JSONObject(str3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.mo.rep3.vid153", "seavi", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            jSONObject2.putOpt("federation_info", jSONObject);
        }
        try {
            PhotoEnterModel photoEnterModel = this.LIZJ;
            if (photoEnterModel != null && (clientExtra = photoEnterModel.getClientExtra()) != null) {
                if (C1198530hBY.LIZ.getOptClientExtraParser() == 1) {
                    JSONObject jSONObject3 = new JSONObject(clientExtra);
                    Iterator<String> itKeys = jSONObject3.keys();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.putOpt(next, jSONObject3.get(next));
                        }
                    }
                } else {
                    JsonObject asJsonObject = new JsonParser().parse(clientExtra).getAsJsonObject();
                    if (asJsonObject != null && (setKeySet = asJsonObject.keySet()) != null) {
                        for (String str4 : setKeySet) {
                            jSONObject2.putOpt(str4, asJsonObject.get(str4));
                        }
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.mo.rep3.vid153", "seavi", "java/lang/Exception", ProfileManager.VERSION);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str5 = request.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("video_id", str5);
        String str6 = request.LIZIZ;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("query_id", str6);
        String str7 = request.LIZJ;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("tos_id", str7);
        String str8 = request.LJ;
        if (str8 == null) {
            str8 = "";
        }
        linkedHashMap.put("detection", str8);
        String str9 = request.LJFF;
        if (str9 == null) {
            str9 = "";
        }
        linkedHashMap.put("strategy", str9);
        String str10 = request.LJIIIIZZ;
        if (str10 == null) {
            str10 = "";
        }
        linkedHashMap.put("search_id", str10);
        String str11 = request.LJI;
        if (str11 == null) {
            str11 = "";
        }
        linkedHashMap.put("enter_from", str11);
        String str12 = request.LJII;
        if (str12 == null) {
            str12 = "";
        }
        linkedHashMap.put("search_source", str12);
        String str13 = request.LJIIIZ;
        if (str13 == null) {
            str13 = "";
        }
        linkedHashMap.put("level", str13);
        linkedHashMap.put("cursor", Integer.valueOf(request.LJIIJ));
        linkedHashMap.put("count", 20);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("sort_params", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (SearchBcmChainSettings.LIZ() && strLIZIZ != null) {
            linkedHashMap.put("bcm_chain", strLIZIZ);
        }
        Integer num = request.LJIILL;
        if (num != null) {
            linkedHashMap.put("detection_index", Integer.valueOf(num.intValue()));
        }
        String str14 = request.LJIIL;
        if (str14 != null) {
            linkedHashMap.put("ecom_search_pass_through", str14);
        }
        String str15 = request.LJIILIIL;
        if (str15 != null) {
            linkedHashMap.put("ecom_search_all_pass_through", str15);
        }
        try {
            String strLIZ = C1172160gV1.LIZ(0, -1, -1, false);
            if (strLIZ.length() > 0) {
                linkedHashMap.put("lynx_ssr_props", strLIZ);
            }
            if (request.LJIIJ != 0 && (str2 = request.LJIILJJIL) != null) {
                linkedHashMap.put("format", str2);
            }
            PhotoEnterModel photoEnterModel2 = this.LIZJ;
            if (photoEnterModel2 != null && (extra = photoEnterModel2.getExtra()) != null) {
                JSONObject jSONObject4 = new JSONObject(extra);
                Iterator<String> itKeys2 = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    Object obj = jSONObject4.get(next2);
                    if (obj instanceof String) {
                        Intrinsics.checkNotNull(next2);
                        linkedHashMap.put(next2, obj);
                    } else {
                        Intrinsics.checkNotNull(next2);
                        String json = GsonUtil.getGson().toJson(obj);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        linkedHashMap.put(next2, json);
                    }
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.vis.mo.rep3.vid153", "seavi", "java/lang/Exception", ProfileManager.VERSION);
        }
        Call<C1197550h9y> callVideoSearchNormal = this.LIZ.videoSearchNormal(linkedHashMap, SearchCommodityAggregateApi.LIZJ);
        this.LIZIZ = callVideoSearchNormal;
        if (callVideoSearchNormal != null) {
            callVideoSearchNormal.enqueue(new Callback<C1197550h9y>() { // from class: X.0hA4
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<C1197550h9y> call2, Throwable th) {
                    if (call2 != null && call2.isCanceled()) {
                        return;
                    }
                    onRequestListener.onException(th);
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<C1197550h9y> call2, SsResponse<C1197550h9y> ssResponse) {
                    C1197550h9y c1197550h9yBody;
                    String statusMsg;
                    Integer statusCode;
                    if (ssResponse != null) {
                        c1197550h9yBody = ssResponse.body();
                    } else {
                        c1197550h9yBody = null;
                    }
                    InterfaceC1198660hBl<C1197550h9y> interfaceC1198660hBl = onRequestListener;
                    if (c1197550h9yBody != null && (statusCode = c1197550h9yBody.getStatusCode()) != null && statusCode.intValue() == 0) {
                        c1197550h9yBody.LJIIL();
                        interfaceC1198660hBl.onSuccess(c1197550h9yBody);
                    } else {
                        if (c1197550h9yBody == null || (statusMsg = c1197550h9yBody.getStatusMsg()) == null) {
                            statusMsg = "";
                        }
                        interfaceC1198660hBl.onException(new RuntimeException(statusMsg));
                    }
                }
            });
        }
    }
}
