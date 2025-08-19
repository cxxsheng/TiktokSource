package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UX4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UX4 {
    public static final Map<String, C01O4> LIZ = new LinkedHashMap();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"top_right_banner", "bottom_banner", "short_touch"});

    public static void LIZIZ(Long l) {
        if (!C1481610oY8.LIZ().booleanValue()) {
            return;
        }
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            LIZ(l, (String) it.next(), "OPEN_LIVE_SCHEMA_END");
        }
    }

    public static Map LIZJ(Long l, String activityType) {
        Long l2;
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        if (!C1481610oY8.LIZ().booleanValue()) {
            return null;
        }
        try {
            Map<String, C01O4> map = LIZ;
            C01O4 c01o4 = (C01O4) ((LinkedHashMap) map).get(activityType);
            if (c01o4 != null) {
                l2 = c01o4.LIZ;
            } else {
                l2 = null;
            }
            if (l2 != null && Intrinsics.areEqual(c01o4.LIZ, l)) {
                return c01o4.LIZIZ;
            }
            map.put(activityType, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.act.act32", "gcad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static void LIZ(Long l, String str, String str2) {
        Long l2;
        Map<String, Long> map;
        if (C1481610oY8.LIZ().booleanValue() && l != null) {
            try {
                if (l.longValue() > 0) {
                    Map<String, C01O4> map2 = LIZ;
                    C01O4 c01o4 = (C01O4) ((LinkedHashMap) map2).get(str);
                    if (c01o4 != null) {
                        l2 = c01o4.LIZ;
                    } else {
                        l2 = null;
                    }
                    if (Intrinsics.areEqual(l2, l) && (map = c01o4.LIZIZ) != null) {
                        map.put(str2, Long.valueOf(System.currentTimeMillis()));
                    } else {
                        map2.put(str, new C01O4(l, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str2, Long.valueOf(System.currentTimeMillis())))));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.act.act32", "ca", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
