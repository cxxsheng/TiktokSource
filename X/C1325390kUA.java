package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325390kUA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(HotSearchItem hotSearchItem, boolean z) {
        String str;
        Integer numValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        String word = null;
        if (hotSearchItem != null) {
            numValueOf = Integer.valueOf(hotSearchItem.getPosition());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("rank", numValueOf);
        if (hotSearchItem != null) {
            word = hotSearchItem.getWord();
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", word);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_challenge_keyword", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "mobShootBtnShowOrClick", "(ZLcom/ss/android/ugc/aweme/discover/model/HotSearchItem;)V", "0");
    }

    public static void LIZ(String word, String enterFrom, String shootWay, String str, Map map, Effect effect, String str2) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", word);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        eventMapBuilderNewBuilder.appendParam("from_group_id", str);
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        if (effect != null) {
            strLIZ = C1340530ksa.LIZ(effect);
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("aigc_type", strLIZ);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("hotspot_id", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "mobShoot", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ss/android/ugc/effectmanager/effect/model/Effect;Ljava/lang/String;)V", "0");
    }
}
