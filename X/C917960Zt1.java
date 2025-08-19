package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_FEATURE_EVENT_FILTER_CONFIG;
import com.bytedance.android.live.commonui.LIVE_RECOMMEND_INFO_CONFIG;
import com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.livesdk.config.LiveRecommendInfoConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Zt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917960Zt1 {
    public static final Integer LIZ = LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG.INSTANCE.getValue();
    public static final LiveRecommendInfoConfig LIZIZ;
    public static final List<String> LIZJ;
    public static final Map<String, List<String>> LIZLLL;
    public static final Map<String, List<String>> LJ;
    public static final List<String> LJFF;
    public static final List<String> LJI;
    public static final C918160ZtL LJII;

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ZtL] */
    static {
        List<String> listEmptyList;
        LiveRecommendInfoConfig value = LIVE_RECOMMEND_INFO_CONFIG.INSTANCE.getValue();
        LIZIZ = value;
        if (value.getEnable()) {
            listEmptyList = value.getEventList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZJ = listEmptyList;
        LIVE_FEATURE_EVENT_FILTER_CONFIG live_feature_event_filter_config = LIVE_FEATURE_EVENT_FILTER_CONFIG.INSTANCE;
        LIZLLL = live_feature_event_filter_config.getValue().getLiveAppendParamsMap();
        LJ = live_feature_event_filter_config.getValue().getLiveAppendRealtimeParamsMap();
        LJFF = live_feature_event_filter_config.getValue().getLiveFeaturesCollection();
        LJI = live_feature_event_filter_config.getValue().getLiveFeaturesCollectionEventList();
        LJII = new C18BX() { // from class: X.0ZtL
            @Override // X.C18BX
            public final void LIZ() {
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:404:0x07f0  */
            /* JADX WARN: Removed duplicated region for block: B:412:0x080e  */
            /* JADX WARN: Removed duplicated region for block: B:445:0x089f  */
            /* JADX WARN: Removed duplicated region for block: B:447:0x08a2  */
            /* JADX WARN: Removed duplicated region for block: B:527:0x0ac1  */
            @Override // X.C18BX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(int r30, java.lang.String r31, final java.util.Map r32) {
                /*
                    Method dump skipped, instructions count: 3038
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C918160ZtL.LIZIZ(int, java.lang.String, java.util.Map):void");
            }
        };
    }

    public static void LIZ(String str, Map map) {
        boolean z;
        List<String> listEmptyList;
        if (str == null || map == null) {
            return;
        }
        Map<String, List<String>> map2 = LIZLLL;
        if (map2 != null && !map2.isEmpty() && map2.keySet().contains(str)) {
            ConcurrentHashMap<String, Object> concurrentHashMapLJI = FeatureManager.LIZ.LJI(false);
            List<String> listEmptyList2 = map2.get(str);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            for (String str2 : listEmptyList2) {
                if (concurrentHashMapLJI.containsKey(str2)) {
                    map.put(str2, String.valueOf(concurrentHashMapLJI.get(str2)));
                }
            }
        }
        Map<String, List<String>> map3 = LJ;
        if (map3 != null && !map3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && map3.keySet().contains(str)) {
            List<String> listEmptyList3 = map3.get(str);
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            }
            for (String str3 : listEmptyList3) {
                map.put(str3, FeatureManager.LIZ.getFeature(str3, new Object()).toString());
            }
            if (map.containsKey("anchor_id")) {
                Map<String, List<String>> map4 = LJ;
                if (map4 == null || (listEmptyList = map4.get(str)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.contains("is_topn_room")) {
                    map.put("is_topn_room", String.valueOf(StringsKt__StringsKt.contains$default((CharSequence) FeatureManager.LIZ.getFeature("solaria_features_topn_anchors", ""), (CharSequence) String.valueOf(map.get("anchor_id")), false, 2, (Object) null)));
                }
            }
        }
        List<String> list = LJFF;
        if (list != null && (!list.isEmpty())) {
            List<String> listEmptyList4 = LJI;
            if (listEmptyList4 == null) {
                listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList4.contains(str)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (String str4 : list) {
                        jSONObject.putOpt(str4, FeatureManager.LIZ.getFeature(str4, new Object()));
                    }
                    map.put("live_features_collection", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.im.log16.fea9", "apep", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (TextUtils.equals(String.valueOf(map.get("enter_from_merge")), "homepage_tablive")) {
            for (String str5 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tablive_guide_id", "tablive_guide_anchor_id"})) {
                Object feature = FeatureManager.LIZ.getFeature(str5, "");
                if ((!StringsKt__StringsKt.isBlank((String) feature)) && feature != null) {
                    map.put(str5, feature);
                }
            }
        }
    }
}
