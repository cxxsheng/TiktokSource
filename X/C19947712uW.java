package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureActionStaTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19947712uW extends C19948612uf implements InterfaceC19936012sd {
    public static long e;
    public static final C19947712uW b = new C19947712uW();
    public static boolean c = true;
    public static int d = 8;
    public static final String[] f = {"ac_launch_cnt", "ac_exit_cnt", "ac_weak_net_cnt", "ac_like_cnt", "ac_comment_cnt", "ac_favorite_cnt", "ac_follow_cnt", "ac_head_cnt", "ac_more_cnt", "ac_more_cnt", "ac_play_cnt", "ac_block_cnt", "ac_finish_cnt", "ac_skip_cnt"};
    public static final String[] g = {"ac_weak_net_duration"};

    public final void LJIIJ() {
        C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.12uX
            public static final Map<String, String> b = MapsKt__MapsKt.mapOf(new Pair("like", "ac_like_cnt"), new Pair("click_comment_button", "ac_comment_cnt"), new Pair("favourite_video", "ac_favorite_cnt"), new Pair("follow", "ac_follow_cnt"), new Pair("enter_personal_detail", "ac_head_cnt"), new Pair("click_more_button", "ac_more_cnt"), new Pair("video_play", "ac_play_cnt"), new Pair("video_block", "ac_block_cnt"), new Pair("video_play_finish", "ac_finish_cnt"));

            @Override // X.InterfaceC594602Dl
            public final Set<String> LIZ() {
                return b.keySet();
            }

            @Override // X.InterfaceC594602Dl
            public final void LIZIZ(String event, C19948512ue params) {
                String str;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                C2122608Dd.LIZIZ.getClass();
                if (C2122608Dd.LJ && (str = b.get(event)) != null) {
                    C2122608Dd.LJIIIZ(str, false);
                }
            }
        });
        MLCommonService.Companion.getClass();
        IMLCommonService iMLCommonService = C03W1.LIZ;
        iMLCommonService.addCommonEventListener("app_background", this);
        iMLCommonService.addCommonEventListener("net_level_change", this);
        C2122608Dd.LIZIZ.getClass();
        C2122608Dd.LJIIIZ("ac_launch_cnt", false);
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureActionStaTypeConfig fTypeActionSta;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeActionSta = features.getFTypeActionSta()) != null && fTypeActionSta.getEnable() && c) {
            C2122608Dd c2122608Dd = C2122608Dd.LIZIZ;
            c2122608Dd.getClass();
            C2122608Dd.LJ = true;
            long timeLimit = fTypeActionSta.getTimeLimit();
            c2122608Dd.getClass();
            C2122608Dd.LJFF = timeLimit;
            b.LJIIJ();
            c = false;
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String feature, JSONObject jSONObject) {
        long jLongValue;
        int iIntValue;
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (ArraysKt___ArraysKt.contains(f, feature)) {
            C2122608Dd.LIZIZ.getClass();
            Integer num = (Integer) ((LinkedHashMap) C2122608Dd.LIZJ).get(feature);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return Integer.valueOf(iIntValue);
        }
        if (ArraysKt___ArraysKt.contains(g, feature)) {
            C2122608Dd.LIZIZ.getClass();
            Long l = (Long) ((LinkedHashMap) C2122608Dd.LIZLLL).get(feature);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue);
        }
        return null;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Integer num;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                C2122608Dd.LIZIZ.getClass();
                C2122608Dd.LJIIIZ("ac_exit_cnt", false);
                return;
            } else {
                C2122608Dd.LIZIZ.getClass();
                C2122608Dd.LJIIIZ("ac_launch_cnt", false);
                return;
            }
        }
        if (!Intrinsics.areEqual(type, "net_level_change")) {
            return;
        }
        Object objLIZIZ = null;
        if (c19948512ue != null) {
            objLIZIZ = c19948512ue.LIZIZ("type");
        }
        if (!(objLIZIZ instanceof Integer) || (num = (Integer) objLIZIZ) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue <= 3) {
            if (d > 3) {
                e = System.currentTimeMillis();
                C2122608Dd.LIZIZ.getClass();
                C2122608Dd.LJIIIZ("ac_weak_net_cnt", false);
            }
        } else if (d <= 3) {
            long jCurrentTimeMillis = System.currentTimeMillis() - e;
            C2122608Dd c2122608Dd = C2122608Dd.LIZIZ;
            long j = e;
            c2122608Dd.getClass();
            C2122608Dd.LJIIJ(j, jCurrentTimeMillis, "ac_weak_net_duration", false);
        }
        d = iIntValue;
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureActionStaTypeConfig fTypeActionSta;
        long jLongValue;
        int iIntValue;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeActionSta = features.getFTypeActionSta()) == null || !fTypeActionSta.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        for (String action : f) {
            C2122608Dd.LIZIZ.getClass();
            Intrinsics.checkNotNullParameter(action, "action");
            Integer num = (Integer) ((LinkedHashMap) C2122608Dd.LIZJ).get(action);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            mapLIZLLL.put(action, Integer.valueOf(iIntValue));
        }
        for (String action2 : g) {
            C2122608Dd.LIZIZ.getClass();
            Intrinsics.checkNotNullParameter(action2, "action");
            Long l = (Long) ((LinkedHashMap) C2122608Dd.LIZLLL).get(action2);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            mapLIZLLL.put(action2, Long.valueOf(jLongValue));
        }
    }
}
