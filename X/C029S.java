package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.cacheability.GrouponCacheAbilityImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCacheAbilityConfig;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCacheAbilitySetting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.029S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029S<V> implements Callable {
    public static final C029S<V> a = new C029S<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object objCreateFailure;
        synchronized (GrouponCacheAbilityImpl.LIZ) {
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iCount = GrouponCacheAbilityImpl.LJFF().count();
                Lazy lazy = GrouponCacheAbilitySetting.LIZIZ;
                long j = 60;
                long maxUnuseTime = ((GrouponCacheAbilityConfig) lazy.getValue()).getMaxUnuseTime() * j * j * 1000;
                int iMax = Math.max(0, iCount - ((GrouponCacheAbilityConfig) lazy.getValue()).getMaxCount());
                Map<String, ?> all = GrouponCacheAbilityImpl.LJFF().getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        arrayList2.add(new Pair(key, Long.valueOf(new JSONObject((String) value).optLong("visit_time"))));
                    } else {
                        arrayList.add(key);
                    }
                }
                int iMax2 = Math.max(0, iMax - arrayList.size());
                if (arrayList2.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: X.02BB
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t2).getSecond(), (Long) ((Pair) t3).getSecond());
                        }
                    });
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (System.currentTimeMillis() - ((Number) pair.getSecond()).longValue() >= maxUnuseTime || iMax2 > 0) {
                        arrayList.add(pair.getFirst());
                        iMax2--;
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    GrouponCacheAbilityImpl grouponCacheAbilityImpl = GrouponCacheAbilityImpl.LIZ;
                    GrouponCacheAbilityImpl.LJFF().erase(str);
                    C5661022m.LIZ("delete_data", str, "", str, true);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkRepo: clearCount: ");
                GrouponCacheAbilityImpl grouponCacheAbilityImpl2 = GrouponCacheAbilityImpl.LIZ;
                sb.append(GrouponCacheAbilityImpl.LJFF().count());
                sb.append('}');
                StringBuilderCache.release(sb);
                objCreateFailure = 0;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.cacheability.GrouponCacheAbilityImpl$checkRepo$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return Result.m1865boximpl(objCreateFailure);
    }
}
