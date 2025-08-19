package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C895103Va implements ByteXGenericLifecycleObserver {
    public static final C895103Va a;
    public static String b;
    public static ConcurrentHashMap<String, Long> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onLifecycleStop();
        }
    }

    static {
        C895103Va c895103Va = new C895103Va();
        a = c895103Va;
        b = "default";
        c = new ConcurrentHashMap<>();
        c895103Va.LIZIZ();
    }

    public final void LIZIZ() {
        try {
            String string = C03AK.LIZ.LIZ().getString("moment_read_timestamps", "{}");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c = LIZ(string);
            b = LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ut.mom9", "fetsta14fke", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ReadTimeCache", e);
        }
    }

    public final String LIZJ() {
        if (AccountProxyService.get().userService().isLogin()) {
            String curUserId = AccountProxyService.get().userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            return curUserId;
        }
        return "default";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onLifecycleStop() {
        String json;
        ConcurrentHashMap<String, Long> concurrentHashMap = c;
        try {
            HashMap map = new HashMap();
            if (concurrentHashMap != null) {
                for (Map.Entry<String, Long> entry : concurrentHashMap.entrySet()) {
                    map.put(entry.getKey(), String.valueOf(entry.getValue().longValue()));
                }
            }
            json = GsonUtil.getGson().toJson(map);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ut.mom9", "con1tstr", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ReadTimeCache", e);
            json = "{}";
        }
        C03AK.LIZ.LIZ().storeString("moment_read_timestamps", json);
    }

    public static ConcurrentHashMap LIZ(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) GsonUtil.getGson().fromJson(str, (Type) ConcurrentHashMap.class);
            Intrinsics.checkNotNull(concurrentHashMap2);
            for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                concurrentHashMap.put(entry.getKey(), Long.valueOf(Long.parseLong((String) entry.getValue())));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ut.mom9", "con1thasma", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ReadTimeCache", e);
        }
        return concurrentHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(long j, String uid) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Long l = c.get(uid);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (j > jLongValue) {
            c.put(uid, Long.valueOf(j));
        }
        if (c.size() > 70) {
            LinkedList linkedList = new LinkedList(c.entrySet());
            Collections.sort(linkedList, new Comparator<Map.Entry<Object, Object>>() { // from class: X.02DR
                @Override // java.util.Comparator
                public final int compare(Map.Entry<Object, Object> entry, Map.Entry<Object, Object> entry2) {
                    Map.Entry<Object, Object> entry3 = entry;
                    Map.Entry<Object, Object> entry4 = entry2;
                    if (entry3 == null) {
                        if (entry4 == null) {
                            return 0;
                        }
                        return -1;
                    }
                    if (entry4 == null) {
                        return 1;
                    }
                    Comparable comparable = (Comparable) entry3.getValue();
                    if (comparable == null) {
                        return 0;
                    }
                    return comparable.compareTo(entry4.getValue());
                }
            });
            ConcurrentHashMap<String, Long> concurrentHashMap = new ConcurrentHashMap<>();
            int i = 50;
            for (Map.Entry entry : CollectionsKt___CollectionsKt.reversed(linkedList)) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (i == 0) {
                    break;
                }
                concurrentHashMap.put(key, value);
                i--;
            }
            c = concurrentHashMap;
        }
    }
}
