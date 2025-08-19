package X;

import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.ModuleName;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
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
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC974870bMo implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final NearbyPageType b;
    public final List<C974920bMt> c;
    public final TriggerAction d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public Function0<Boolean> i;
    public final ScheduledExecutorService j;
    public final Map<ModuleName, AbstractC974960bMx> k;
    public volatile boolean l;

    public final void LIZ() {
        this.l = true;
        synchronized (this.c) {
            this.c.clear();
        }
    }

    public final void LIZJ() {
        synchronized (this.c) {
            if (!this.c.isEmpty()) {
                ThreadPoolHelper.getIOExecutor().execute(this);
            }
        }
    }

    public final void LIZIZ() {
        synchronized (this.c) {
            if (!this.c.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.c);
                this.c.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    final C974920bMt c974920bMt = (C974920bMt) it.next();
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bMz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZLLL(c974920bMt);
                        }
                    });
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
            boolean r0 = r6.l     // Catch: java.lang.Throwable -> L73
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
            boolean r0 = r6.LIZLLL(r2)     // Catch: java.lang.Throwable -> L73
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
            boolean r0 = r6.LIZLLL(r1)     // Catch: java.lang.Throwable -> L70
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
            java.lang.String r3 = "c.s.a.u.aw.bi.dia.pre1.nea106"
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
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC974870bMo.run():void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0bMn] */
    public final boolean LIZLLL(final C974920bMt c974920bMt) {
        if (this.l) {
            return false;
        }
        final ?? r2 = new Runnable() { // from class: X.0bMn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                if (this.a.l) {
                    return;
                }
                RunnableC974870bMo runnableC974870bMo = this.a;
                C974920bMt c974920bMt2 = c974920bMt;
                try {
                    AbstractC974960bMx abstractC974960bMx = runnableC974870bMo.k.get(c974920bMt2.LIZ);
                    objCreateFailure = null;
                    C973920bLH c973920bLH = null;
                    if (abstractC974960bMx != null) {
                        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("正在预加载第");
                        sb.append(c974920bMt2.LIZJ);
                        sb.append((char) 20010);
                        sb.append(c974920bMt2.LIZIZ);
                        NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
                        abstractC974960bMx.LIZJ(runnableC974870bMo.a, runnableC974870bMo.b, runnableC974870bMo.d, runnableC974870bMo.g, runnableC974870bMo.h);
                        InterfaceC973870bLC interfaceC973870bLCLIZIZ = abstractC974960bMx.LIZIZ(runnableC974870bMo.a, runnableC974870bMo.b, runnableC974870bMo.d, c974920bMt2.LIZIZ, c974920bMt2.LIZJ);
                        C974330bLw c974330bLw = new C974330bLw(runnableC974870bMo.a, runnableC974870bMo.b);
                        C974320bLv c974320bLv = new C974320bLv(c974920bMt2.LIZIZ);
                        if (interfaceC973870bLCLIZIZ != null) {
                            c973920bLH = new C973920bLH(interfaceC973870bLCLIZIZ, runnableC974870bMo.d);
                        }
                        NearbyC2LynxCardPreloadManager.LJIJ(c974330bLw, c974320bLv, c973920bLH);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.NearbyC2LynxCardPreloadManager$PreloadTask$scheduleIdleTask$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        };
        Function0<Boolean> function0 = this.i;
        if (function0 != null && !function0.invoke().booleanValue()) {
            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
            return false;
        }
        if (this.f) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0bMu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    final RunnableC974860bMn runnableC974860bMn = r2;
                    final RunnableC974870bMo runnableC974870bMo = this;
                    messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0bMr
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            ThreadPoolHelper.getIOExecutor().execute(runnableC974860bMn);
                            RunnableC974870bMo runnableC974870bMo2 = runnableC974870bMo;
                            if (!runnableC974870bMo2.l) {
                                synchronized (runnableC974870bMo2.c) {
                                    if (!runnableC974870bMo2.c.isEmpty()) {
                                        runnableC974870bMo2.j.schedule(runnableC974870bMo2, runnableC974870bMo2.e, TimeUnit.SECONDS);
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

    public /* synthetic */ RunnableC974870bMo(Context context, NearbyPageType nearbyPageType, List list, TriggerAction triggerAction) {
        this(context, nearbyPageType, list, triggerAction, 0L, false, false, false);
    }

    public RunnableC974870bMo(Context context, NearbyPageType nearbyPageType, List<C974920bMt> preloadInfos, TriggerAction triggerAction, long j, boolean z, boolean z2, boolean z3) {
        AbstractC974960bMx abstractC974960bMx;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(preloadInfos, "preloadInfos");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        this.a = context;
        this.b = nearbyPageType;
        this.c = preloadInfos;
        this.d = triggerAction;
        this.e = j;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.j = ThreadPoolHelper.getScheduledExecutor();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(ModuleName.DIAMOND, new AbstractC974960bMx() { // from class: X.0bND
            public Map<String, ? extends List<? extends NearbyC2CardData>> LIZLLL;

            @Override // X.AbstractC974960bMx
            public final void LIZ(Context context2, NearbyPageType nearbyPageType2, TriggerAction triggerAction2) {
                LinkedHashMap linkedHashMap;
                String schema;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(nearbyPageType2, "nearbyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                List listLJIILLIIL = NearbyC2LynxCardPreloadManager.LJIILLIIL(nearbyPageType2);
                if (listLJIILLIIL != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Object obj : listLJIILLIIL) {
                        NearbyC2DynamicCard nearbyC2DynamicCard = ((NearbyC2CardData) obj).getNearbyC2DynamicCard();
                        if (nearbyC2DynamicCard == null || (schema = nearbyC2DynamicCard.getSchema()) == null) {
                            schema = "";
                        }
                        Object arrayList = linkedHashMap.get(schema);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(schema, arrayList);
                        }
                        ((List) arrayList).add(obj);
                    }
                } else {
                    linkedHashMap = null;
                }
                this.LIZLLL = linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
            /* JADX WARN: Type inference failed for: r1v5, types: [com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard] */
            @Override // X.AbstractC974960bMx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC973870bLC LIZIZ(android.content.Context r9, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r10, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction r11, java.lang.String r12, int r13) {
                /*
                    Method dump skipped, instructions count: 266
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C975120bND.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction, java.lang.String, int):X.0bLC");
            }
        });
        ModuleName moduleName = ModuleName.FEEDS;
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
            abstractC974960bMx = new AbstractC974960bMx() { // from class: X.0bNA
                public final C977220bQb LIZLLL = null;
                public Map<String, ? extends List<? extends NearbyC2CardData>> LJ;

                @Override // X.AbstractC974960bMx
                public final void LIZ(Context context2, NearbyPageType nearbyPageType2, TriggerAction triggerAction2) throws NumberFormatException {
                    LinkedHashMap linkedHashMap;
                    List cardList;
                    String schema;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(nearbyPageType2, "nearbyPageType");
                    Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                    NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager2 = NearbyC2LynxCardPreloadManager.LIZ;
                    NearbyC2FeedData nearbyC2FeedDataLJIIZILJ = NearbyC2LynxCardPreloadManager.LJIIZILJ(nearbyPageType2);
                    if (nearbyC2FeedDataLJIIZILJ != null && (cardList = nearbyC2FeedDataLJIIZILJ.getCardList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : cardList) {
                            if (!Intrinsics.areEqual(((NearbyC2CardData) obj).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                                arrayList.add(obj);
                            }
                        }
                        linkedHashMap = new LinkedHashMap();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            NearbyC2DynamicCard nearbyC2DynamicCard = ((NearbyC2CardData) next).getNearbyC2DynamicCard();
                            if (nearbyC2DynamicCard == null || (schema = nearbyC2DynamicCard.getSchema()) == null) {
                                schema = "";
                            }
                            Object arrayList2 = linkedHashMap.get(schema);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                linkedHashMap.put(schema, arrayList2);
                            }
                            ((List) arrayList2).add(next);
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    this.LJ = linkedHashMap;
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
                @Override // X.AbstractC974960bMx
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.InterfaceC973870bLC LIZIZ(android.content.Context r21, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r22, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction r23, java.lang.String r24, int r25) {
                    /*
                        Method dump skipped, instructions count: 292
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C975090bNA.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction, java.lang.String, int):X.0bLC");
                }
            };
        } else {
            abstractC974960bMx = new AbstractC974960bMx() { // from class: X.0bNB
                public Map<String, ? extends List<? extends NearbyC2CardData>> LIZLLL;

                @Override // X.AbstractC974960bMx
                public final void LIZ(Context context2, NearbyPageType nearbyPageType2, TriggerAction triggerAction2) throws NumberFormatException {
                    LinkedHashMap linkedHashMap;
                    List cardList;
                    String schema;
                    List cardList2;
                    String schema2;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(nearbyPageType2, "nearbyPageType");
                    Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                    NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager2 = NearbyC2LynxCardPreloadManager.LIZ;
                    NearbyC2FeedData nearbyC2FeedDataLJIIZILJ = NearbyC2LynxCardPreloadManager.LJIIZILJ(nearbyPageType2);
                    if (nearbyC2FeedDataLJIIZILJ != null && (cardList2 = nearbyC2FeedDataLJIIZILJ.getCardList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : cardList2) {
                            if (!Intrinsics.areEqual(((NearbyC2CardData) obj).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                                arrayList.add(obj);
                            }
                        }
                        linkedHashMap = new LinkedHashMap();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            NearbyC2DynamicCard nearbyC2DynamicCard = ((NearbyC2CardData) next).getNearbyC2DynamicCard();
                            if (nearbyC2DynamicCard == null || (schema2 = nearbyC2DynamicCard.getSchema()) == null) {
                                schema2 = "";
                            }
                            Object arrayList2 = linkedHashMap.get(schema2);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                linkedHashMap.put(schema2, arrayList2);
                            }
                            ((List) arrayList2).add(next);
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    this.LIZLLL = linkedHashMap;
                    if (nearbyC2FeedDataLJIIZILJ != null && (cardList = nearbyC2FeedDataLJIIZILJ.getCardList()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : cardList) {
                            if (Intrinsics.areEqual(((NearbyC2CardData) obj2).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                                arrayList3.add(obj2);
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            NearbyC2DynamicCard nearbyC2DynamicCard2 = ((NearbyC2CardData) next2).getNearbyC2DynamicCard();
                            if (nearbyC2DynamicCard2 == null || (schema = nearbyC2DynamicCard2.getSchema()) == null) {
                                schema = "";
                            }
                            Object arrayList4 = linkedHashMap2.get(schema);
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                linkedHashMap2.put(schema, arrayList4);
                            }
                            ((List) arrayList4).add(next2);
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
                @Override // X.AbstractC974960bMx
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.InterfaceC973870bLC LIZIZ(android.content.Context r16, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r17, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction r18, java.lang.String r19, int r20) {
                    /*
                        Method dump skipped, instructions count: 271
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C975100bNB.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction, java.lang.String, int):X.0bLC");
                }
            };
        }
        pairArr[1] = TuplesKt.to(moduleName, abstractC974960bMx);
        this.k = MapsKt__MapsKt.mapOf(pairArr);
    }
}
