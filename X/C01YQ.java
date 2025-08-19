package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.01YQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YQ {
    public static final ConcurrentHashMap<String, List<String>> LIZ = new ConcurrentHashMap<>();
    public static boolean LIZIZ;

    public static void LIZ(Map map) {
        long jLongValue;
        String strLIZ = C01YR.LIZ("mall_category_tab_bubble");
        if (strLIZ != null && strLIZ.length() != 0) {
            try {
                HashMap map2 = (HashMap) GsonUtil.fromJson(strLIZ, (Class) new HashMap().getClass());
                if (map2 != null) {
                    Set<Map.Entry> setEntrySet = map2.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        String str = (String) key;
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - 15552000;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (List) value) {
                            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) obj);
                            if (longOrNull != null) {
                                jLongValue = longOrNull.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            if (jLongValue > jCurrentTimeMillis) {
                                arrayList.add(obj);
                            }
                        }
                        map.put(str, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategoryTabBubbleKeva", "transStorageDataToMap", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("transStorageDataToMap error: ");
                sb.append(e.getMessage());
                ALog.e("CategoryTabBubbleKeva", StringBuilderCache.release(sb));
            }
        }
    }
}
