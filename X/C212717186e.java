package X;

import com.bytedance.android.gamecp.base.cache.LruCache;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.186e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212717186e<K, V> extends LruCache<K, V> {
    public static final String LIZIZ = C212717186e.class.getSimpleName();
    public final ConcurrentMap<K, AbstractC1633080sUR<V>> LIZ;

    public C212717186e() {
        super(8);
        this.LIZ = new ConcurrentHashMap(8);
    }

    public final synchronized Observable<V> LJ(K k) {
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe : ");
        sb.append(k.toString());
        GameCPLogger.LIZJ(str, StringBuilderCache.release(sb));
        ((ConcurrentHashMap) this.LIZ).putIfAbsent(k, PublishSubject.create());
        return (Observable) ((ConcurrentHashMap) this.LIZ).get(k);
    }
}
