package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;

/* renamed from: X.0zBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1890660zBt<K, V> {
    public int clientCount;
    public boolean isOrphan;
    public final K key;
    public final InterfaceC1889430z9u<K> observer;
    public final CloseableReference<V> valueRef;

    public C1890660zBt(K k, CloseableReference<V> closeableReference, InterfaceC1889430z9u<K> interfaceC1889430z9u) {
        Preconditions.checkNotNull(k);
        this.key = k;
        CloseableReference<V> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReference);
        Preconditions.checkNotNull(closeableReferenceCloneOrNull);
        this.valueRef = closeableReferenceCloneOrNull;
        this.clientCount = 0;
        this.isOrphan = false;
        this.observer = interfaceC1889430z9u;
    }
}
