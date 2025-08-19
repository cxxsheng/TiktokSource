package X;

import X.C1212920hYl;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchSecondPagePreloadDepend$subscriber$1;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.PreloadPage;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSecondPagePreloadClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSecondPagePreloadModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212920hYl implements InterfaceC1213200hZD {
    public final InterfaceC1212950hYo a;
    public long b;
    public String c;
    public volatile Map<String, Set<JSONObject>> d;
    public volatile Map<String, Map<String, C1212930hYm>> e;
    public final CoroutineScope f;
    public final String g;
    public final SearchSecondPagePreloadDepend$subscriber$1 h;

    @Override // X.InterfaceC1213200hZD
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213020hYv LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1213200hZD
    public final LifecycleOwner getLifeCycleOwner() {
        C0ZHL moduleContext = this.a.getModuleContext();
        if (moduleContext != null) {
            return moduleContext.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1213200hZD
    public final void onSuccess() {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ() && SearchSmartTools.LIZ()) {
            SearchSmartTools.LIZIZ("智能预基础特征算法包执行成功", false, true);
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void LIZ() throws JSONException {
        String strLJIIIIZZ;
        String str;
        String str2;
        C0ZHL moduleContext = this.a.getModuleContext();
        if (moduleContext != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(moduleContext);
        } else {
            strLJIIIIZZ = null;
        }
        this.c = strLJIIIIZZ;
        ArrayList arrayList = new ArrayList();
        List<Object> listLJ = this.a.LJ();
        if (listLJ != null) {
            for (Object obj : listLJ) {
                String str3 = "";
                if (obj instanceof DynamicCardData) {
                    Map<String, String> serverLogData = ((DynamicCardData) obj).getServerLogData();
                    if (serverLogData != null && (str = serverLogData.get("search_result_id")) != null) {
                        str3 = str;
                    }
                    arrayList.add(str3);
                } else if (obj instanceof SearchMixFeed) {
                    Map<String, String> serverLogData2 = ((SearchMixFeed) obj).getServerLogData();
                    if (serverLogData2 != null && (str2 = serverLogData2.get("search_result_id")) != null) {
                        str3 = str2;
                    }
                    arrayList.add(str3);
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", this.c);
        jSONObject.put("doc_id_list", arrayList.toString());
        EventCenter.enqueueEvent(new Event("search_life_pitaya_preload_for_biz", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchSecondPagePreloadDepend$subscriber$1] */
    public C1212920hYl(C1212770hYW originDataCenter) {
        Intrinsics.checkNotNullParameter(originDataCenter, "originDataCenter");
        this.a = originDataCenter;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.g = "poi_search_shelf_preload_galileo";
        this.h = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchSecondPagePreloadDepend$subscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (Intrinsics.areEqual(eventName, "search_life_pitaya_preload")) {
                    Map<String, Object> map = null;
                    if (params != null) {
                        XReadableMap map2 = params.getMap("pitaya_param");
                        if (map2 != null) {
                            map = map2.toMap();
                        } else if (params == null) {
                            return;
                        }
                        XReadableArray array = params.getArray("preload_param");
                        String string = params.getString("search_id");
                        if (string != null && Intrinsics.areEqual(this.a.c, string)) {
                            C1212920hYl c1212920hYl = this.a;
                            BuildersKt__Builders_commonKt.launch$default(c1212920hYl.f, null, null, new SearchSecondPagePreloadDepend$subscriber$1$onReceiveJsEvent$1(c1212920hYl, string, map, array, null), 3, null);
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213000hYt LIZIZ(String triggerSource) {
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        C1212880hYh c1212880hYhLIZJ = this.a.LIZJ();
        String str = c1212880hYhLIZJ.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1213000hYt c1213000hYt = new C1213000hYt(str, triggerSource, jCurrentTimeMillis, c1212880hYhLIZJ, string);
        c1213000hYt.LJI = "general_search";
        c1213000hYt.LJFF = "preload_life_second_page";
        c1213000hYt.LJII = getLifeCycleOwner();
        return c1213000hYt;
    }

    @Override // X.InterfaceC1213200hZD
    public final CheckStatus LJFF(C1213000hYt searchSmartContext) {
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        if (!AccountProxyService.userService().isLogin()) {
            return CheckStatus.FORBIDDEN_BY_NOT_LOGIN;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.b >= ((SearchSecondPagePreloadModel) SearchSecondPagePreloadClientExp.LIZIZ.getValue()).getIntervalDuration()) {
            this.b = jCurrentTimeMillis;
            return CheckStatus.INTERMEDIATE_ALLOW;
        }
        return CheckStatus.FORBIDDEN_BY_INTERVAL;
    }

    public final JSONArray LJII(String str) {
        JSONArray jSONArray = new JSONArray();
        Set set = (Set) ((LinkedHashMap) this.d).get(str);
        if (set != null && set.size() != 0) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            this.d = new LinkedHashMap();
            return jSONArray;
        }
        return null;
    }

    @Override // X.InterfaceC1213200hZD
    public final JSONObject LJI(C1213000hYt searchSmartContext) throws JSONException {
        String strLJIIIIZZ;
        JSONArray jSONArrayLJII;
        String strLJI;
        String strLJ;
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        try {
            C0ZHL moduleContext = this.a.getModuleContext();
            if (moduleContext != null) {
                strLJIIIIZZ = C897930Z4i.LJIIIIZZ(moduleContext);
            } else {
                strLJIIIIZZ = null;
            }
            if (strLJIIIIZZ != null) {
                jSONArrayLJII = LJII(strLJIIIIZZ);
            } else {
                jSONArrayLJII = null;
            }
            if (jSONArrayLJII == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "general_search");
            C0ZHL moduleContext2 = this.a.getModuleContext();
            if (moduleContext2 == null || (strLJI = C897930Z4i.LJI(moduleContext2)) == null) {
                strLJI = "default";
            }
            jSONObject.put("search_enter_from", strLJI);
            C0ZHL moduleContext3 = this.a.getModuleContext();
            if (moduleContext3 == null || (strLJ = C897930Z4i.LJ(moduleContext3)) == null) {
                strLJ = "";
            }
            jSONObject.put("search_keyword", strLJ);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            jSONObject.put("search_id", strLJIIIIZZ);
            jSONObject.put("is_common_type", true);
            jSONObject.put("card_list", jSONArrayLJII);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchSecondPagePreloadDepend", "gald", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void onError(int i, String str) {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("智能预基础特征算法包执行出错：errorCode=");
            sb.append(i);
            sb.append(", errorMsg=");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (SearchSmartTools.LIZ()) {
                SearchSmartTools.LIZIZ(strRelease, false, true);
            }
        }
    }

    public final ArrayList<C1212940hYn> LJIIIIZZ(Map<String, C1212930hYm> map, C1213000hYt c1213000hYt) throws JSONException {
        SearchSmartPitayaTrace searchSmartPitayaTrace = c1213000hYt.LJIIL;
        long j = searchSmartPitayaTrace.LJIILJJIL - searchSmartPitayaTrace.LJIILIIL;
        ArrayList<C1212940hYn> arrayList = new ArrayList<>();
        Collection<C1212930hYm> collectionValues = ((LinkedHashMap) map).values();
        if (collectionValues != null) {
            for (C1212930hYm c1212930hYm : collectionValues) {
                if (StringExtKt.isNotNullOrEmpty(c1212930hYm.LJI()) && c1212930hYm.LJIIIZ) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("poi_id", c1212930hYm.LJI());
                    jSONObject.put("from_scene", c1212930hYm.LIZLLL());
                    jSONObject.put("from_sub_scene", c1212930hYm.LJ());
                    jSONObject.put("extra_mob_params", c1212930hYm.LIZJ());
                    jSONObject.put("target_schema", c1212930hYm.LJIIIIZZ());
                    jSONObject.put("biz_code", c1212930hYm.LIZ());
                    jSONObject.put("target_page", c1212930hYm.LJII());
                    jSONObject.put("btm_standard_data", c1212930hYm.LIZIZ());
                    jSONObject.put("pitaya_business_name", this.g);
                    jSONObject.put("parse_param_start_time", System.currentTimeMillis());
                    jSONObject.put("pitaya_callback_duration", j);
                    arrayList.add(new C1212940hYn(PreloadPage.POI, jSONObject));
                }
                List<C1213070hZ0> listLJFF = c1212930hYm.LJFF();
                if (listLJFF != null) {
                    for (C1213070hZ0 c1213070hZ0 : listLJFF) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("spu_id", c1213070hZ0.LIZ());
                        jSONObject2.put("from_scene", c1212930hYm.LIZLLL());
                        jSONObject2.put("from_sub_scene", c1212930hYm.LJ());
                        jSONObject2.put("extra_mob_params", c1212930hYm.LIZJ());
                        jSONObject2.put("target_schema", c1213070hZ0.LIZJ());
                        jSONObject2.put("biz_code", c1212930hYm.LIZ());
                        jSONObject2.put("target_page", c1213070hZ0.LIZIZ());
                        jSONObject2.put("pitaya_business_name", this.g);
                        jSONObject2.put("parse_param_start_time", System.currentTimeMillis());
                        jSONObject2.put("pitaya_callback_duration", j);
                        arrayList.add(new C1212940hYn(PreloadPage.GOODS_DETAIL, jSONObject2));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1213200hZD
    public final void LJ(JSONObject result, C1213000hYt searchSmartContext, C1213180hZB callback) {
        String strLJIIIIZZ;
        String str;
        FragmentActivity fragmentActivity;
        C1212930hYm c1212930hYm;
        String strLIZ;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0ZHL moduleContext = this.a.getModuleContext();
        if (moduleContext != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(moduleContext);
        } else {
            strLJIIIIZZ = null;
        }
        C1212880hYh c1212880hYh = searchSmartContext.LIZLLL;
        if (c1212880hYh != null) {
            str = c1212880hYh.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, str) && str != null) {
            try {
                Map map = (Map) ((LinkedHashMap) this.e).get(str);
                this.e = new LinkedHashMap();
                Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result), new TypeToken<Map<String, ? extends C968780bCz>>() { // from class: X.088J
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set<Map.Entry> setEntrySet = ((Map) objFromJson).entrySet();
                if (setEntrySet != null) {
                    for (Map.Entry entry : setEntrySet) {
                        String str2 = (String) entry.getKey();
                        C968780bCz c968780bCz = (C968780bCz) entry.getValue();
                        if (map != null) {
                            c1212930hYm = (C1212930hYm) map.get(str2);
                            if (c1212930hYm != null) {
                                linkedHashMap.put(str2, c1212930hYm);
                            }
                        } else {
                            c1212930hYm = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        List<C1213090hZ2> listLIZIZ = c968780bCz.LIZIZ();
                        if (listLIZIZ != null) {
                            for (C1213090hZ2 c1213090hZ2 : listLIZIZ) {
                                if (c1213090hZ2.LIZIZ() && (strLIZ = c1213090hZ2.LIZ()) != null) {
                                    arrayList2.add(strLIZ);
                                }
                            }
                        }
                        if (c1212930hYm != null) {
                            List<C1213070hZ0> listLJFF = c1212930hYm.LJFF();
                            if (listLJFF != null) {
                                for (C1213070hZ0 c1213070hZ0 : listLJFF) {
                                    if (CollectionsKt___CollectionsKt.contains(arrayList2, c1213070hZ0.LIZ())) {
                                        arrayList.add(c1213070hZ0);
                                    }
                                }
                            }
                            c1212930hYm.LJIIIZ(arrayList);
                        }
                        if (c968780bCz.LIZ() && c1212930hYm != null) {
                            c1212930hYm.LJIIIZ = true;
                        }
                    }
                }
                ArrayList<C1212940hYn> arrayListLJIIIIZZ = LJIIIIZZ(linkedHashMap, searchSmartContext);
                C0ZHL moduleContext2 = this.a.getModuleContext();
                if (moduleContext2 != null && (fragmentActivity = moduleContext2.LIZJ) != null) {
                    SearchLifeService.LJIIJ().LJI().LIZ(fragmentActivity, arrayListLJIIIIZZ);
                }
                Lazy lazy = SearchSmartTools.LIZ;
                if (SearchSmartTools.LIZ()) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<C1212940hYn> it = arrayListLJIIIIZZ.iterator();
                    while (it.hasNext()) {
                        C1212940hYn next = it.next();
                        if (next.LIZ == PreloadPage.GOODS_DETAIL) {
                            String strOptString = next.LIZIZ.optString("spu_id", "null");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            arrayList3.add(strOptString);
                        }
                        if (next.LIZ == PreloadPage.POI) {
                            String strOptString2 = next.LIZIZ.optString("poi_id", "null");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            arrayList4.add(strOptString2);
                        }
                    }
                    String str3 = "预加载poi：" + arrayList4 + "，预加载商品：" + arrayList3;
                    if (SearchSmartTools.LIZ()) {
                        SearchSmartTools.LIZIZ(str3, false, true);
                    }
                }
                callback.onSuccess();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchSecondPagePreloadDepend", "ores", "java/lang/Exception", ProfileManager.VERSION);
                callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_FAILED.getErrorId(), "result parse failed");
                return;
            }
        }
        callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_FAILED.getErrorId(), "search_id not match");
    }
}
