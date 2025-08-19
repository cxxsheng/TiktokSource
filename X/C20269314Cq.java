package X;

import com.GlobalProxyLancet;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20269314Cq {
    public final ECVideoPlayer LIZ;
    public final ExecutorService LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public final LinkedList<AbstractRunnableC20270014Cx> LJ;
    public volatile AbstractRunnableC20270014Cx LJFF;
    public final Object LJI;
    public volatile AbstractRunnableC20270014Cx LJII;
    public volatile AbstractRunnableC20270014Cx LJIIIIZZ;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r7 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r7 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        r7.intValue();
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PlayerTaskExecutor");
        r1.append(hashCode());
        r1.append(" shrink begin from ");
        r1.append(r7);
        r1.append(" - ");
        r1.append(r8);
        r1.append(" queue: ");
        r1.append((java.lang.String) null);
        X.C20269114Co.LIZ(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r4 = r9.LJ.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "iterator(...)");
        r3 = kotlin.collections.CollectionsKt__IteratorsKt.withIndex(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        if (r3.hasNext() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
    
        r2 = (kotlin.collections.IndexedValue) r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
    
        if (r2.getIndex() < r7.intValue()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a2, code lost:
    
        if (r2.getIndex() >= r8) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        r4.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PlayerTaskExecutor");
        r1.append(hashCode());
        r1.append(" shrink end queue: ");
        r1.append((java.lang.String) null);
        X.C20269114Co.LIZ(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r9 = this;
            java.lang.Object r5 = r9.LJI
            monitor-enter(r5)
            java.util.LinkedList<X.14Cx> r0 = r9.LJ     // Catch: java.lang.Throwable -> Lc9
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lc9
            r1 = 2
            if (r0 < r1) goto Lc7
            java.util.LinkedList<X.14Cx> r0 = r9.LJ     // Catch: java.lang.Throwable -> Lc9
            java.lang.Object r4 = r0.peekLast()     // Catch: java.lang.Throwable -> Lc9
            X.14Cx r4 = (X.AbstractRunnableC20270014Cx) r4     // Catch: java.lang.Throwable -> Lc9
            if (r4 != 0) goto L18
            monitor-exit(r5)
            return
        L18:
            java.util.LinkedList<X.14Cx> r0 = r9.LJ     // Catch: java.lang.Throwable -> Lc9
            int r3 = r0.size()     // Catch: java.lang.Throwable -> Lc9
            int r3 = r3 - r1
            java.util.LinkedList<X.14Cx> r0 = r9.LJ     // Catch: java.lang.Throwable -> Lc9
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lc9
            int r8 = r0 + (-1)
        L27:
            r6 = 0
            if (r3 < 0) goto Lc7
            java.util.LinkedList<X.14Cx> r0 = r9.LJ     // Catch: java.lang.Throwable -> Lc9
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Lc9
            X.14Cx r0 = (X.AbstractRunnableC20270014Cx) r0     // Catch: java.lang.Throwable -> Lc9
            int r2 = r0.a     // Catch: java.lang.Throwable -> Lc9
            int r1 = r4.a     // Catch: java.lang.Throwable -> Lc9
            r0 = 4
            if (r1 == r0) goto L3b
            if (r2 == r0) goto Lc7
        L3b:
            if (r1 != r2) goto L3e
            goto L41
        L3e:
            int r3 = r3 + (-1)
            goto L27
        L41:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lc9
            if (r7 == 0) goto Lc7
            r7.intValue()     // Catch: java.lang.Throwable -> Lc9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = "PlayerTaskExecutor"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            int r0 = r9.hashCode()     // Catch: java.lang.Throwable -> Lc9
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = " shrink begin from "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            r1.append(r7)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = " - "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            r1.append(r8)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = " queue: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc9
            X.C20269114Co.LIZ(r0)     // Catch: java.lang.Throwable -> Lc9
            java.util.LinkedList<X.14Cx> r0 = r9.LJ     // Catch: java.lang.Throwable -> Lc9
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Throwable -> Lc9
            java.util.Iterator r3 = kotlin.collections.CollectionsKt.withIndex(r4)     // Catch: java.lang.Throwable -> Lc9
        L88:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto La8
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> Lc9
            kotlin.collections.IndexedValue r2 = (kotlin.collections.IndexedValue) r2     // Catch: java.lang.Throwable -> Lc9
            int r1 = r2.getIndex()     // Catch: java.lang.Throwable -> Lc9
            int r0 = r7.intValue()     // Catch: java.lang.Throwable -> Lc9
            if (r1 < r0) goto L88
            int r0 = r2.getIndex()     // Catch: java.lang.Throwable -> Lc9
            if (r0 >= r8) goto L88
            r4.remove()     // Catch: java.lang.Throwable -> Lc9
            goto L88
        La8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = "PlayerTaskExecutor"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            int r0 = r9.hashCode()     // Catch: java.lang.Throwable -> Lc9
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = " shrink end queue: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc9
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc9
            X.C20269114Co.LIZ(r0)     // Catch: java.lang.Throwable -> Lc9
        Lc7:
            monitor-exit(r5)
            return
        Lc9:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20269314Cq.LJ():void");
    }

    public C20269314Cq(ECVideoPlayer ecVideoPlayer) {
        Intrinsics.checkNotNullParameter(ecVideoPlayer, "ecVideoPlayer");
        this.LIZ = ecVideoPlayer;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.LJ = new LinkedList<>();
        this.LJI = new Object();
        this.LJIIIIZZ = new C20270114Cy(-1);
    }

    public final void LIZ(AbstractRunnableC20270014Cx abstractRunnableC20270014Cx) {
        synchronized (this.LJI) {
            Iterator<AbstractRunnableC20270014Cx> it = this.LJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerTaskExecutor");
            sb.append(hashCode());
            sb.append(" addErrorTask begin queue: ");
            sb.append((String) null);
            C20269114Co.LIZ(StringBuilderCache.release(sb));
            while (it.hasNext()) {
                AbstractRunnableC20270014Cx next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                int i = next.a;
                if (i == 4 || i == 0) {
                    break;
                } else {
                    it.remove();
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlayerTaskExecutor");
            sb2.append(hashCode());
            sb2.append(" addErrorTask end queue: ");
            sb2.append((String) null);
            C20269114Co.LIZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PlayerTaskExecutor");
            sb3.append(hashCode());
            sb3.append(" enqueue to first ");
            sb3.append(abstractRunnableC20270014Cx.LIZJ());
            C20269114Co.LIZ(StringBuilderCache.release(sb3));
            this.LJ.addFirst(abstractRunnableC20270014Cx);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ac, code lost:
    
        if (r7 == 4) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.AbstractRunnableC20270014Cx r12) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20269314Cq.LIZIZ(X.14Cx):boolean");
    }

    public final void LIZJ(AbstractRunnableC20270014Cx playerTask) {
        Intrinsics.checkNotNullParameter(playerTask, "playerTask");
        synchronized (this.LJI) {
            if (this.LIZLLL) {
                return;
            }
            playerTask.b = this;
            int i = playerTask.a;
            if (i == 3) {
                this.LIZLLL = true;
                this.LJ.clear();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayerTaskExecutor");
                sb.append(hashCode());
                sb.append(" clear all task enqueue ");
                sb.append(playerTask.LIZJ());
                C20269114Co.LIZ(StringBuilderCache.release(sb));
                this.LJ.add(playerTask);
            } else if (i == 10) {
                this.LJFF = playerTask;
            } else if (i == 6) {
                LIZ(playerTask);
            } else if (LIZIZ(playerTask)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PlayerTaskExecutor");
                sb2.append(hashCode());
                sb2.append(" enqueue ");
                sb2.append(playerTask.LIZJ());
                C20269114Co.LIZ(StringBuilderCache.release(sb2));
                this.LJ.add(playerTask);
                LJ();
            }
            if (!this.LIZJ) {
                this.LIZJ = true;
                LIZLLL(null);
            }
        }
    }

    public final void LIZLLL(AbstractRunnableC20270014Cx abstractRunnableC20270014Cx) {
        boolean z;
        synchronized (this.LJI) {
            if (abstractRunnableC20270014Cx != null) {
                if (abstractRunnableC20270014Cx.a != 10) {
                    this.LJIIIIZZ = abstractRunnableC20270014Cx;
                }
            }
            if (abstractRunnableC20270014Cx == null || abstractRunnableC20270014Cx.a != 3) {
                z = false;
            } else {
                z = true;
            }
            String strLIZJ = null;
            if (z) {
                this.LIZIZ.shutdown();
                this.LJII = null;
                this.LIZJ = false;
                return;
            }
            if (this.LJFF != null && this.LIZ.h.LIZLLL != 7) {
                AbstractRunnableC20270014Cx abstractRunnableC20270014Cx2 = this.LJFF;
                this.LJFF = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayerTaskExecutor");
                sb.append(hashCode());
                sb.append(" execute priority ");
                if (abstractRunnableC20270014Cx2 != null) {
                    strLIZJ = abstractRunnableC20270014Cx2.LIZJ();
                }
                sb.append(strLIZJ);
                C20269114Co.LIZ(StringBuilderCache.release(sb));
                this.LIZIZ.execute(abstractRunnableC20270014Cx2);
            } else {
                AbstractRunnableC20270014Cx abstractRunnableC20270014CxPeekFirst = this.LJ.peekFirst();
                if (abstractRunnableC20270014CxPeekFirst == null || abstractRunnableC20270014CxPeekFirst.a != 0 || this.LIZ.d) {
                    AbstractRunnableC20270014Cx abstractRunnableC20270014CxPollFirst = this.LJ.pollFirst();
                    if (abstractRunnableC20270014CxPollFirst != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PlayerTaskExecutor");
                        sb2.append(hashCode());
                        sb2.append(" execute next ");
                        sb2.append(abstractRunnableC20270014CxPollFirst.LIZJ());
                        C20269114Co.LIZ(StringBuilderCache.release(sb2));
                        this.LJII = abstractRunnableC20270014CxPollFirst;
                        this.LIZIZ.execute(abstractRunnableC20270014CxPollFirst);
                    }
                }
                this.LJII = null;
                this.LIZJ = false;
            }
        }
    }
}
