package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1816306xC<T> implements ILiveLogFilter<T> {
    public final Map<String, String> LIZ = Collections.synchronizedMap(new HashMap());

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public void setData(T t2) {
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final Map<String, String> getMap() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void remove(String str) {
        this.LIZ.remove(str);
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void putAll(Map<String, String> map) {
        if (!C2359291HGy.LIZIZ() && !LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread exception, current thread: ");
            sb.append(ThreadMethodProxy.currentThread().toString());
            sb.append(", id: ");
            sb.append(ThreadMethodProxy.currentThread().getId());
            C1614170rzw.LIZ("ttlive_log", StringBuilderCache.release(sb));
        }
        this.LIZ.putAll(map);
    }

    public final void LJ(Map<String, String> map) {
        if (map != null) {
            synchronized (this.LIZ) {
                for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    String str = map.get(key);
                    if (!map.containsKey(key) || str == null || str.isEmpty()) {
                        map.put(key, value);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public void filter(Map<String, String> map) {
        if (!C2359291HGy.LIZIZ() && !LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread exception, current thread: ");
            sb.append(ThreadMethodProxy.currentThread().toString());
            sb.append(", id: ");
            sb.append(ThreadMethodProxy.currentThread().getId());
            C1614170rzw.LIZ("ttlive_log", StringBuilderCache.release(sb));
        }
        if (C1816406xD.LIZ.getValue().booleanValue()) {
            LJ(map);
        } else {
            if (map == null) {
                return;
            }
            map.putAll(this.LIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void put(String str, String str2) {
        if (!C2359291HGy.LIZIZ() && !LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread exception, current thread: ");
            sb.append(ThreadMethodProxy.currentThread().toString());
            sb.append(", id: ");
            sb.append(ThreadMethodProxy.currentThread().getId());
            C1614170rzw.LIZ("ttlive_log", StringBuilderCache.release(sb));
        }
        this.LIZ.put(str, str2);
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public void filter(Map<String, String> map, T t2) {
        if (!C2359291HGy.LIZIZ() && !LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread exception, current thread: ");
            sb.append(ThreadMethodProxy.currentThread().toString());
            sb.append(", id: ");
            sb.append(ThreadMethodProxy.currentThread().getId());
            C1614170rzw.LIZ("ttlive_log", StringBuilderCache.release(sb));
        }
        if (C1816406xD.LIZ.getValue().booleanValue()) {
            LJ(map);
        } else {
            if (map == null) {
                return;
            }
            map.putAll(this.LIZ);
        }
    }
}
