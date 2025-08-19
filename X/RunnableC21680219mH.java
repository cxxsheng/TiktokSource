package X;

import Y.ARunnableS381S0100000_45;
import com.GlobalProxyLancet;
import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.19mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21680219mH implements InterfaceC21680119mG, Runnable {
    public CallbackRunnable _d_p;
    public final C21680919mO a;
    public final InterfaceC21679819mD b;
    public final PriorityCallback c;
    public final ScheduledExecutorService d;
    public final ScheduledFuture<?> e;

    @Override // X.InterfaceC21680119mG
    public final boolean LIZ(long j) {
        return false;
    }

    @Override // X.InterfaceC21680119mG
    public final int LIZJ() {
        return this.a.a.LIZJ;
    }

    @Override // X.InterfaceC21680119mG
    public final int LIZLLL() {
        return this.a.a.LIZ;
    }

    @Override // X.InterfaceC21680119mG
    public final void destroy() {
        this.e.cancel(false);
        this.d.shutdown();
    }

    @Override // X.InterfaceC21680119mG
    public final void flush() {
        this.a.f = 0L;
        this.d.submit(new ARunnableS381S0100000_45(this, 3));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RunnableGroup(");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZIZ("================ {} start run ===============", this);
        if (!this.c.isNetworkAvailable()) {
            this.b.LIZIZ("{} run with no network, now will skip...", this);
        } else {
            LIZIZ(new C21679319m8(new InterfaceC21678919m4<JSONObject>() { // from class: X.19mC
                @Override // X.InterfaceC21678919m4
                public final JSONObject load() {
                    boolean z;
                    String headerJson = this.LIZ.c.getHeaderJson();
                    if (headerJson != null) {
                        if (headerJson.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            try {
                                return new JSONObject(headerJson);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.app1.pri7.original.RunnableGroup$run$header$1", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                if (this.LIZ.c.isMonitorEnabled()) {
                                    this.LIZ.c.monitorError("priority parse header error", e.toString());
                                }
                                this.LIZ.b.LIZ("{} header parse error!", this);
                                return null;
                            }
                        }
                    }
                    this.LIZ.b.LIZIZ("{} run blocked by header is not ready!", this);
                    return null;
                }
            }), System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC21680119mG
    public final void LIZIZ(C21679319m8 header, long j) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.a.LIZIZ(header, j);
    }

    public RunnableC21680219mH(C21680919mO group, InterfaceC21679819mD logger, PriorityCallback callback) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = group;
        this.b = logger;
        this.c = callback;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this.d = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor.scheduleWithFixedDelay(this, 0L, RangesKt___RangesKt.coerceAtLeast(1L, group.a.LIZJ), TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureScheduleWithFixedDelay, "executors.scheduleWithFi…), TimeUnit.SECONDS\n    )");
        this.e = scheduledFutureScheduleWithFixedDelay;
    }
}
