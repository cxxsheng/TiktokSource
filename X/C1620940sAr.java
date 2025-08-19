package X;

import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620940sAr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map) {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || filter.getMap() == null) {
            return;
        }
        String str = "";
        if (filter.getMap().containsKey("enter_from_merge")) {
            String str2 = filter.getMap().get("enter_from_merge");
            if (str2 == null) {
                str2 = "";
            }
            map.put("enter_from_merge", str2);
        }
        if (filter.getMap().containsKey("enter_method")) {
            String str3 = filter.getMap().get("enter_method");
            if (str3 == null) {
                str3 = "";
            }
            map.put("enter_method", str3);
        }
        if (filter.getMap().containsKey("action_type")) {
            String str4 = filter.getMap().get("action_type");
            if (str4 != null) {
                str = str4;
            }
            map.put("action_type", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Map logMap) {
        Object obj;
        Object obj2;
        Object obj3;
        LivePerfBizLevel livePerfBizLevel;
        Integer num;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Lazy lazy = PlatformExpUtils.LIZ;
        Boolean value = C081K.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue()) {
            return;
        }
        boolean zLIZ = TopSpeedModeUtils.LIZ();
        String str = ProfileManager.VERSION;
        if (zLIZ) {
            TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
            if (!((Boolean) C1621250sBM.LIZJ.c).booleanValue()) {
                str = "0";
            }
            logMap.put("top_speed", str);
            Set<String> set = topSpeedModeManager.LIZIZ;
            logMap.put("degrade_scene_count", String.valueOf(set.size()));
            StringBuilder sb = new StringBuilder();
            if (set.size() > 0) {
                for (String str2 : set) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append(" 、");
                    sb.append(StringBuilderCache.release(sb2));
                }
                logMap.put("degrade_scene", sb.toString());
            }
            logMap.put("exp_degrade_level", String.valueOf(topSpeedModeManager.LIZLLL.c.intValue()));
            logMap.put("exp_degrade_risk_level", String.valueOf(topSpeedModeManager.LJ.c.intValue()));
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter != null && filter.getMap() != null) {
                String str3 = "";
                if (filter.getMap().containsKey("enter_from_merge")) {
                    String str4 = filter.getMap().get("enter_from_merge");
                    if (str4 == null) {
                        str4 = "";
                    }
                    logMap.put("enter_from_merge", str4);
                }
                if (filter.getMap().containsKey("enter_method")) {
                    String str5 = filter.getMap().get("enter_method");
                    if (str5 == null) {
                        str5 = "";
                    }
                    logMap.put("enter_method", str5);
                }
                if (filter.getMap().containsKey("action_type")) {
                    String str6 = filter.getMap().get("action_type");
                    if (str6 != null) {
                        str3 = str6;
                    }
                    logMap.put("action_type", str3);
                }
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_top_speed_monitor", logMap, Room.class, C274780Aj3.class);
            return;
        }
        if (!((Boolean) C1620950sAs.LJFF.c).booleanValue()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        logMap.put("normal_fluency", obj);
        if (!((Boolean) C1620950sAs.LJII.c).booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        logMap.put("best_fluency", obj2);
        if (!C1620950sAs.LIZLLL) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        logMap.put("play_opt", obj3);
        if (!PlatformExpUtils.LIZIZ()) {
            str = "0";
        }
        logMap.put("low_phone_degrade", str);
        Set<InterfaceC1611180rv7> set2 = C1620950sAs.LJIIIIZZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<InterfaceC1611180rv7> it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        logMap.put("degrade_scene_count", String.valueOf(CollectionsKt___CollectionsKt.toMutableSet(arrayList).size()));
        C1621110sB8 c1621110sB8 = C1620950sAs.LIZJ;
        if (c1621110sB8 != null && (num = c1621110sB8.LIZIZ) != null) {
            logMap.put("exp_degrade_level", String.valueOf(num.intValue()));
        }
        C1620930sAq c1620930sAq = C1620950sAs.LIZIZ;
        if (c1620930sAq != null && (livePerfBizLevel = c1620930sAq.LIZIZ) != null) {
            logMap.put("real_degrade_level", String.valueOf(livePerfBizLevel.getLevel()));
        }
        Set<InterfaceC1611180rv7> set3 = C1620950sAs.LJIIIIZZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        Iterator<InterfaceC1611180rv7> it2 = set3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().getKey());
        }
        logMap.put("degrade_scene", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toMutableSet(arrayList2), "、", null, null, 0, null, null, 62, null));
        LIZ(logMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_degrade_biz_monitor", logMap, Room.class, C274780Aj3.class);
    }

    public static void LIZJ(String actType, Map logExtra) {
        String str;
        Intrinsics.checkNotNullParameter(actType, "actType");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Lazy lazy = PlatformExpUtils.LIZ;
        Boolean value = C081K.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue()) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(logExtra);
        map.put("push_action_type", actType);
        if (PlatformExpUtils.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("low_phone_degrade", str);
        LIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_degrade_push_monitor", map, Room.class, C274780Aj3.class);
    }
}
