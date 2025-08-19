package X;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167420gNN extends ViewModel {
    public final Map<String, Long> a = new LinkedHashMap();
    public final LruCache<String, Long> b = new LruCache<>(20);

    public final long Zk1(String str) {
        boolean z;
        Long l;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (l = this.b.get(str)) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public final long Yk1(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        if (!TextUtils.isEmpty(sourceId) && this.a.containsKey(sourceId)) {
            Object obj = ((LinkedHashMap) this.a).get(sourceId);
            Intrinsics.checkNotNull(obj);
            return ((Number) obj).longValue();
        }
        return -1L;
    }

    public final void al1(long j, String str) {
        if (str == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (j >= 0) {
                C1167410gNM.LIZJ = true;
                this.b.put(str, Long.valueOf(j));
                C1167410gNM.LJ.put(str, Long.valueOf(j));
                C1167410gNM.LIZ = false;
            } else if (this.b.get(str) != null) {
                LruCache<String, Long> lruCache = C1167410gNM.LIZLLL;
                Long l = lruCache.get(str);
                if (l == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("soureid ");
                    sb.append(str);
                    sb.append(" time");
                    sb.append(j);
                    sb.append("  size${SearchDurationCalculator.mPlayStartTimeRecords.size() record");
                    sb.append(lruCache);
                    sb.append(' ');
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                } else {
                    if (!C1167410gNM.LIZ) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                        LruCache<String, Long> lruCache2 = C1167410gNM.LIZIZ;
                        Long l2 = lruCache2.get(str);
                        if (l2 != null) {
                            lruCache2.put(str, Long.valueOf(jCurrentTimeMillis + l2.longValue()));
                        } else {
                            lruCache2.put(str, Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                    C1167410gNM.LIZ = false;
                    C1167410gNM.LIZJ = false;
                    this.b.remove(str);
                    C1167410gNM.LJFF.put(str, Long.valueOf(System.currentTimeMillis()));
                    C1167410gNM.LJ.remove(str);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (j >= 0) {
                this.a.put(str, Long.valueOf(j));
                C1167410gNM.LIZLLL.put(str, Long.valueOf(j));
            } else {
                this.a.remove(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("remove : sourceID");
                sb2.append(str);
                StringBuilderCache.release(sb2);
            }
        }
    }
}
