package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.bean.LiveLifePitayaPreloadInfo;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20033313Jw {
    public static Aweme LJFF;
    public static LiveLifePitayaPreloadInfo LJI;
    public static boolean LJIIIIZZ;
    public static String LJIIIZ;
    public static final Map<String, Object> LJIIJ;
    public static final C20033313Jw LIZ = new C20033313Jw();
    public static final Gson LIZIZ = GsonUtil.getGson();
    public static final MutableLiveData<LiveLifePitayaPreloadInfo> LIZJ = new MutableLiveData<>();
    public static final int LIZLLL = 10;
    public static final Keva LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("life_poi_detail_preload_keva_key", 1);
    public static int LJII = 10;

    static {
        Double dValueOf = Double.valueOf(-1.0d);
        LJIIJ = MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_common_battery_pct", -1), TuplesKt.to("aweme_common_battery_temperature", -1), TuplesKt.to("aweme_common_cpu_rate", dValueOf), TuplesKt.to("aweme_common_cpu_proc_rate", dValueOf), TuplesKt.to("memory_available_rate", dValueOf), TuplesKt.to("ui_stall_rate", dValueOf), TuplesKt.to("net_quality", -1), TuplesKt.to("solaria_features_live_night_degration_non_sensitive_beta", -1), TuplesKt.to("solaria_features_live_night_degration_sensitive_beta", -1));
    }

    public static void LJFF(String str) {
        EventCenter.enqueueEvent(new Event("life_live_unit_section", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("section", str))))));
    }

    public static boolean LIZ(Aweme aweme, String str) {
        boolean zLJIIJJI;
        Map<String, List<String>> mapLIZIZ;
        List<String> list;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        String code;
        Object objCreateFailure;
        if (PoiAnchorPreloadAb.LIZIZ()) {
            C01Y1 c01y1LJIIIIZZ = PoiAnchorPreloadAb.LIZLLL().LJIIIIZZ();
            if (c01y1LJIIIIZZ != null && (mapLIZIZ = c01y1LJIIIIZZ.LIZIZ()) != null && (list = mapLIZIZ.get(str)) != null && aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiBackendType = poiStruct.poiBackendType) != null && (code = poiBackendType.getCode()) != null) {
                try {
                    objCreateFailure = code.subSequence(0, 2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.set1.poi47", "matsmacon", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = "";
                }
                zLJIIJJI = CollectionsKt___CollectionsKt.contains(list, objCreateFailure);
            } else {
                zLJIIJJI = false;
            }
        } else {
            zLJIIJJI = PoiAnchorPreloadAb.LIZLLL().LJIIJJI();
        }
        if (!zLJIIJJI) {
            ALog.d("PoiPreloadManager", "smart off ,不执行原子能力");
            return false;
        }
        if (PoiAnchorPreloadAb.LIZLLL().LIZLLL() && !LJ.getBoolean("life_poi_pitaya_result_key_for_smart", false)) {
            ALog.d("PoiPreloadManager", "smart 消费pitaya数据，pitaya不preload");
            return false;
        }
        if (PoiAnchorPreloadAb.LIZ(aweme, str) && !LJ.getBoolean("life_poi_local_life_pitaya_result_key_for_smart", true)) {
            ALog.d("PoiPreloadManager", "smart 消费pitaya数据，pitaya不preload");
            return false;
        }
        return LJ(aweme, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20033313Jw.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    public static void LIZLLL(String eventName, Aweme aweme, Map map) {
        String logExtra;
        String code;
        String aid;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        AnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str = "";
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (logExtra = anchorInfo.getLogExtra()) == null) {
            logExtra = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        try {
            Object objFromJson = new GsonBuilder().create().fromJson(logExtra, HashMap.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                if ((entry.getKey() instanceof String) && entry.getValue() != null) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                    eventMapBuilderNewBuilder.appendParam((String) key, entry.getValue());
                }
            }
            if (map != null) {
                Object obj = map.get("rule_key");
                if (obj != null) {
                    eventMapBuilderNewBuilder.appendParam("rule_key", obj);
                }
                Object obj2 = map.get("delay_time");
                if (obj2 != null) {
                    eventMapBuilderNewBuilder.appendParam("delay_time", obj2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.pre1.poi74", "firePreLoadPoint", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PoiPreloadManager", e);
        }
        if (aweme == null || (poiStruct = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", code);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(eventName, mapBuilder);
    }

    public static void LIZIZ(C20033313Jw c20033313Jw, PoiBundle poiBundle, View view, String str) {
        c20033313Jw.getClass();
        if (poiBundle != null && view != null) {
            String strLIZIZ = C1008860cFd.LIZIZ(view, "c70244.d11415", null, str, true, C1014910cPO.LIZLLL(), null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("virtualToken: ");
            sb.append(strLIZIZ);
            sb.append(", btmStandData: ");
            sb.append(str);
            ALog.d("life-anchor-btm", StringBuilderCache.release(sb));
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                if (poiBundle.requestHeaderParamsMap == null) {
                    poiBundle.requestHeaderParamsMap = new LinkedHashMap();
                }
                Map<String, String> requestHeaderParamsMap = poiBundle.requestHeaderParamsMap;
                Intrinsics.checkNotNullExpressionValue(requestHeaderParamsMap, "requestHeaderParamsMap");
                requestHeaderParamsMap.put("life_btm_virtual_token", strLIZIZ);
            }
        }
    }

    public final void LIZJ(View view, FragmentActivity fragmentActivity, Float f, Aweme aweme, Function0 getPoiBundle) {
        String aid;
        Object objCreateFailure;
        String btmStandData;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        Intrinsics.checkNotNullParameter(getPoiBundle, "getPoiBundle");
        if (fragmentActivity == null || aweme == null || LJFF == null) {
            return;
        }
        String aid2 = aweme.getAid();
        Aweme aweme2 = LJFF;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        String str = new SimpleDateFormat("HH").format(new Date());
        Intrinsics.checkNotNull(str);
        int i = Integer.parseInt(str);
        int iIntValue = 0;
        if (19 <= i && i < 23 && !PoiAnchorPreloadAb.LIZLLL().LJFF()) {
            ALog.d("PoiPreloadManager", "晚高峰，不预加载");
            return;
        }
        if (f != null) {
            f.floatValue();
            Integer num = aweme.duration;
            if (num != null) {
                iIntValue = num.intValue();
            }
            if ((iIntValue * f.floatValue()) / 100 < LJII || LJIIIIZZ) {
                return;
            }
            LJIIIIZZ = true;
            try {
                objCreateFailure = LIZIZ.toJson(LJI);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.pre1.poi74", "checkPoiPreLoad", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = "";
            }
            String predictionMode = (String) objCreateFailure;
            PoiBundle poiBundle = (PoiBundle) getPoiBundle.invoke();
            PoiStruct poiAnchorStructV2 = aweme.getPoiAnchorStructV2();
            if (poiAnchorStructV2 != null && (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                btmStandData = poiItemAnchorInfo.getBtmStandData();
            } else {
                btmStandData = null;
            }
            LIZIZ(this, poiBundle, view, btmStandData);
            int i2 = C1903680zWt.LIZ;
            Intrinsics.checkNotNull(predictionMode);
            Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
            LJIIIZ = PoiPreloadManager.LJIIJJI().LIZIZ(fragmentActivity, poiBundle, predictionMode);
            LIZLLL("life_anchor_detail_preload", LJFF, null);
        }
    }
}
