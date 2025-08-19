package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I4T, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I4T {
    public final List<Object> LIZ;
    public final List<Object> LIZIZ;
    public C1I4V LIZJ;
    public C1I4V LIZLLL;
    public C1I4V LJ;
    public final String LJFF;
    public final WaveNode[] LJI;

    public final WaveNet LIZ() {
        Executor executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        Executor executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        String str = this.LJFF;
        WaveNode[] waveNodeArr = this.LJI;
        WaveNet waveNet = new WaveNet(str, (WaveNode[]) Arrays.copyOf(waveNodeArr, waveNodeArr.length));
        ((ArrayList) waveNet.LJ).addAll(this.LIZ);
        ((ArrayList) waveNet.LJFF).addAll(this.LIZIZ);
        C1I4V c1i4v = this.LIZJ;
        C1I4W c1i4w = C1I4W.LIZ;
        Executor executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool2 = null;
        if (Intrinsics.areEqual(c1i4v, c1i4w)) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0GxF
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wave-schedule");
                    sb.append(UUID.randomUUID().toString());
                    ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                    return transmitThread;
                }
            });
        } else if (Intrinsics.areEqual(c1i4v, new C1I4V() { // from class: X.1I4X
        })) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = null;
        } else if (c1i4v instanceof C1I4U) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = ((C1I4U) c1i4v).LIZ;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        waveNet.LIZIZ = executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        C1I4V c1i4v2 = this.LIZLLL;
        if (Intrinsics.areEqual(c1i4v2, c1i4w)) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new ThreadFactory() { // from class: X.0GxG
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wave-task");
                    sb.append(UUID.randomUUID().toString());
                    ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                    return transmitThread;
                }
            });
        } else if (Intrinsics.areEqual(c1i4v2, new C1I4V() { // from class: X.1I4X
        })) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = null;
        } else if (c1i4v2 instanceof C1I4U) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = ((C1I4U) c1i4v2).LIZ;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        waveNet.LIZJ = executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        C1I4V c1i4v3 = this.LJ;
        if (Intrinsics.areEqual(c1i4v3, c1i4w)) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0GxH
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wave-event");
                    sb.append(UUID.randomUUID().toString());
                    ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                    return transmitThread;
                }
            });
        } else if (!Intrinsics.areEqual(c1i4v3, new C1I4V() { // from class: X.1I4X
        })) {
            if (c1i4v3 instanceof C1I4U) {
                executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool2 = ((C1I4U) c1i4v3).LIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        waveNet.LIZLLL = executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool2;
        return waveNet;
    }

    public final void LIZIZ(C1I4U c1i4u) {
        Intrinsics.checkNotNullParameter(c1i4u, "<set-?>");
        this.LJ = c1i4u;
    }

    public final void LIZJ(C1I4U c1i4u) {
        Intrinsics.checkNotNullParameter(c1i4u, "<set-?>");
        this.LIZJ = c1i4u;
    }

    public final void LIZLLL(C1I4U c1i4u) {
        Intrinsics.checkNotNullParameter(c1i4u, "<set-?>");
        this.LIZLLL = c1i4u;
    }

    public C1I4T(String tag, WaveNode... startNodes) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(startNodes, "startNodes");
        this.LJFF = tag;
        this.LJI = startNodes;
        this.LIZ = new ArrayList();
        this.LIZIZ = new ArrayList();
        C1I4W c1i4w = C1I4W.LIZ;
        this.LIZJ = c1i4w;
        this.LIZLLL = c1i4w;
        this.LJ = c1i4w;
    }
}
