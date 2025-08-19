package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213340hZR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map) throws NumberFormatException {
        long j;
        if (map != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Set requiredKeys = SetsKt__SetsKt.setOf((Object[]) new String[]{"from_scene", "target_page", "biz_code", "pitaya_business_name", "parse_param_start_time"});
                String str = (String) map.get("parse_param_start_time");
                if (str != null) {
                    j = Long.parseLong(str);
                } else {
                    j = 0;
                }
                long j2 = jCurrentTimeMillis - j;
                Intrinsics.checkNotNullParameter(requiredKeys, "requiredKeys");
                ArrayList arrayList = new ArrayList();
                for (Object obj : requiredKeys) {
                    if (!map.containsKey((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (!(!arrayList.isEmpty())) {
                    Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                    mutableMap.put("prefetch_start_duration", String.valueOf(j2));
                    C1015280cPz.LIZJ("life_smart_preload_action", mutableMap);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.biz.mob.LifeSmartPreloadMobUtils", "smartPreloadMob", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
