package X;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadedCachePool;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bMQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC974630bMQ implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final NearbyPageType b;
    public final List<C974600bMN> c;
    public final TriggerAction d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final PreloadedCachePool i;
    public final ScheduledExecutorService j;
    public final Map<ModuleName, AbstractC974730bMa> k;
    public volatile boolean l;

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
                    final C974600bMN c974600bMN = (C974600bMN) it.next();
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bMc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZLLL(c974600bMN);
                        }
                    });
                }
            }
        }
    }

    public final void LIZ() {
        int iIntValue;
        this.l = true;
        synchronized (this.c) {
            for (C974600bMN c974600bMN : this.c) {
                PreloadedCachePool preloadedCachePool = this.i;
                String url = c974600bMN.LIZIZ;
                preloadedCachePool.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                preloadedCachePool.LIZ.put(url, Boolean.FALSE);
                Map<String, Integer> map = preloadedCachePool.LIZLLL;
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            boolean r0 = r5.l     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L5
            return
        L5:
            java.util.List<X.0bMN> r4 = r5.c     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L3f
            java.util.List<X.0bMN> r0 = r5.c     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L3c
            r0 = r0 ^ 1
            r3 = 0
            r1 = 0
            if (r0 == 0) goto L1f
            java.util.List<X.0bMN> r0 = r5.c     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r0.remove(r3)     // Catch: java.lang.Throwable -> L3c
            X.0bMN r2 = (X.C974600bMN) r2     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L1f
            goto L20
        L1f:
            r2 = r1
        L20:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L38
            boolean r0 = r5.LIZLLL(r2)     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L36
            java.util.List<X.0bMN> r1 = r5.c     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            java.util.List<X.0bMN> r0 = r5.c     // Catch: java.lang.Throwable -> L32
            r0.add(r3, r2)     // Catch: java.lang.Throwable -> L32
            goto L35
        L32:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3f
            throw r0     // Catch: java.lang.Throwable -> L3f
        L35:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3f
        L36:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
        L38:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L3f
            goto L52
        L3c:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.bas2.pre1.pre1.PreloadTask"
            java.lang.String r2 = "ru"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L52:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L5b
            com.bytedance.crash.Ensure.ensureNotReachHere(r0)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC974630bMQ.run():void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0bMR] */
    public final boolean LIZLLL(final C974600bMN c974600bMN) {
        if (this.l) {
            return false;
        }
        final ?? r2 = new Runnable() { // from class: X.0bMR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                if (this.a.l) {
                    return;
                }
                RunnableC974630bMQ runnableC974630bMQ = this.a;
                C974600bMN c974600bMN2 = c974600bMN;
                try {
                    AbstractC974730bMa abstractC974730bMa = runnableC974630bMQ.k.get(c974600bMN2.LIZ);
                    objCreateFailure = null;
                    C974270bLq c974270bLq = null;
                    if (abstractC974730bMa != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("正在预加载第");
                        sb.append(c974600bMN2.LIZJ);
                        sb.append((char) 20010);
                        sb.append(c974600bMN2.LIZIZ);
                        UtilsKt.LJFF(StringBuilderCache.release(sb));
                        abstractC974730bMa.LIZJ(runnableC974630bMQ.a, runnableC974630bMQ.b, runnableC974630bMQ.d, runnableC974630bMQ.g, runnableC974630bMQ.h);
                        InterfaceC973870bLC interfaceC973870bLCLIZIZ = abstractC974730bMa.LIZIZ(runnableC974630bMQ.a, runnableC974630bMQ.b, runnableC974630bMQ.d, c974600bMN2.LIZIZ, c974600bMN2.LIZJ);
                        PreloadedCachePool preloadedCachePool = runnableC974630bMQ.i;
                        C974280bLr c974280bLr = new C974280bLr(runnableC974630bMQ.a, runnableC974630bMQ.b);
                        C974310bLu c974310bLu = new C974310bLu(c974600bMN2.LIZIZ);
                        if (interfaceC973870bLCLIZIZ != null) {
                            c974270bLq = new C974270bLq(interfaceC973870bLCLIZIZ, runnableC974630bMQ.d);
                        }
                        preloadedCachePool.LIZIZ(c974280bLr, c974310bLu, c974270bLq);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.pre1.PreloadTask$scheduleIdleTask$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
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
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0bMX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    final RunnableC974640bMR runnableC974640bMR = r2;
                    final RunnableC974630bMQ runnableC974630bMQ = this;
                    messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0bMV
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            ThreadPoolHelper.getIOExecutor().execute(runnableC974640bMR);
                            RunnableC974630bMQ runnableC974630bMQ2 = runnableC974630bMQ;
                            if (!runnableC974630bMQ2.l) {
                                synchronized (runnableC974630bMQ2.c) {
                                    if (!runnableC974630bMQ2.c.isEmpty()) {
                                        runnableC974630bMQ2.j.schedule(runnableC974630bMQ2, runnableC974630bMQ2.e, TimeUnit.SECONDS);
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

    public /* synthetic */ RunnableC974630bMQ(Context context, NearbyPageType nearbyPageType, List list, TriggerAction triggerAction, PreloadedCachePool preloadedCachePool) {
        this(context, nearbyPageType, list, triggerAction, 0L, false, false, false, preloadedCachePool);
    }

    public RunnableC974630bMQ(Context context, NearbyPageType nearbyPageType, List<C974600bMN> preloadInfos, TriggerAction triggerAction, long j, boolean z, boolean z2, boolean z3, PreloadedCachePool cachePool) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(preloadInfos, "preloadInfos");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        Intrinsics.checkNotNullParameter(cachePool, "cachePool");
        this.a = context;
        this.b = nearbyPageType;
        this.c = preloadInfos;
        this.d = triggerAction;
        this.e = j;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = cachePool;
        synchronized (preloadInfos) {
            Iterator<C974600bMN> it = preloadInfos.iterator();
            while (true) {
                int iIntValue = 0;
                if (it.hasNext()) {
                    C974600bMN next = it.next();
                    PreloadedCachePool preloadedCachePool = C974340bLx.LIZLLL;
                    String url = next.LIZIZ;
                    preloadedCachePool.getClass();
                    Intrinsics.checkNotNullParameter(url, "url");
                    preloadedCachePool.LIZ.put(url, Boolean.FALSE);
                    Map<String, Integer> map = preloadedCachePool.LIZLLL;
                    Integer num = (Integer) ((LinkedHashMap) map).get(url);
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    map.put(url, Integer.valueOf(iIntValue + 1));
                }
            }
        }
        this.j = ThreadPoolHelper.getScheduledExecutor();
        this.k = MapsKt__MapsKt.mapOf(TuplesKt.to(ModuleName.DIAMOND, new AbstractC974730bMa() { // from class: X.0bNC
            public Map<String, ? extends List<? extends NearbyC2CardData>> LIZLLL;

            @Override // X.AbstractC974730bMa
            public final void LIZ(Context context2, NearbyPageType nearbyPageType2, TriggerAction triggerAction2) {
                LinkedHashMap linkedHashMap;
                String schema;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(nearbyPageType2, "nearbyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                C974340bLx c974340bLx = C974340bLx.LIZ;
                List<NearbyC2CardData> listLIZIZ = C974340bLx.LIZJ.LIZIZ(nearbyPageType2);
                if (listLIZIZ != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Object obj : listLIZIZ) {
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

            @Override // X.AbstractC974730bMa
            public final InterfaceC973870bLC LIZIZ(Context context2, NearbyPageType neabyPageType, TriggerAction triggerAction2, String url2, int i) {
                C975060bN7 c975060bN7;
                C974760bMd c974760bMdLIZ;
                List<? extends NearbyC2CardData> list;
                NearbyC2CardData nearbyC2CardData;
                NearbyC2DynamicCard nearbyC2DynamicCard;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(neabyPageType, "neabyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                Intrinsics.checkNotNullParameter(url2, "url");
                if (C975920bOV.LIZ(neabyPageType)) {
                    Map<String, ? extends List<? extends NearbyC2CardData>> map2 = this.LIZLLL;
                    boolean z4 = false;
                    if (map2 != null && (list = map2.get(url2)) != null && (nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                        C996910bwM.LIZJ(nearbyC2DynamicCard, true);
                        String cardData = nearbyC2DynamicCard.getCardData();
                        if (cardData == null) {
                            cardData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                            Intrinsics.checkNotNullExpressionValue(cardData, "toString(...)");
                        }
                        C1910480zhr cardStyle = nearbyC2CardData.getCardStyle();
                        if (cardStyle != null) {
                            numValueOf = Integer.valueOf(cardStyle.LIZ());
                        } else {
                            numValueOf = null;
                        }
                        c975060bN7 = new C975060bN7(cardData, numValueOf, true);
                    } else {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager2 = NearbyC2LynxCardPreloadManager.LIZ;
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "apply(...)");
                        c975060bN7 = new C975060bN7(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, false);
                    }
                    C980170bVM c980170bVM = new C980170bVM(context2, url2);
                    c980170bVM.LIZLLL = c975060bN7.LIZ;
                    c980170bVM.LIZ(true);
                    c980170bVM.LJIIJJI = c975060bN7.LIZIZ;
                    c980170bVM.LJIIJ = UIUtils.getScreenWidth(context2);
                    C980180bVN c980180bVN = new C980180bVN(c980170bVM);
                    if (C990340bll.LIZLLL(neabyPageType)) {
                        NearbyC2DiamondAnnieXCard nearbyC2DiamondAnnieXCard = new NearbyC2DiamondAnnieXCard(C975150bNG.LIZ(AFLambdaS381S0000000_23.get$arr$(36)));
                        if (c975060bN7.LIZJ && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJJIJL() == 1 && this.LIZIZ) {
                            z4 = true;
                        }
                        if (nearbyC2DiamondAnnieXCard.LIZJ(c980180bVN, z4)) {
                            return nearbyC2DiamondAnnieXCard;
                        }
                    }
                }
                return null;
            }
        }), TuplesKt.to(ModuleName.FEEDS, new AbstractC974730bMa() { // from class: X.0bN9
            public final C977220bQb LIZLLL = null;
            public Map<String, ? extends List<? extends NearbyC2CardData>> LJ;

            @Override // X.AbstractC974730bMa
            public final void LIZ(Context context2, NearbyPageType nearbyPageType2, TriggerAction triggerAction2) {
                LinkedHashMap linkedHashMap;
                Collection cardList;
                String schema;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(nearbyPageType2, "nearbyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                C974340bLx c974340bLx = C974340bLx.LIZ;
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZJ = C974340bLx.LIZJ.LIZJ(nearbyPageType2);
                if (nearbyC2FeedDataLIZJ != null && (cardList = nearbyC2FeedDataLIZJ.getCardList()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : cardList) {
                        if (!Intrinsics.areEqual(((NearbyC2CardData) obj).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                            arrayList.add(obj);
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        NearbyC2DynamicCard nearbyC2DynamicCard = ((NearbyC2CardData) next2).getNearbyC2DynamicCard();
                        if (nearbyC2DynamicCard == null || (schema = nearbyC2DynamicCard.getSchema()) == null) {
                            schema = "";
                        }
                        Object arrayList2 = linkedHashMap.get(schema);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap.put(schema, arrayList2);
                        }
                        ((List) arrayList2).add(next2);
                    }
                } else {
                    linkedHashMap = null;
                }
                this.LJ = linkedHashMap;
            }

            @Override // X.AbstractC974730bMa
            public final InterfaceC973870bLC LIZIZ(Context context2, NearbyPageType neabyPageType, TriggerAction triggerAction2, String url2, int i) {
                C975060bN7 c975060bN7;
                boolean z4;
                C974760bMd c974760bMdLIZ;
                Map<String, ? extends List<? extends NearbyC2CardData>> map2;
                List<? extends NearbyC2CardData> list;
                NearbyC2CardData nearbyC2CardData;
                NearbyC2DynamicCard nearbyC2DynamicCard;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(neabyPageType, "neabyPageType");
                Intrinsics.checkNotNullParameter(triggerAction2, "triggerAction");
                Intrinsics.checkNotNullParameter(url2, "url");
                if (this.LIZ && (map2 = this.LJ) != null && (list = map2.get(url2)) != null && (nearbyC2CardData = (NearbyC2CardData) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                    Lazy lazy = UtilsKt.LIZ;
                    C996910bwM.LIZJ(nearbyC2DynamicCard, true);
                    String cardData = nearbyC2DynamicCard.getCardData();
                    if (cardData == null) {
                        cardData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                        Intrinsics.checkNotNullExpressionValue(cardData, "toString(...)");
                    }
                    C1910480zhr cardStyle = nearbyC2CardData.getCardStyle();
                    if (cardStyle != null) {
                        numValueOf = Integer.valueOf(cardStyle.LIZ());
                    } else {
                        numValueOf = null;
                    }
                    c975060bN7 = new C975060bN7(cardData, numValueOf, true);
                } else {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                    Lazy lazy2 = UtilsKt.LIZ;
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "apply(...)");
                    c975060bN7 = new C975060bN7(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, false);
                }
                GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
                String strLIZIZ = GuessLikePerfManager.LIZIZ();
                if (strLIZIZ == null) {
                    return null;
                }
                GuessLikeLynxCard guessLikeLynxCard = new GuessLikeLynxCard(strLIZIZ);
                C977220bQb c977220bQb = this.LIZLLL;
                if (c977220bQb != null) {
                    guessLikeLynxCard.q = c977220bQb;
                }
                TemplateData templateDataFromString = TemplateData.fromString(c975060bN7.LIZ);
                Uri uriBuild = Uri.parse(url2).buildUpon().appendQueryParameter("lynx_preset_width", String.valueOf((int) Math.ceil((UIUtils.getScreenWidth(context2) - DuxUnitExtensionKt.LJIIIIZZ(new C986050beq(8, 8, 5, 8, 0, 5, 8).LIZJ().LJII)) / 2.0f))).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                if (c975060bN7.LIZJ && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJJIJL() == 1 && this.LIZIZ) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                guessLikeLynxCard.LJFF(context2, uriBuild, templateDataFromString, z4, false);
                return guessLikeLynxCard;
            }
        }));
    }
}
