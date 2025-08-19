package X;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.ModuleName;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC974840bMl implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final NearbyPageType b;
    public final List<C974920bMt> c;
    public final TriggerAction d;
    public final long e;
    public final boolean f;
    public final Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> g;
    public final ScheduledExecutorService h;
    public final Map<ModuleName, AbstractC974960bMx> i;
    public volatile boolean j;

    public final void LIZ() {
        synchronized (this.c) {
            if (!this.c.isEmpty()) {
                C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ != null && c974760bMdLIZ.LJIJJLI() == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.c);
                    this.c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        final C974920bMt c974920bMt = (C974920bMt) it.next();
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bN0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZJ(c974920bMt);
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
            boolean r0 = r6.j     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L5
            return
        L5:
            X.0bMd r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp.LIZ()     // Catch: java.lang.Throwable -> L73
            r5 = 1
            r3 = 0
            if (r0 == 0) goto L44
            int r0 = r0.LJIJJ()     // Catch: java.lang.Throwable -> L73
            if (r0 != r5) goto L44
            java.util.List<X.0bMt> r4 = r6.c     // Catch: java.lang.Throwable -> L73
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L73
            java.util.List<X.0bMt> r0 = r6.c     // Catch: java.lang.Throwable -> L41
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L41
            r5 = r5 ^ r0
            r1 = 0
            if (r5 == 0) goto L2b
            java.util.List<X.0bMt> r0 = r6.c     // Catch: java.lang.Throwable -> L41
            java.lang.Object r2 = r0.remove(r3)     // Catch: java.lang.Throwable -> L41
            X.0bMt r2 = (X.C974920bMt) r2     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L2b
            goto L2c
        L2b:
            r2 = r1
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            if (r2 == 0) goto L6c
            boolean r0 = r6.LIZJ(r2)     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L6a
            java.util.List<X.0bMt> r1 = r6.c     // Catch: java.lang.Throwable -> L73
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L73
            java.util.List<X.0bMt> r0 = r6.c     // Catch: java.lang.Throwable -> L3e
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
            java.util.List<X.0bMt> r2 = r6.c     // Catch: java.lang.Throwable -> L73
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L73
            java.util.List<X.0bMt> r0 = r6.c     // Catch: java.lang.Throwable -> L70
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            r5 = r5 ^ r0
            if (r5 == 0) goto L65
            java.util.List<X.0bMt> r0 = r6.c     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = r0.remove(r3)     // Catch: java.lang.Throwable -> L70
            X.0bMt r1 = (X.C974920bMt) r1     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L65
            boolean r0 = r6.LIZJ(r1)     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L65
            java.util.List<X.0bMt> r0 = r6.c     // Catch: java.lang.Throwable -> L70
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
            java.lang.String r3 = "c.s.a.u.aw.bi.dia.pre1.pre116"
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
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC974840bMl.run():void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0bMm] */
    public final boolean LIZJ(final C974920bMt c974920bMt) {
        if (this.j) {
            return false;
        }
        final ?? r2 = new Runnable() { // from class: X.0bMm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                if (this.a.j) {
                    return;
                }
                RunnableC974840bMl runnableC974840bMl = this.a;
                C974920bMt c974920bMt2 = c974920bMt;
                try {
                    AbstractC974960bMx abstractC974960bMx = runnableC974840bMl.i.get(c974920bMt2.LIZ);
                    objCreateFailure = null;
                    C973920bLH c973920bLH = null;
                    if (abstractC974960bMx != null) {
                        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("正在预创建第");
                        sb.append(c974920bMt2.LIZJ);
                        sb.append((char) 20010);
                        sb.append(c974920bMt2.LIZIZ);
                        NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
                        abstractC974960bMx.LIZJ(runnableC974840bMl.a, runnableC974840bMl.b, runnableC974840bMl.d, false, false);
                        InterfaceC973870bLC interfaceC973870bLCLIZIZ = abstractC974960bMx.LIZIZ(runnableC974840bMl.a, runnableC974840bMl.b, runnableC974840bMl.d, c974920bMt2.LIZIZ, c974920bMt2.LIZJ);
                        C974330bLw c974330bLw = new C974330bLw(runnableC974840bMl.a, runnableC974840bMl.b);
                        C974320bLv c974320bLv = new C974320bLv(c974920bMt2.LIZIZ);
                        if (interfaceC973870bLCLIZIZ != null) {
                            c973920bLH = new C973920bLH(interfaceC973870bLCLIZIZ, runnableC974840bMl.d);
                        }
                        runnableC974840bMl.LIZIZ(c974330bLw, c974320bLv, c973920bLH);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.PreCreateTask$scheduleIdleTask$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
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
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0bMv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    final RunnableC974850bMm runnableC974850bMm = r2;
                    final RunnableC974840bMl runnableC974840bMl = this;
                    messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0bMs
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            ThreadPoolHelper.getIOExecutor().execute(runnableC974850bMm);
                            RunnableC974840bMl runnableC974840bMl2 = runnableC974840bMl;
                            if (!runnableC974840bMl2.j) {
                                synchronized (runnableC974840bMl2.c) {
                                    if (!runnableC974840bMl2.c.isEmpty()) {
                                        runnableC974840bMl2.h.schedule(runnableC974840bMl2, runnableC974840bMl2.e, TimeUnit.SECONDS);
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

    public final void LIZIZ(C974330bLw c974330bLw, C974320bLv c974320bLv, C973920bLH c973920bLH) {
        synchronized (this.g) {
            if (c973920bLH == null) {
                return;
            }
            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预创建产物放入缓存池，对应的页面类型为");
            sb.append(c974330bLw);
            sb.append(",key为");
            sb.append(c974320bLv);
            NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
            if (this.g.containsKey(c974330bLw)) {
                Map<C974320bLv, List<C973920bLH>> map = this.g.get(c974330bLw);
                if (map == null) {
                    this.g.put(c974330bLw, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c974320bLv, CollectionsKt__CollectionsKt.mutableListOf(c973920bLH))));
                } else {
                    List<C973920bLH> list = map.get(c974320bLv);
                    if (list == null) {
                        map.put(c974320bLv, CollectionsKt__CollectionsKt.mutableListOf(c973920bLH));
                    } else {
                        list.add(c973920bLH);
                    }
                }
            } else {
                this.g.put(c974330bLw, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c974320bLv, CollectionsKt__CollectionsKt.mutableListOf(c973920bLH))));
            }
        }
    }

    public RunnableC974840bMl(Context context, NearbyPageType nearbyPageType, List preloadInfos, TriggerAction triggerAction, Map preCreateCachePool) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(preloadInfos, "preloadInfos");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        Intrinsics.checkNotNullParameter(preCreateCachePool, "preCreateCachePool");
        this.a = context;
        this.b = nearbyPageType;
        this.c = preloadInfos;
        this.d = triggerAction;
        this.e = 0L;
        this.f = false;
        this.g = preCreateCachePool;
        this.h = ThreadPoolHelper.getScheduledExecutor();
        this.i = MapsKt__MapsKt.mapOf(TuplesKt.to(ModuleName.FEEDS, new AbstractC974960bMx() { // from class: X.0bMj
            @Override // X.AbstractC974960bMx
            public final InterfaceC973870bLC LIZIZ(Context context2, NearbyPageType neabyPageType, TriggerAction triggerAction2, String url, int i) {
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
                    return C1001120c39.LIZIZ(uri, strLIZIZ, context2, true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.saa10", "dopre", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }), TuplesKt.to(ModuleName.DIAMOND, new AbstractC974960bMx() { // from class: X.0bNE
            @Override // X.AbstractC974960bMx
            public final InterfaceC973870bLC LIZIZ(Context context2, NearbyPageType neabyPageType, TriggerAction triggerAction2, String url, int i) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(neabyPageType, "neabyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                Intrinsics.checkNotNullParameter(url, "url");
                try {
                    C989990blC c989990blCLIZ = C975150bNG.LIZ(AFLambdaS381S0000000_23.get$arr$(152));
                    C980170bVM c980170bVM = new C980170bVM(context2, url);
                    c980170bVM.LIZJ = neabyPageType;
                    return C1001140c3B.LIZ(context2, C993080bqB.LIZ(c989990blCLIZ, new C980180bVN(c980170bVM), false), true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.dia36", "dopre", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }));
    }
}
