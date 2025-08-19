package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1A4A, reason: invalid class name */
/* loaded from: classes41.dex */
public abstract class C1A4A<K, V, L> extends ReferenceQueue<K> implements Runnable, Iterable<Map.Entry<K, V>> {
    public CallbackRunnable _d_p;
    public final ConcurrentMap<C601902Gg<K>, V> a;

    public final String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        final Iterator<Map.Entry<C601902Gg<K>, V>> it = this.a.entrySet().iterator();
        return new Iterator<Map.Entry<K, V>>(this, it) { // from class: X.1A4B
            public final Iterator<Map.Entry<C601902Gg<K>, V>> a;
            public Map.Entry<C601902Gg<K>, V> b;
            public K c;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.c != null) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Iterator
            public final Object next() {
                final K k = this.c;
                if (k != null) {
                    try {
                        final Map.Entry<C601902Gg<K>, V> entry = this.b;
                        return new Map.Entry<K, V>(k, entry) { // from class: X.1A4C
                            public final K a;
                            public final Map.Entry<C601902Gg<K>, V> b;

                            @Override // java.util.Map.Entry
                            public final K getKey() {
                                return this.a;
                            }

                            @Override // java.util.Map.Entry
                            public final V getValue() {
                                return this.b.getValue();
                            }

                            @Override // java.util.Map.Entry
                            public final V setValue(V v) {
                                if (v != null) {
                                    return this.b.setValue(v);
                                }
                                throw null;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                this.a = k;
                                this.b = entry;
                            }
                        };
                    } finally {
                        LIZ();
                    }
                }
                throw new NoSuchElementException();
            }

            public final void LIZ() {
                while (this.a.hasNext()) {
                    Map.Entry<C601902Gg<K>, V> next = this.a.next();
                    this.b = next;
                    K k = next.getKey().get();
                    this.c = k;
                    if (k != null) {
                        return;
                    }
                }
                this.b = null;
                this.c = null;
            }

            {
                this.a = it;
                LIZ();
            }
        };
    }

    public void run() {
        while (!Thread.interrupted()) {
            try {
                this.a.remove(remove());
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ecg_engine.api.con5.in.shaded.AbstractWeakConcurrentMap", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                return;
            }
        }
    }

    public C1A4A(ConcurrentMap<C601902Gg<K>, V> concurrentMap) {
        this.a = concurrentMap;
    }
}
