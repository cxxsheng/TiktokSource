package com.bytedance.android.live.base.abtest;

import X.C02H7;
import X.C937180aO1;
import X.C937190aO2;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ABTestConfigMapper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABTestConfigMapper$keyToClass$2) new Function0<ConcurrentHashMap<String, Class<?>>>() { // from class: com.bytedance.android.live.base.abtest.ABTestConfigMapper$keyToClass$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<String, Class<?>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABTestConfigMapper$keyToClassPath$2) new Function0<Map<String, String>>() { // from class: com.bytedance.android.live.base.abtest.ABTestConfigMapper$keyToClassPath$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, String> invoke() {
            Map<String, String> mapLIZ;
            Object obj = new Object() { // from class: X.02H7

                @SerializedName("enable")
                public boolean LIZ = true;

                @SerializedName("key_to_path")
                public Map<String, String> LIZIZ = new HashMap();

                public final Map<String, String> LIZ() {
                    return this.LIZIZ;
                }
            };
            Gson gson = C937190aO2.LIZ;
            C02H7 c02h7 = (C02H7) C937180aO1.LJ("live_ab_host_config_v2", C02H7.class, obj, false);
            if (c02h7 != null && (mapLIZ = c02h7.LIZ()) != null) {
                return mapLIZ;
            }
            HashMap map = new HashMap();
            map.put("live_feed_rev_multi_view_enable", "com.ss.android.ugc.aweme.experiment.LiveRevMultiFeedConfig");
            map.put("ttlive_rev_link_feed_mini_enable", "com.ss.android.ugc.aweme.experiment.LiveRevPkFeedMiniConfig");
            map.put("ttlive_rev_link_enter_opt", "com.ss.android.ugc.aweme.experiment.LiveRevLinkEnterOptConfig");
            map.put("ttlive_rev_link_feed_opt", "com.ss.android.ugc.aweme.experiment.LiveRevLinkFeedOptConfig");
            map.put("ttlive_rev_link_feed_play_relayout_opt", "com.ss.android.ugc.aweme.experiment.LiveRevLinkFeedPlayOptConfig");
            map.put("live_audience_list_opt_type", "com.ss.android.ugc.aweme.experiment.LiveAudienceListOpt");
            map.put("live_audience_list_avatar_format", "com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig");
            map.put("live_schema_enter_live_opt", "com.ss.android.ugc.aweme.experiment.LiveSchemaEnterLiveOpt");
            return map;
        }
    });
}
