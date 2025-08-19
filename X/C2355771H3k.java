package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;

/* renamed from: X.1H3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355771H3k {
    public static long LIZ(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static boolean LJII(long j) {
        if (j >= 0) {
            if (j != 0) {
                return true;
            }
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static long LIZIZ(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, LIZ(j2, j)));
        return j2;
    }

    public static long LIZJ(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) != 0 && j2 != 0 && j3 / j2 != j) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static long LJI(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("More produced than requested: ");
                sb.append(j3);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static <T, R> void LIZLLL(AtomicLong atomicLong, Queue<T> queue, Subscriber<? super R> subscriber, InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ) {
        long j;
        do {
            j = atomicLong.get();
            if ((j & Long.MIN_VALUE) != 0) {
                return;
            }
        } while (!atomicLong.compareAndSet(j, Long.MIN_VALUE | j));
        if (j != 0) {
            LJ(atomicLong, queue, subscriber, interfaceC2214731BfQ);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        r8 = r10.addAndGet(-(r2 & Long.MAX_VALUE));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T, R> void LJ(java.util.concurrent.atomic.AtomicLong r10, java.util.Queue<T> r11, rx.Subscriber<? super R> r12, X.InterfaceC2214731BfQ<? super T, ? extends R> r13) {
        /*
            long r8 = r10.get()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L29
        Ld:
            boolean r0 = r12.isUnsubscribed()
            if (r0 == 0) goto L14
            return
        L14:
            r0 = r11
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r0 = r0.poll()
            if (r0 != 0) goto L21
            r12.onCompleted()
            return
        L21:
            java.lang.Object r0 = r13.call(r0)
            r12.onNext(r0)
            goto Ld
        L29:
            r4 = -9223372036854775808
            r2 = -9223372036854775808
        L2d:
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 == 0) goto L50
            boolean r0 = r12.isUnsubscribed()
            if (r0 == 0) goto L38
            return
        L38:
            r0 = r11
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r0 = r0.poll()
            if (r0 != 0) goto L45
            r12.onCompleted()
            return
        L45:
            java.lang.Object r0 = r13.call(r0)
            r12.onNext(r0)
            r0 = 1
            long r2 = r2 + r0
            goto L2d
        L50:
            boolean r0 = r12.isUnsubscribed()
            if (r0 == 0) goto L57
            return
        L57:
            r0 = r11
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L64
            r12.onCompleted()
            return
        L64:
            long r8 = r10.get()
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 != 0) goto L2d
            long r2 = r2 & r6
            long r0 = -r2
            long r8 = r10.addAndGet(r0)
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 != 0) goto L29
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2355771H3k.LJ(java.util.concurrent.atomic.AtomicLong, java.util.Queue, rx.Subscriber, X.1BfQ):void");
    }

    public static <T, R> boolean LJFF(AtomicLong atomicLong, long j, Queue<T> queue, Subscriber<? super R> subscriber, InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ) {
        long j2;
        long j3;
        if (j >= 0) {
            if (j == 0) {
                if ((atomicLong.get() & Long.MIN_VALUE) == 0) {
                    return true;
                }
                return false;
            }
            do {
                j2 = atomicLong.get();
                j3 = j2 & Long.MIN_VALUE;
            } while (!atomicLong.compareAndSet(j2, LIZ(Long.MAX_VALUE & j2, j) | j3));
            if (j2 == Long.MIN_VALUE) {
                LJ(atomicLong, queue, subscriber, interfaceC2214731BfQ);
                return false;
            }
            if (j3 == 0) {
                return true;
            }
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
