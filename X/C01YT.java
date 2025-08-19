package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YT {
    public static final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>();
    public static boolean LIZIZ;

    public static List LIZ() {
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<String, Long> entry : LIZ.entrySet()) {
            String key = entry.getKey();
            long jLongValue = entry.getValue().longValue();
            if (key.length() > 0 && DateUtils.LJI(jLongValue, jCurrentTimeMillis)) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public static void LIZIZ(Map map) {
        String strLIZ = C01YR.LIZ("mall_category_tab_enter_time");
        if (strLIZ != null && strLIZ.length() != 0) {
            try {
                HashMap map2 = (HashMap) GsonUtil.fromJson(strLIZ, (Class) new HashMap().getClass());
                if (map2 != null) {
                    Set<Map.Entry> setEntrySet = map2.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        map.put((String) key, Long.valueOf(((Number) value).longValue()));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategoryEnterTabKeva", "transStorageDataToMap", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("transStorageDataToMap error: ");
                sb.append(e.getMessage());
                ALog.e("CategoryEnterTabKeva", StringBuilderCache.release(sb));
            }
        }
    }
}
