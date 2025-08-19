package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.util.Queue;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H6A, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6A implements InterfaceC2356081H4p {
    public static final int c;
    public final Queue<Object> a;
    public volatile Object b;

    public final synchronized void LIZLLL() {
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        synchronized (this) {
        }
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    public C1H6A() {
        this.a = new C1634330sWS(c);
    }

    public final Object LIZIZ() {
        synchronized (this) {
            Queue<Object> queue = this.a;
            if (queue == null) {
                return null;
            }
            Object objPeek = queue.peek();
            Object obj = this.b;
            if (objPeek == null && obj != null && queue.peek() == null) {
                objPeek = obj;
            }
            return objPeek;
        }
    }

    public final Object LIZJ() {
        synchronized (this) {
            Queue<Object> queue = this.a;
            if (queue == null) {
                return null;
            }
            Object objPoll = queue.poll();
            Object obj = this.b;
            if (objPoll == null && obj != null && queue.peek() == null) {
                this.b = null;
                objPoll = obj;
            }
            return objPoll;
        }
    }

    static {
        int i;
        if (C1292110jcU.LIZIZ) {
            i = 16;
        } else {
            i = 128;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                i = Integer.parseInt(property);
            } catch (NumberFormatException e) {
                PrintStream printStream = System.err;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to set 'rx.buffer.size' with value ");
                sb.append(property);
                sb.append(" => ");
                sb.append(e.getMessage());
                printStream.println(StringBuilderCache.release(sb));
            }
        }
        c = i;
    }

    public final void LIZ(Object obj) {
        boolean z;
        boolean z2;
        synchronized (this) {
            Queue<Object> queue = this.a;
            z = true;
            z2 = false;
            if (queue != null) {
                if (obj == null) {
                    obj = NotificationLite.LIZIZ;
                }
                z2 = !queue.offer(obj);
                z = false;
            }
        }
        if (!z) {
            if (!z2) {
                return;
            } else {
                throw new MissingBackpressureException();
            }
        }
        throw new IllegalStateException("This instance has been unsubscribed and the queue is no longer usable.");
    }

    public C1H6A(boolean z, final int i) {
        Queue<Object> c1hb3;
        if (z) {
            c1hb3 = new C1HBH<E>(i) { // from class: X.1HB4
                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean isEmpty() {
                    return true;
                }

                @Override // java.util.Queue
                public final E peek() {
                    return null;
                }

                @Override // java.util.Queue, X.C1HBI
                public final E poll() {
                    return null;
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final int size() {
                    return (int) 0;
                }

                @Override // java.util.Queue
                public final boolean offer(E e) {
                    if (e != null) {
                        E[] eArr = this.b;
                        long j = this.a;
                        long jLIZ = LIZ();
                        if (C1HB2.LIZLLL(eArr, jLIZ) != null) {
                            if (0 > j) {
                                return false;
                            }
                            while (C1HB2.LIZLLL(eArr, jLIZ) != null) {
                            }
                        }
                        C1HB2.LJI(eArr, jLIZ, e);
                        LJII();
                        return true;
                    }
                    throw new NullPointerException("Null is not a valid element");
                }
            };
        } else {
            c1hb3 = new C1HB3<>(i);
        }
        this.a = c1hb3;
    }
}
