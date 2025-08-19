package X;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateCachePool;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC974660bMT implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final NearbyPageType b;
    public final List<C974600bMN> c;
    public final TriggerAction d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final PrecreateCachePool h;
    public final ScheduledExecutorService i;
    public final Map<ModuleName, AbstractC974710bMY> j;
    public volatile boolean k;

    public final void LIZ() {
        int iIntValue;
        this.k = true;
        synchronized (this.c) {
            for (C974600bMN c974600bMN : this.c) {
                PrecreateCachePool precreateCachePool = this.h;
                String url = c974600bMN.LIZIZ;
                precreateCachePool.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                precreateCachePool.LIZIZ.put(url, Boolean.FALSE);
                Map<String, Integer> map = precreateCachePool.LIZLLL;
                Integer num = (Integer) ((LinkedHashMap) map).get(url);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 1;
                }
                map.put(url, Integer.valueOf(iIntValue - 1));
            }
            this.c.clear();
        }
    }

    public final void LIZIZ() {
        synchronized (this.c) {
            if (!this.c.isEmpty()) {
                C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ != null && c974760bMdLIZ.LJIJJLI() == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.c);
                    this.c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        final C974600bMN c974600bMN = (C974600bMN) it.next();
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bMb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZJ(c974600bMN);
                            }
                        });
                    }
                } else {
                    ThreadPoolHelper.getIOExecutor().execute(this);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            boolean r0 = r6.k     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L5
            return
        L5:
            X.0bMd r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp.LIZ()     // Catch: java.lang.Throwable -> L73
            r5 = 1
            r3 = 0
            if (r0 == 0) goto L44
            int r0 = r0.LJIJJ()     // Catch: java.lang.Throwable -> L73
            if (r0 != r5) goto L44
            java.util.List<X.0bMN> r4 = r6.c     // Catch: java.lang.Throwable -> L73
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L73
            java.util.List<X.0bMN> r0 = r6.c     // Catch: java.lang.Throwable -> L41
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L41
            r5 = r5 ^ r0
            r1 = 0
            if (r5 == 0) goto L2b
            java.util.List<X.0bMN> r0 = r6.c     // Catch: java.lang.Throwable -> L41
            java.lang.Object r2 = r0.remove(r3)     // Catch: java.lang.Throwable -> L41
            X.0bMN r2 = (X.C974600bMN) r2     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L2b
            goto L2c
        L2b:
            r2 = r1
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            if (r2 == 0) goto L6c
            boolean r0 = r6.LIZJ(r2)     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L6a
            java.util.List<X.0bMN> r1 = r6.c     // Catch: java.lang.Throwable -> L73
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L73
            java.util.List<X.0bMN> r0 = r6.c     // Catch: java.lang.Throwable -> L3e
            r0.add(r3, r2)     // Catch: java.lang.Throwable -> L3e
            goto L69
        L3e:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L73
            throw r0     // Catch: java.lang.Throwable -> L73
        L41:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            throw r0     // Catch: java.lang.Throwable -> L73
        L44:
            java.util.List<X.0bMN> r2 = r6.c     // Catch: java.lang.Throwable -> L73
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L73
            java.util.List<X.0bMN> r0 = r6.c     // Catch: java.lang.Throwable -> L70
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            r5 = r5 ^ r0
            if (r5 == 0) goto L65
            java.util.List<X.0bMN> r0 = r6.c     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = r0.remove(r3)     // Catch: java.lang.Throwable -> L70
            X.0bMN r1 = (X.C974600bMN) r1     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L65
            boolean r0 = r6.LIZJ(r1)     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L65
            java.util.List<X.0bMN> r0 = r6.c     // Catch: java.lang.Throwable -> L70
            r0.add(r3, r1)     // Catch: java.lang.Throwable -> L70
        L65:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L73
            goto L6c
        L69:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L73
        L6a:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L73
        L6c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L73
            goto L86
        L70:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
            throw r0     // Catch: java.lang.Throwable -> L73
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.bas2.pre1.pre49.pre116"
            java.lang.String r2 = "ru"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L86:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L8f
            com.bytedance.crash.Ensure.ensureNotReachHere(r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC974660bMT.run():void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0bMS] */
    public final boolean LIZJ(final C974600bMN c974600bMN) {
        if (this.k) {
            return false;
        }
        final ?? r2 = new Runnable() { // from class: X.0bMS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                if (this.a.k) {
                    return;
                }
                RunnableC974660bMT runnableC974660bMT = this.a;
                C974600bMN c974600bMN2 = c974600bMN;
                try {
                    AbstractC974710bMY abstractC974710bMY = runnableC974660bMT.j.get(c974600bMN2.LIZ);
                    objCreateFailure = null;
                    C974270bLq c974270bLq = null;
                    if (abstractC974710bMY != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("正在预创建第");
                        sb.append(c974600bMN2.LIZJ);
                        sb.append((char) 20010);
                        sb.append(c974600bMN2.LIZIZ);
                        UtilsKt.LJFF(StringBuilderCache.release(sb));
                        abstractC974710bMY.LIZIZ(runnableC974660bMT.a, runnableC974660bMT.b, runnableC974660bMT.d, runnableC974660bMT.g);
                        C1001150c3C c1001150c3CLIZ = abstractC974710bMY.LIZ(runnableC974660bMT.a, runnableC974660bMT.b, runnableC974660bMT.d, c974600bMN2.LIZIZ);
                        PrecreateCachePool precreateCachePool = runnableC974660bMT.h;
                        C974280bLr c974280bLr = new C974280bLr(runnableC974660bMT.a, runnableC974660bMT.b);
                        C974310bLu c974310bLu = new C974310bLu(c974600bMN2.LIZIZ);
                        if (c1001150c3CLIZ != null) {
                            c974270bLq = new C974270bLq(c1001150c3CLIZ, runnableC974660bMT.d);
                        }
                        precreateCachePool.LIZJ(c974280bLr, c974310bLu, c974270bLq);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.pre49.PreCreateTask$scheduleIdleTask$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        };
        if (this.f) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0bMW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    final RunnableC974650bMS runnableC974650bMS = r2;
                    final RunnableC974660bMT runnableC974660bMT = this;
                    messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0bMU
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            ThreadPoolHelper.getIOExecutor().execute(runnableC974650bMS);
                            RunnableC974660bMT runnableC974660bMT2 = runnableC974660bMT;
                            if (!runnableC974660bMT2.k) {
                                synchronized (runnableC974660bMT2.c) {
                                    if (!runnableC974660bMT2.c.isEmpty()) {
                                        runnableC974660bMT2.i.schedule(runnableC974660bMT2, runnableC974660bMT2.e, TimeUnit.SECONDS);
                                    }
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                }
            });
            return true;
        }
        r2.run();
        run();
        return true;
    }

    public /* synthetic */ RunnableC974660bMT(Context context, NearbyPageType nearbyPageType, List list, TriggerAction triggerAction, PrecreateCachePool precreateCachePool) {
        this(context, nearbyPageType, list, triggerAction, 0L, false, true, precreateCachePool);
    }

    public RunnableC974660bMT(Context context, NearbyPageType nearbyPageType, List<C974600bMN> preloadInfos, TriggerAction triggerAction, long j, boolean z, boolean z2, PrecreateCachePool preCreateCachePool) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(preloadInfos, "preloadInfos");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        Intrinsics.checkNotNullParameter(preCreateCachePool, "preCreateCachePool");
        this.a = context;
        this.b = nearbyPageType;
        this.c = preloadInfos;
        this.d = triggerAction;
        this.e = j;
        this.f = z;
        this.g = z2;
        this.h = preCreateCachePool;
        this.i = ThreadPoolHelper.getScheduledExecutor();
        this.j = MapsKt__MapsKt.mapOf(TuplesKt.to(ModuleName.FEEDS, new AbstractC974710bMY() { // from class: X.0bMZ
            @Override // X.AbstractC974710bMY
            public final C1001150c3C LIZ(Context context2, NearbyPageType neabyPageType, TriggerAction triggerAction2, String url) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(neabyPageType, "neabyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                Intrinsics.checkNotNullParameter(url, "url");
                try {
                    GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
                    String strLIZIZ = GuessLikePerfManager.LIZIZ();
                    if (strLIZIZ == null) {
                        return null;
                    }
                    Uri uri = Uri.parse(url);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    return C1001120c39.LIZIZ(uri, strLIZIZ, context2, this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.pre49.saa10", "doPrecreate", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }), TuplesKt.to(ModuleName.DIAMOND, new AbstractC974710bMY() { // from class: X.0bNF
            @Override // X.AbstractC974710bMY
            public final C1001150c3C LIZ(Context context2, NearbyPageType neabyPageType, TriggerAction triggerAction2, String url) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(neabyPageType, "neabyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                Intrinsics.checkNotNullParameter(url, "url");
                try {
                    C989990blC c989990blCLIZ = C975150bNG.LIZ(AFLambdaS381S0000000_23.get$arr$(33));
                    C980170bVM c980170bVM = new C980170bVM(context2, url);
                    c980170bVM.LIZJ = neabyPageType;
                    return C1001140c3B.LIZ(context2, C993080bqB.LIZ(c989990blCLIZ, new C980180bVN(c980170bVM), false), this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.pre49.dia36", "doPrecreate", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }));
        synchronized (preloadInfos) {
            for (C974600bMN c974600bMN : preloadInfos) {
                PrecreateCachePool precreateCachePool = C974340bLx.LJ;
                String url = c974600bMN.LIZIZ;
                precreateCachePool.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                precreateCachePool.LIZIZ.put(url, Boolean.FALSE);
                Map<String, Integer> map = precreateCachePool.LIZLLL;
                Integer num = (Integer) ((LinkedHashMap) map).get(url);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                map.put(url, Integer.valueOf(iIntValue + 1));
            }
        }
    }
}
