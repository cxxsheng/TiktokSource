package X;

/* renamed from: X.1GH7, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1GH7<K, V> {
    long getAccessTime();

    int getHash();

    K getKey();

    C1GH7<K, V> getNext();

    C1GH7<K, V> getNextInAccessQueue();

    C1GH7<K, V> getNextInWriteQueue();

    C1GH7<K, V> getPreviousInAccessQueue();

    C1GH7<K, V> getPreviousInWriteQueue();

    C1GH4<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(C1GH7<K, V> c1gh7);

    void setNextInWriteQueue(C1GH7<K, V> c1gh7);

    void setPreviousInAccessQueue(C1GH7<K, V> c1gh7);

    void setPreviousInWriteQueue(C1GH7<K, V> c1gh7);

    void setValueReference(C1GH4<K, V> c1gh4);

    void setWriteTime(long j);
}
