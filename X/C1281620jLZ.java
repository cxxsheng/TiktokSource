package X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: Add missing generic type declarations: [E] */
/* renamed from: X.0jLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281620jLZ<E> implements Iterator<E> {
    public final Object[] a;
    public int b;
    public int c = -1;
    public final /* synthetic */ BlockingQueueC1281610jLY d;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        Object[] objArr = this.a;
        if (i < objArr.length) {
            this.c = i;
            this.b = i + 1;
            return objArr[i];
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        r1.remove();
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void remove() {
        /*
            r4 = this;
            int r2 = r4.c
            if (r2 < 0) goto L30
            X.0jLY r1 = r4.d
            java.lang.Object[] r0 = r4.a
            r3 = r0[r2]
            java.util.concurrent.locks.ReentrantLock r2 = r1.a
            r2.lock()
            java.util.PriorityQueue<E extends java.util.concurrent.Delayed> r0 = r1.b     // Catch: java.lang.Throwable -> L2b
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L2b
        L15:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L24
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L2b
            if (r3 != r0) goto L15
            r1.remove()     // Catch: java.lang.Throwable -> L2b
        L24:
            r2.unlock()
            r0 = -1
            r4.c = r0
            return
        L2b:
            r0 = move-exception
            r2.unlock()
            throw r0
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1281620jLZ.remove():void");
    }

    public C1281620jLZ(BlockingQueueC1281610jLY blockingQueueC1281610jLY, Object[] objArr) {
        this.d = blockingQueueC1281610jLY;
        this.a = objArr;
    }
}
