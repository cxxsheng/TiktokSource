package com.bytedance.android.gamecp.common.track;

import X.C0IQF;
import X.C11UB;
import X.C19605011gL;
import X.C19613311hg;
import X.C19694311uk;
import X.C19695211ut;
import X.C19695411uv;
import X.C19695511uw;
import X.C19695611ux;
import X.C19695711uy;
import X.C19695911v0;
import X.C19696011v1;
import X.C19697011vB;
import X.C19697811vJ;
import X.C19704311wM;
import X.C19712811xj;
import X.C19721311z6;
import X.C19726811zz;
import X.C637502Ty;
import X.C646030PFm;
import X.InterfaceC19696411v5;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.AudienceGamePromoteDialogV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.filter.GPViewFilter;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.track.model.GPTrackDataType;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamecpTracker {
    public static final GamecpTracker LIZ = new GamecpTracker();
    public static final HashMap<String, String> LIZIZ;
    public static final HashMap<GPCommonFilterName, List<String>> LIZJ;
    public static final Map<String, String> LIZLLL;
    public static final C19696011v1 LJ;
    public static final C19695411uv LJFF;
    public static final C19695511uw LJI;
    public static final PageCommonParamManager LJII;
    public static final HashMap<String, String> LJIIIIZZ;

    public static void LIZ() {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            GameCPLogger.LJ("GamecpTracker", "don't run in UI thread");
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        LIZIZ = map;
        HashMap<GPCommonFilterName, List<String>> map2 = new HashMap<>();
        LIZJ = map2;
        LIZLLL = new LinkedHashMap();
        LJ = new C19696011v1();
        LJFF = new C19695411uv();
        C19696011v1 c19696011v1 = LJ;
        LJI = new C19695511uw(c19696011v1);
        LJII = new PageCommonParamManager(c19696011v1);
        LJIIIIZZ = new HashMap<>();
        GPTrackDataType gPTrackDataType = GPTrackDataType.PAGE;
        GPTrackAction gPTrackAction = GPTrackAction.SHOW;
        map.put(LJI(gPTrackDataType, gPTrackAction), "dygame_page_show");
        GPTrackAction gPTrackAction2 = GPTrackAction.CLICK;
        map.put(LJI(gPTrackDataType, gPTrackAction2), "dygame_page_click");
        GPTrackAction gPTrackAction3 = GPTrackAction.DURATION;
        map.put(LJI(gPTrackDataType, gPTrackAction3), "dygame_page_duration");
        GPTrackDataType gPTrackDataType2 = GPTrackDataType.MODULE;
        map.put(LJI(gPTrackDataType2, gPTrackAction), "dygame_module_show");
        map.put(LJI(gPTrackDataType2, gPTrackAction2), "dygame_module_click");
        map.put(LJI(gPTrackDataType2, gPTrackAction3), "dygame_module_duration");
        GPTrackDataType gPTrackDataType3 = GPTrackDataType.Result;
        map.put(LJI(gPTrackDataType3, gPTrackAction2), "dygame_result_show");
        map.put(LJI(gPTrackDataType3, gPTrackAction), "dygame_result_show");
        map2.put(GPCommonFilterName.GAME_INFO, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"game_info", "game_id"}));
        map2.put(GPCommonFilterName.BIZ_INFO, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"biz_type", "biz_id", "biz_mode", "promote_scene", "promote_scene_sub", "ad_params", "promote_instance_id"}));
        map2.put(GPCommonFilterName.CONTENT_INFO, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"content_id", "creator_id", "reserve_id"}));
        map2.put(GPCommonFilterName.TRAFFIC_INFO, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"log_pb", "action_type", "enter_method", "enter_sub_method", "traffic_source", "traffic_extra"}));
        map2.put(GPCommonFilterName.USER_INFO, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"user_type", "user_info"}));
    }

    @Deprecated(message = "")
    public static C0IQF LJIIIIZZ(Class filterClazz) {
        Intrinsics.checkNotNullParameter(filterClazz, "filterClazz");
        return LJII(null, filterClazz);
    }

    public static void LJIILJJIL(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
        LIZ();
        LJ.onPageDestroy(page);
    }

    public static void LJIILL(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
        LIZ();
        LJ.LIZJ(page);
    }

    public static void LIZLLL(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        PageCommonParamManager pageCommonParamManager = LJII;
        TrackViewUtils.LIZ.getClass();
        pageCommonParamManager.LIZLLL(TrackViewUtils.LIZIZ(null), null, map);
    }

    public static GPViewTrackData LJIIJJI(View view) {
        C0IQF c0iqfLJIIIIZZ = LJIIIIZZ(GPViewTrackData.class);
        Intrinsics.checkNotNull(c0iqfLJIIIIZZ, "null cannot be cast to non-null type com.bytedance.android.gamecp.common.track.filter.GPViewFilter");
        c0iqfLJIIIIZZ.getClass();
        return GPViewFilter.LIZLLL(view);
    }

    public static void LJJIJIIJIL(Map temp) {
        Intrinsics.checkNotNullParameter(temp, "temp");
        if (!temp.isEmpty()) {
            Map<String, String> map = LIZLLL;
            ((LinkedHashMap) map).clear();
            map.putAll(temp);
        }
    }

    public static void LIZIZ(View view) {
        View rootView;
        Object tag;
        Set set;
        if (view != null && (rootView = view.getRootView()) != null && (tag = rootView.getTag(R.id.jwm)) != null && TypeIntrinsics.isMutableSet(tag) && (set = (Set) tag) != null) {
            final Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
            set.clear();
            UtilityKotlinExtentionsKt.LJI(0L, false, true, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.common.track.GamecpTracker$executeDelayTask$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Iterator<T> it = mutableSet.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static GPCommonFilterName LJIIIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (GPCommonFilterName gPCommonFilterName : GPCommonFilterName.values()) {
            List<String> list = LIZJ.get(gPCommonFilterName);
            if (list != null && list.contains(key)) {
                return gPCommonFilterName;
            }
        }
        return null;
    }

    public static void LJIILLIIL(AudienceGamePromoteDialogV2 page) {
        WeakReference<View> weakReference;
        WeakReference<View> weakReference2;
        View view;
        Intrinsics.checkNotNullParameter(page, "page");
        C19695411uv c19695411uv = LJFF;
        c19695411uv.getClass();
        Iterator<Map.Entry<String, WeakReference<C19697811vJ>>> it = c19695411uv.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            C19697811vJ c19697811vJ = it.next().getValue().get();
            if (c19697811vJ != null && (weakReference = c19697811vJ.h) != null && weakReference.get() != null && c19697811vJ.k && (weakReference2 = c19697811vJ.h) != null && (view = weakReference2.get()) != null && view.isAttachedToWindow()) {
                c19697811vJ.LJ();
            }
        }
    }

    @Deprecated(message = "")
    public static void LJJII(String eventName, Map extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJJIFFI(null, eventName, extra);
    }

    public static String LJI(GPTrackDataType gPTrackDataType, GPTrackAction gPTrackAction) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(gPTrackDataType.getValue());
        sb.append('_');
        sb.append(gPTrackAction.getValue());
        return StringBuilderCache.release(sb);
    }

    public static Map LJIIJ(View view, String str) {
        HashMap map = new HashMap();
        PageCommonParamManager pageCommonParamManager = LJII;
        TrackViewUtils.LIZ.getClass();
        pageCommonParamManager.LIZLLL(TrackViewUtils.LIZIZ(view), str, map);
        return map;
    }

    public static void LJJIJ(View view, GPViewTrackData gPViewTrackData) {
        C0IQF c0iqfLJIIIIZZ = LJIIIIZZ(GPViewTrackData.class);
        Intrinsics.checkNotNull(c0iqfLJIIIIZZ, "null cannot be cast to non-null type com.bytedance.android.gamecp.common.track.filter.GPViewFilter");
        ((GPViewFilter) c0iqfLJIIIIZZ).LJFF(view, gPViewTrackData);
    }

    public final void LJJIIZ(View view, Map<String, ? extends Object> map) {
        String strLJ = LJ(GPTrackAction.SHOW, LJIIJJI(view), false);
        getClass();
        LJJI(view, strLJ, "", map, false);
    }

    public static void LJJIIZI(View trackView, Map attrs) {
        Intrinsics.checkNotNullParameter(trackView, "trackView");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        GPViewTrackData gPViewTrackDataLJIIJJI = LJIIJJI(trackView);
        if (gPViewTrackDataLJIIJJI != null && (!attrs.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(gPViewTrackDataLJIIJJI.getAttrs());
            linkedHashMap.putAll(attrs);
            gPViewTrackDataLJIIJJI.setAttrs(linkedHashMap);
        }
    }

    public static void LIZJ(JsonObject jsonObject, HashMap map) {
        String string;
        if (!jsonObject.isJsonNull()) {
            for (String str : jsonObject.keySet()) {
                JsonElement jsonElement = jsonObject.get(str);
                if (jsonElement != null) {
                    if (jsonElement.isJsonPrimitive()) {
                        string = jsonElement.getAsString();
                    } else {
                        string = jsonElement.toString();
                    }
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNull(string);
                    GPCommonFilterName gPCommonFilterNameLJIIIZ = LJIIIZ(str);
                    if (gPCommonFilterNameLJIIIZ != null) {
                        HashMap map2 = (HashMap) map.get(gPCommonFilterNameLJIIIZ);
                        if (map2 == null) {
                            map2 = new HashMap();
                            map.put(gPCommonFilterNameLJIIIZ, map2);
                        }
                        map2.put(str, string);
                    }
                }
            }
        }
    }

    public static C0IQF LJII(View view, Class filterClazz) {
        GPCommonFilterName gPCommonFilterName;
        Intrinsics.checkNotNullParameter(filterClazz, "filterClazz");
        PageCommonParamManager pageCommonParamManager = LJII;
        TrackViewUtils.LIZ.getClass();
        View viewLIZIZ = TrackViewUtils.LIZIZ(view);
        pageCommonParamManager.getClass();
        GPCommonFilterName.Companion.getClass();
        if (Intrinsics.areEqual(filterClazz, C11UB.class)) {
            gPCommonFilterName = GPCommonFilterName.GAME_INFO;
        } else if (Intrinsics.areEqual(filterClazz, C19712811xj.class)) {
            gPCommonFilterName = GPCommonFilterName.BIZ_INFO;
        } else if (Intrinsics.areEqual(filterClazz, C19704311wM.class)) {
            gPCommonFilterName = GPCommonFilterName.CONTENT_INFO;
        } else if (Intrinsics.areEqual(filterClazz, C19721311z6.class)) {
            gPCommonFilterName = GPCommonFilterName.TRAFFIC_INFO;
        } else if (Intrinsics.areEqual(filterClazz, C19697011vB.class)) {
            gPCommonFilterName = GPCommonFilterName.USER_INFO;
        } else {
            if (!Intrinsics.areEqual(filterClazz, GPViewTrackData.class)) {
                return null;
            }
            gPCommonFilterName = GPCommonFilterName.VIEW_TRACK_INFO;
        }
        if (gPCommonFilterName == null) {
            return null;
        }
        if (gPCommonFilterName == GPCommonFilterName.VIEW_TRACK_INFO) {
            C0IQF<?> c0iqf = pageCommonParamManager.c.get(gPCommonFilterName);
            if (!(c0iqf instanceof C0IQF)) {
                return null;
            }
            return c0iqf;
        }
        C19605011gL c19605011gLLIZ = C19613311hg.LIZ(gPCommonFilterName, pageCommonParamManager.LJFF(gPCommonFilterName, viewLIZIZ));
        if (!(c19605011gLLIZ instanceof C0IQF)) {
            return null;
        }
        return c19605011gLLIZ;
    }

    public static void LJJIJIL(View pageRootView, Map paramsMap) {
        Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        PageCommonParamManager pageCommonParamManager = LJII;
        GPCommonFilterName.Companion.getClass();
        HashMap paramFiltersMap = C19613311hg.LIZJ(paramsMap);
        pageCommonParamManager.getClass();
        Intrinsics.checkNotNullParameter(paramFiltersMap, "paramFiltersMap");
        TrackViewUtils.LIZ.getClass();
        int iLJ = pageCommonParamManager.LJ(TrackViewUtils.LIZ(pageRootView));
        C19695211ut c19695211ut = (C19695211ut) CollectionsKt___CollectionsKt.getOrNull(pageCommonParamManager.e, iLJ);
        if (c19695211ut != null) {
            C19694311uk c19694311uk = c19695211ut.LIZIZ;
            c19694311uk.LIZ.putAll(paramFiltersMap);
            C19694311uk c19694311uk2 = new C19694311uk(c19694311uk.LIZ, c19694311uk.LIZIZ, c19694311uk.LIZJ);
            C19695211ut c19695211ut2 = new C19695211ut(c19695211ut.LIZ, c19694311uk2, c19695211ut.LIZJ);
            PageCommonParamManager.LJI(c19695211ut.LIZJ.get(), c19694311uk2);
            pageCommonParamManager.e.remove(iLJ);
            pageCommonParamManager.e.add(iLJ, c19695211ut2);
        }
    }

    public static void LJJIJL(View anchorView, Map attrs) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        C0IQF c0iqfLJII = LJII(null, GPViewTrackData.class);
        Intrinsics.checkNotNull(c0iqfLJII, "null cannot be cast to non-null type com.bytedance.android.gamecp.common.track.filter.GPViewFilter");
        GPViewFilter gPViewFilter = (GPViewFilter) c0iqfLJII;
        gPViewFilter.getClass();
        ArrayList arrayList = (ArrayList) gPViewFilter.LJ(anchorView);
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            GPViewTrackData gPViewTrackData = (GPViewTrackData) arrayList.get(size);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(gPViewTrackData.getAttrs());
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : attrs.entrySet()) {
                if (linkedHashMap.containsKey(entry.getKey())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
            gPViewTrackData.setAttrs(linkedHashMap);
        }
    }

    public static void LJFF(View view, HashMap routeMap) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(routeMap, "routeMap");
        C0IQF c0iqfLJIIIIZZ = LJIIIIZZ(GPViewTrackData.class);
        Intrinsics.checkNotNull(c0iqfLJIIIIZZ, "null cannot be cast to non-null type com.bytedance.android.gamecp.common.track.filter.GPViewFilter");
        GPViewFilter gPViewFilter = (GPViewFilter) c0iqfLJIIIIZZ;
        gPViewFilter.getClass();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) gPViewFilter.LJ(view)).iterator();
        while (it.hasNext()) {
            GPViewTrackData gPViewTrackData = (GPViewTrackData) it.next();
            if (gPViewTrackData.isRootView()) {
                if (gPViewTrackData.isPageData()) {
                    map.put("previous_page", gPViewTrackData.getName());
                    map.put("previous_page_attr", gPViewTrackData.getAttrs());
                } else if (gPViewTrackData.isModuleData()) {
                    Object obj = gPViewTrackData.getLocationData().get("current_page");
                    Object obj2 = "";
                    if (obj == null) {
                        obj = "";
                    }
                    map.put("previous_page", obj);
                    Object obj3 = gPViewTrackData.getLocationData().get("current_page_attr");
                    if (obj3 != null) {
                        obj2 = obj3;
                    }
                    map.put("previous_page_attr", obj2);
                    arrayList.add(gPViewTrackData.getName());
                    arrayList2.add(gPViewTrackData.getAttrs());
                }
            } else {
                arrayList.add(gPViewTrackData.getName());
                arrayList2.add(gPViewTrackData.getAttrs());
            }
        }
        map.put("previous_module", arrayList);
        map.put("previous_module_attr", arrayList2);
        map.putAll(routeMap);
        routeMap.putAll(map);
    }

    public static void LJJ(Object obj, View pageRootView, C19694311uk c19694311uk) {
        Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
        LIZ();
        if (c19694311uk != null) {
            LJII.LIZIZ(obj, pageRootView, c19694311uk);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(com.bytedance.android.gamecp.common.track.model.GPTrackAction r3, com.bytedance.android.gamecp.common.track.model.GPViewTrackData r4, boolean r5) {
        /*
            java.lang.String r2 = "GamecpTracker"
            if (r4 == 0) goto L37
            if (r5 != 0) goto L26
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZIZ
            com.bytedance.android.gamecp.common.track.model.GPTrackDataType r0 = r4.getDataType()
            java.lang.String r0 = LJI(r0, r3)
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L1a
        L18:
            java.lang.String r1 = ""
        L1a:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L25
            java.lang.String r0 = "eventName is empty"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LJ(r2, r0)
        L25:
            return r1
        L26:
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZIZ
            com.bytedance.android.gamecp.common.track.model.GPTrackDataType r0 = com.bytedance.android.gamecp.common.track.model.GPTrackDataType.Result
            java.lang.String r0 = LJI(r0, r3)
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L1a
            goto L18
        L37:
            java.lang.String r0 = "view viewTrackData is empty, need use registerModule() to set "
            com.bytedance.android.gamecp.base.log.GameCPLogger.LJ(r2, r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.track.GamecpTracker.LJ(com.bytedance.android.gamecp.common.track.model.GPTrackAction, com.bytedance.android.gamecp.common.track.model.GPViewTrackData, boolean):java.lang.String");
    }

    public static void LJJIIJ(View view, String productType, Map extraAttrs) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraAttrs, "extraAttrs");
        Intrinsics.checkNotNullParameter(productType, "productType");
        GPViewTrackData gPViewTrackDataLJIIJJI = LJIIJJI(view);
        String strLJ = LJ(GPTrackAction.SHOW, gPViewTrackDataLJIIJJI, true);
        if (TextUtils.isEmpty(productType) && (gPViewTrackDataLJIIJJI == null || (productType = gPViewTrackDataLJIIJJI.getName()) == null)) {
            productType = "";
        }
        LJJI(view, strLJ, productType, extraAttrs, true);
    }

    public final void LJJIIJZLJL(View view, float f, Map<String, ? extends Object> map) {
        String strLJ = LJ(GPTrackAction.DURATION, LJIIJJI(view), false);
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.put("duration", String.valueOf(f));
        getClass();
        LJJI(view, strLJ, "", map2, false);
    }

    public static void LJJIFFI(View view, String eventName, Map extra) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        HashMap<String, String> map = new HashMap<>();
        HashMap map2 = new HashMap();
        map2.putAll(extra);
        PageCommonParamManager pageCommonParamManager = LJII;
        TrackViewUtils.LIZ.getClass();
        pageCommonParamManager.LIZLLL(TrackViewUtils.LIZIZ(view), null, map);
        String str2 = (String) map2.get("module_name");
        if (str2 != null && str2.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "game_ad", false, 2, (Object) null)) {
            if (TextUtils.equals(eventName, "dygame_module_show")) {
                HashMap<String, String> map3 = LJIIIIZZ;
                map3.clear();
                map3.putAll(map);
            } else {
                HashMap<String, String> map4 = LJIIIIZZ;
                if ((!map4.isEmpty()) && (map.isEmpty() || map.size() < map4.size())) {
                    map.putAll(map4);
                }
            }
            try {
                CharSequence charSequence = (CharSequence) map2.get("attr");
                if (charSequence != null && charSequence.length() != 0) {
                    Object obj = map2.get("attr");
                    Intrinsics.checkNotNull(obj);
                    JSONObject jSONObject = new JSONObject((String) obj);
                    if (TextUtils.equals(eventName, "dygame_module_duration")) {
                        Map<String, String> map5 = LIZLLL;
                        Map map6 = MapsKt__MapsKt.toMap(map5);
                        ((LinkedHashMap) map5).clear();
                        if (map6.isEmpty()) {
                            String strOptString = jSONObject.optString("duration_type");
                            if (strOptString == null || strOptString.length() == 0) {
                                jSONObject.put("duration_type", "active");
                            }
                            String strOptString2 = jSONObject.optString("active_type");
                            if (strOptString2 == null || strOptString2.length() == 0) {
                                jSONObject.put("active_type", "other");
                            }
                        } else {
                            C637502Ty.LIZ(map6, jSONObject);
                        }
                    }
                    String strOptString3 = jSONObject.optString("unique_key", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    if (strOptString3.length() > 0) {
                        jSONObject.remove("unique_key");
                    }
                    if (TextUtils.equals(eventName, "dygame_module_show")) {
                        IGameCpLiveOuterService iGameCpLiveOuterService = (IGameCpLiveOuterService) C646030PFm.LIZ(IGameCpLiveOuterService.class);
                        if (iGameCpLiveOuterService != null && Intrinsics.areEqual(iGameCpLiveOuterService.isIntroducingCardManually("", "", "DEFAULT"), Boolean.TRUE)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        jSONObject.put("is_introducing", str);
                    }
                    map2.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.gam81", "senl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        map.putAll(map2);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            iGameCPService.buildExtraEventMap(eventName, map);
        }
        HostProxy.getHostService().getLogService().logV3(eventName, map);
    }

    public static void LJJI(View view, String str, String str2, Map map, boolean z) {
        GPViewFilter gPViewFilter;
        C0IQF c0iqfLJIIIIZZ = LJIIIIZZ(GPViewTrackData.class);
        if (c0iqfLJIIIIZZ instanceof GPViewFilter) {
            gPViewFilter = (GPViewFilter) c0iqfLJIIIIZZ;
        } else {
            gPViewFilter = null;
        }
        HashMap<String, String> map2 = new HashMap<>();
        if (gPViewFilter != null) {
            gPViewFilter.LIZIZ(view, map2, map, z, str2);
        }
        LJJIFFI(view, str, map2);
    }

    public static void LJJIJIIJI(View trackView, String name, GPTrackDataType dataType, Map attrs, Map routeData, boolean z) {
        Map<String, Object> mapEmptyMap;
        Intrinsics.checkNotNullParameter(trackView, "trackView");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        if (dataType == GPTrackDataType.PAGE) {
            GPViewTrackData gPViewTrackDataLJIIJJI = LJIIJJI(trackView);
            if (gPViewTrackDataLJIIJJI == null || (mapEmptyMap = gPViewTrackDataLJIIJJI.getRouterData()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            if (!(!routeData.isEmpty())) {
                routeData = mapEmptyMap;
            }
            LJJIJ(trackView, C19695611ux.LIZIZ(name, attrs, routeData, z, null));
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(trackView, 146));
            return;
        }
        if (dataType != GPTrackDataType.MODULE) {
            return;
        }
        LJJIJ(trackView, C19695611ux.LIZ(name, attrs, z, null));
        LJI.LIZIZ(trackView);
    }

    public final void LJIIL(View trackView, GPTrackAction trackAction, Map<String, ? extends Object> attrs, Map<String, ? extends Object> tempAttrs, boolean z, float f) {
        Intrinsics.checkNotNullParameter(trackView, "trackView");
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(tempAttrs, "tempAttrs");
        GPViewTrackData gPViewTrackDataLJIIJJI = LJIIJJI(trackView);
        if (gPViewTrackDataLJIIJJI != null) {
            LJJIIZI(trackView, attrs);
            if (z) {
                LJJIIJ(trackView, gPViewTrackDataLJIIJJI.getName(), tempAttrs);
                return;
            }
            int i = C19695711uy.LIZ[trackAction.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        GameCPLogger.LJ("GamecpTracker", "unknown trackAction");
                        return;
                    }
                    String strLJ = LJ(GPTrackAction.CLICK, LJIIJJI(trackView), false);
                    getClass();
                    LJJI(trackView, strLJ, "", tempAttrs, false);
                    return;
                }
                LJJIIJZLJL(trackView, f, tempAttrs);
                return;
            }
            LJJIIZ(trackView, tempAttrs);
        }
    }

    public static void LJIIZILJ(View moduleView, String moduleName, Map attrs, TrackRegisterStrategy trackRegisterStrategy, boolean z, int i) {
        C19726811zz c19726811zz;
        boolean z2 = z;
        if ((i & 8) != 0) {
            trackRegisterStrategy = null;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        GPViewTrackData gPViewTrackDataLIZ = C19695611ux.LIZ(moduleName, attrs, z2, trackRegisterStrategy);
        LIZ();
        LJJIJ(moduleView, gPViewTrackDataLIZ);
        LJI.LIZIZ(moduleView);
        if (trackRegisterStrategy == null) {
            C19695411uv c19695411uv = LJFF;
            c19695411uv.LIZJ(moduleView);
            c19695411uv.LIZLLL(moduleView);
            return;
        }
        if ((trackRegisterStrategy.getAutoReportStrategy() & 3) > 0) {
            LJFF.LIZIZ(moduleView, trackRegisterStrategy.getViewAppearRectLimit(), trackRegisterStrategy.enableViewEffectiveDetachCheck(), false, null, new ALambdaS615S0200000_39(trackRegisterStrategy, moduleView, 5));
        } else {
            LJFF.LIZJ(moduleView);
        }
        if ((trackRegisterStrategy.getAutoReportStrategy() & 4) > 0) {
            C19695411uv c19695411uv2 = LJFF;
            ALambdaS512S0200000_39 aLambdaS512S0200000_39 = new ALambdaS512S0200000_39(moduleView, trackRegisterStrategy, 110);
            c19695411uv2.getClass();
            c19695411uv2.LIZ();
            String strValueOf = String.valueOf(moduleView.hashCode());
            WeakReference<C19726811zz> weakReference = c19695411uv2.LIZIZ.get(strValueOf);
            if (weakReference != null && (c19726811zz = weakReference.get()) != null) {
                WeakReference<View> weakReference2 = c19726811zz.LIZLLL;
                if (weakReference2 != null && weakReference2.get() != null && c19726811zz.LJ) {
                    c19726811zz.LIZJ = aLambdaS512S0200000_39;
                    return;
                }
                c19726811zz.LIZIZ();
            }
            C19726811zz c19726811zz2 = new C19726811zz();
            c19726811zz2.LIZJ(moduleView, aLambdaS512S0200000_39);
            c19695411uv2.LIZIZ.put(strValueOf, new WeakReference<>(c19726811zz2));
            return;
        }
        LJFF.LIZLLL(moduleView);
    }

    public static void LJIJ(Object page, View pageRootView, String pageName, Map attrs, Map routeData, C19694311uk c19694311uk, boolean z) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        LJIJJ(page, pageRootView, pageName, attrs, routeData, new TrackRegisterStrategy() { // from class: X.11v8
            public final /* synthetic */ boolean LIZ = true;

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                if (this.LIZ) {
                    return 3;
                }
                return 0;
            }
        }, z, c19694311uk);
    }

    public static void LJIJI(Object page, View pageRootView, String pageName, Map attrs, Map routeData, TrackRegisterStrategy trackRegisterStrategy, boolean z) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        LJIJJ(page, pageRootView, pageName, attrs, routeData, trackRegisterStrategy, z, null);
    }

    public static void LJIJJLI(Object page, View pageRootView, String pageName, Map attrs, Map routeData, final boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        LJIJI(page, pageRootView, pageName, attrs, routeData, new TrackRegisterStrategy() { // from class: X.11v7
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                if (z) {
                    return 3;
                }
                return 0;
            }
        }, z2);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.11uz] */
    public static void LJIJJ(Object page, View pageRootView, String pageName, Map attrs, Map routeData, final TrackRegisterStrategy trackRegisterStrategy, boolean z, C19694311uk c19694311uk) {
        boolean zIsResumed;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        LIZ();
        LJJIJ(pageRootView, C19695611ux.LIZIZ(pageName, attrs, routeData, z, trackRegisterStrategy));
        if (c19694311uk != null) {
            LJII.LIZIZ(page, pageRootView, c19694311uk);
        }
        TrackViewUtils.LIZ.getClass();
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS835S0100000_4(pageRootView, 31));
        if (trackRegisterStrategy.enablePageAutoRouteData()) {
            C19695511uw c19695511uw = LJI;
            c19695511uw.getClass();
            c19695511uw.d.put(page, new WeakReference<>(pageRootView));
            C19696011v1 c19696011v1 = c19695511uw.a;
            c19696011v1.getClass();
            c19696011v1.LJ(page);
            if (!c19696011v1.a.contains(c19695511uw)) {
                c19696011v1.a.add(c19695511uw);
            }
        } else if (!trackRegisterStrategy.enablePageAutoRouteData()) {
            C19695511uw c19695511uw2 = LJI;
            c19695511uw2.getClass();
            c19695511uw2.d.remove(page);
        }
        if ((trackRegisterStrategy.getAutoReportStrategy() & 3) > 0) {
            C19696011v1 c19696011v12 = LJ;
            ?? r5 = new InterfaceC19696411v5() { // from class: X.11uz
                @Override // X.InterfaceC19696411v5
                public final void LIZIZ(View rootView) {
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    if ((trackRegisterStrategy.getAutoReportStrategy() & 1) > 0) {
                        Map<String, ? extends Object> showExtraAttrs = trackRegisterStrategy.getShowExtraAttrs();
                        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                        GamecpTracker.LJJIIZI(rootView, showExtraAttrs);
                        gamecpTracker.LJJIIZ(rootView, showExtraAttrs);
                    }
                }

                @Override // X.InterfaceC19696411v5
                public final void LIZ(float f, View rootView) {
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    if ((trackRegisterStrategy.getAutoReportStrategy() & 2) > 0) {
                        GamecpTracker.LIZ.LJJIIJZLJL(rootView, f, trackRegisterStrategy.getDurationTempExtraAttrs());
                    }
                }
            };
            c19696011v12.getClass();
            if (c19696011v12.b.size() >= 200) {
                Iterator<Map.Entry<String, C19695911v0>> it = c19696011v12.b.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().LIZ.get() == null) {
                        it.remove();
                    }
                }
            }
            c19696011v12.LJ(page);
            if (page instanceof Activity) {
                zIsResumed = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus((Activity) page);
            } else if (page instanceof Fragment) {
                zIsResumed = ((Fragment) page).isResumed();
            } else {
                zIsResumed = false;
            }
            c19696011v12.b.put(String.valueOf(page.hashCode()), new C19695911v0(new WeakReference(pageRootView), r5));
            if (zIsResumed) {
                c19696011v12.LIZJ(page);
                return;
            }
            return;
        }
        if ((trackRegisterStrategy.getAutoReportStrategy() & 3) <= 0) {
            C19696011v1 c19696011v13 = LJ;
            c19696011v13.getClass();
            c19696011v13.b.remove(String.valueOf(page.hashCode()));
        }
    }
}
