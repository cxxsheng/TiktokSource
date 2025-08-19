package X;

import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0hjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219810hjs<K, V> {
    public final ConcurrentHashMap<K, C0ZHM<V>> LIZ;

    public C1219810hjs() {
        new PthreadTimer("/TimeoutCache");
        this.LIZ = new ConcurrentHashMap<>();
    }
}
