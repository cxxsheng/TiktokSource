package X;

/* renamed from: X.1GGV, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1GGV<K, V> {
    long getAccessTime();

    int getHash();

    K getKey();

    C1GGV<K, V> getNext();

    C1GGV<K, V> getNextInAccessQueue();

    C1GGV<K, V> getNextInWriteQueue();

    C1GGV<K, V> getPreviousInAccessQueue();

    C1GGV<K, V> getPreviousInWriteQueue();

    C1GG8<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(C1GGV<K, V> c1ggv);

    void setNextInWriteQueue(C1GGV<K, V> c1ggv);

    void setPreviousInAccessQueue(C1GGV<K, V> c1ggv);

    void setPreviousInWriteQueue(C1GGV<K, V> c1ggv);

    void setValueReference(C1GG8<K, V> c1gg8);

    void setWriteTime(long j);
}
