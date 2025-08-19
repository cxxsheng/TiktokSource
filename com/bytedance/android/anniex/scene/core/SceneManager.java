package com.bytedance.android.anniex.scene.core;

import X.AnonymousClass0277;
import X.C785530Uku;
import X.C788460Upd;
import X.C789570UrQ;
import X.C789650UrY;
import X.C789660UrZ;
import X.C790040UsB;
import X.C790050UsC;
import X.C790080UsF;
import X.C790090UsG;
import X.C790100UsH;
import X.C790110UsI;
import X.C790120UsJ;
import X.C790130UsK;
import X.C790170UsO;
import X.C790180UsP;
import X.C790200UsR;
import X.C790360Ush;
import X.HandlerC789670Ura;
import X.InterfaceC788440Upb;
import X.InterfaceC789680Urb;
import X.InterfaceC789690Urc;
import Y.AComparatorS72S0000000_19;
import android.app.Application;
import android.os.Build;
import android.os.Message;
import android.util.LruCache;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.scene.connect.SceneConnectCenter;
import com.bytedance.android.anniex.scene.core.SceneManager;
import com.bytedance.android.anniex.scene.core.SceneOrigin;
import com.bytedance.android.anniex.scene.data.SceneDbManager;
import com.bytedance.android.anniex.scene.handler.idle.IdleSignalCenter;
import com.bytedance.android.anniex.scene.handler.idle.TaskStatus;
import com.bytedance.android.anniex.scene.next.PredictManager;
import com.bytedance.android.anniex.scene.next.base.PredictElementType;
import com.bytedance.android.anniex.scene.next.task.SceneInfoTaskGenerator;
import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt__GroupingJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SceneManager {
    public static SceneManager LJIILIIL;
    public C790040UsB LIZLLL;
    public C790200UsR LJ;
    public C790120UsJ LJFF;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(6));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(12));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SceneManager$aViewHotMapByScene$2) new Function0<Map<String, HotUrlCache>>() { // from class: com.bytedance.android.anniex.scene.core.SceneManager$aViewHotMapByScene$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, HotUrlCache> invoke() {
            if (Build.VERSION.SDK_INT >= 24) {
                return new LinkedHashMap();
            }
            return null;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(11));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(9));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(8));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(10));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(5));

    public static HandlerC789670Ura LIZLLL() {
        return C789660UrZ.LJI.LIZ().LIZIZ;
    }

    public static C790200UsR LIZ() {
        AnnieX.INSTANCE.getClass();
        IAnnieXContextProvider iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, "default_bid");
        if (iAnnieXContextProvider != null) {
            return iAnnieXContextProvider.LJJL();
        }
        return null;
    }

    public final HotUrlCache LIZJ() {
        String str;
        Map map = (Map) this.LIZJ.getValue();
        if (map != null) {
            C790200UsR c790200UsR = this.LJ;
            if (c790200UsR == null || (str = c790200UsR.LIZ) == null) {
                str = "";
            }
            return (HotUrlCache) map.get(str);
        }
        return null;
    }

    public static JSONObject LIZIZ() {
        AnnieX.INSTANCE.getClass();
        IAnnieXContextProvider iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, "default_bid");
        if (iAnnieXContextProvider != null) {
            return iAnnieXContextProvider.LJII(((Number) SwitchCenter.LJFF.getValue()).intValue(), ((Boolean) SwitchCenter.LJI.getValue()).booleanValue());
        }
        return null;
    }

    public final void LJI() {
        if (((Boolean) SwitchCenter.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 26 && !this.LJIIJJI) {
            C789650UrY c789650UrY = C789660UrZ.LJI;
            c789650UrY.LIZ().LIZ();
            c789650UrY.LIZ().LIZLLL = new InterfaceC789680Urb() { // from class: X.0UsD
                @Override // X.InterfaceC789680Urb
                public final void LIZ(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    SceneManager sceneManager = this.LIZ;
                    sceneManager.getClass();
                    Application application = BulletEnv.Companion.getInstance().getApplication();
                    if (application != null) {
                        if (C790300Usb.b == null) {
                            C790300Usb.b = new C790300Usb();
                        }
                        C790300Usb c790300Usb = C790300Usb.b;
                        Intrinsics.checkNotNull(c790300Usb);
                        c790300Usb.getClass();
                        if (!c790300Usb.a) {
                            application.registerActivityLifecycleCallbacks(c790300Usb);
                        }
                        c790300Usb.a = true;
                        sceneManager.LJIIL = true;
                    }
                }

                @Override // X.InterfaceC789680Urb
                public void onPageAttachEvent(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    SceneManager sceneManager = this.LIZ;
                    C790130UsK c790130UsK = (C790130UsK) sceneManager.LJII.getValue();
                    c790130UsK.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = c790130UsK.LIZIZ;
                    if (j > 0 && jCurrentTimeMillis - j >= c790130UsK.LIZJ) {
                        try {
                            C790130UsK c790130UsK2 = (C790130UsK) sceneManager.LJII.getValue();
                            if (c790130UsK2.LIZ.isEmpty()) {
                                c790130UsK2.LIZ.clear();
                                c790130UsK2.LIZIZ = 0L;
                                return;
                            }
                            C790110UsI c790110UsI = (C790110UsI) CollectionsKt___CollectionsKt.lastOrNull(c790130UsK2.LIZ);
                            c790130UsK2.LIZ.clear();
                            c790130UsK2.LIZIZ = 0L;
                            if (c790110UsI != null) {
                                sceneManager.LJ(c790110UsI);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.co.SceneManager", "receivePageSignal", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("receivePageSignal error: ");
                            sb.append(e.getMessage());
                            hybridLogger.e("AnnieXSceneManager", StringBuilderCache.release(sb), null, null);
                        }
                    }
                }

                @Override // X.InterfaceC789680Urb
                public void onViewAttachEvent(Message msg) {
                    long jCurrentTimeMillis;
                    String str;
                    C790100UsH c790100UsH;
                    String str2;
                    String str3;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    SceneManager sceneManager = this.LIZ;
                    sceneManager.getClass();
                    C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS850S0100000_19(sceneManager, 5));
                    try {
                        C790080UsF c790080UsF = (C790080UsF) sceneManager.LJI.getValue();
                        c790080UsF.getClass();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j = c790080UsF.LIZJ;
                        if (j > 0 && jCurrentTimeMillis2 - j >= c790080UsF.LIZ) {
                            C790080UsF c790080UsF2 = (C790080UsF) sceneManager.LJI.getValue();
                            ConcurrentHashMap.KeySetView<C790100UsH, Boolean> viewAttachEventBuffer = c790080UsF2.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(viewAttachEventBuffer, "viewAttachEventBuffer");
                            Set set = CollectionsKt___CollectionsKt.toSet(viewAttachEventBuffer);
                            int i = c790080UsF2.LIZLLL;
                            c790080UsF2.LIZIZ.clear();
                            c790080UsF2.LIZLLL = 0;
                            c790080UsF2.LIZJ = 0L;
                            C790070UsE c790070UsE = new C790070UsE(set, i);
                            if (!c790070UsE.LIZ.isEmpty()) {
                                HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(c790070UsE.LIZ);
                                C790100UsH c790100UsH2 = (C790100UsH) CollectionsKt___CollectionsKt.firstOrNull(c790070UsE.LIZ);
                                if (c790100UsH2 != null) {
                                    jCurrentTimeMillis = c790100UsH2.LIZIZ;
                                } else {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                }
                                SceneOrigin sceneOrigin = SceneOrigin.HYBRID;
                                C790200UsR c790200UsRLIZ = SceneManager.LIZ();
                                if (c790200UsRLIZ == null || (str = c790200UsRLIZ.LIZ) == null) {
                                    str = "";
                                }
                                C790050UsC c790050UsC = new C790050UsC(hashSet, jCurrentTimeMillis, sceneOrigin, str);
                                if (c790070UsE.LIZ.size() == 1 && (c790100UsH = (C790100UsH) CollectionsKt___CollectionsKt.firstOrNull(c790070UsE.LIZ)) != null && (str2 = c790100UsH.LIZJ) != null && (str3 = (String) ((LruCache) sceneManager.LJIIJ.getValue()).get(str2)) != null) {
                                    c790050UsC.LJI = str3;
                                }
                                c790050UsC.LJII = c790070UsE.LIZIZ;
                                if (((Boolean) SwitchCenter.LJ.getValue()).booleanValue()) {
                                    final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    final JSONObject jSONObjectLIZIZ = SceneManager.LIZIZ();
                                    if (jSONObjectLIZIZ != null) {
                                        c790050UsC.LJIIIIZZ = jSONObjectLIZIZ;
                                        C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.core.SceneManager$receiveAViewSignal$current$1$2$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ String invoke() {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("场景 BCM Info = ");
                                                sb.append(jSONObjectLIZIZ);
                                                sb.append(", cost：");
                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                                                return StringBuilderCache.release(sb);
                                            }
                                        });
                                    }
                                }
                                sceneManager.LJFF(c790050UsC.LIZ());
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.co.SceneManager", "receiveAViewSignal", "java/lang/Exception", ProfileManager.VERSION);
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receiveAViewSignal error: ");
                        sb.append(e.getMessage());
                        hybridLogger.e("AnnieXSceneManager", StringBuilderCache.release(sb), null, null);
                    }
                }
            };
            this.LJIIJJI = true;
        }
    }

    public final void LJ(C790110UsI c790110UsI) throws JSONException {
        String str;
        String str2;
        C790200UsR c790200UsRLIZ = LIZ();
        C790200UsR c790200UsR = this.LJ;
        C785530Uku c785530UkuLJIIJ = null;
        if (c790200UsR != null) {
            String str3 = c790200UsR.LIZ;
            if (c790200UsRLIZ != null) {
                str2 = c790200UsRLIZ.LIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str3, str2)) {
                return;
            }
        }
        this.LJ = c790200UsRLIZ;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        long j = c790110UsI.LIZIZ;
        SceneOrigin sceneOrigin = SceneOrigin.NA_PAGE;
        if (c790200UsRLIZ == null || (str = c790200UsRLIZ.LIZ) == null) {
            str = "";
        }
        C790050UsC c790050UsC = new C790050UsC(linkedHashSet, j, sceneOrigin, str);
        String eventName = c790110UsI.LIZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c790050UsC.LJ = eventName;
        C790040UsB sceneFingerprint = c790050UsC.LIZ();
        this.LIZLLL = null;
        C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS544S0200000_19(c790110UsI, c790200UsRLIZ, 0));
        if (SwitchCenter.LIZ()) {
            SceneDbManager sceneDbManager = (SceneDbManager) this.LJIIIZ.getValue();
            if (sceneDbManager != null && (c785530UkuLJIIJ = sceneDbManager.LJIIJ(sceneFingerprint, null, 0L)) != null) {
                SceneConnectCenter.LJ(sceneFingerprint, c785530UkuLJIIJ);
                SceneConnectCenter.LJFF(sceneFingerprint, c785530UkuLJIIJ);
                C790120UsJ c790120UsJ = new C790120UsJ(sceneFingerprint, c785530UkuLJIIJ);
                C790120UsJ c790120UsJ2 = this.LJFF;
                if (c790120UsJ2 != null) {
                    SceneConnectCenter.LJI(c790120UsJ2.LIZ, c790120UsJ.LIZ, c790120UsJ2.LIZIZ);
                }
                this.LJFF = c790120UsJ;
            }
            C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS544S0200000_19(sceneFingerprint, c785530UkuLJIIJ, 1));
            C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS850S0100000_19(c785530UkuLJIIJ, 3));
            C790180UsP c790180UsP = (C790180UsP) this.LIZIZ.getValue();
            c790180UsP.getClass();
            Intrinsics.checkNotNullParameter(sceneFingerprint, "sceneFingerprint");
            String str4 = sceneFingerprint.LIZ;
            c790180UsP.LIZ = str4;
            c790180UsP.put(str4, sceneFingerprint);
        }
    }

    public final void LJIIIIZZ(String pageName) {
        Set set;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (Build.VERSION.SDK_INT >= 26) {
            IdleSignalCenter idleSignalCenter = IdleSignalCenter.LIZ;
            synchronized (idleSignalCenter) {
                if (((Boolean) SwitchCenter.LJIJJLI.getValue()).booleanValue()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    idleSignalCenter.LIZIZ();
                    final C789570UrQ c789570UrQ = new C789570UrQ(jCurrentTimeMillis + 1000);
                    ((ArrayList) IdleSignalCenter.LIZIZ).add(c789570UrQ);
                    IdleSignalCenter.LIZJ.postDelayed(new Runnable() { // from class: X.0UrP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IdleSignalCenter idleSignalCenter2 = IdleSignalCenter.LIZ;
                            C789570UrQ c789570UrQ2 = c789570UrQ;
                            synchronized (idleSignalCenter2) {
                                if (!((ArrayList) IdleSignalCenter.LIZIZ).remove(c789570UrQ2)) {
                                }
                            }
                        }
                    }, 1000L);
                }
            }
        }
        if (((Boolean) SwitchCenter.LIZ.getValue()).booleanValue() && LoaderUtil.INSTANCE.isNotNullOrEmpty(pageName)) {
            Set set2 = (Set) SwitchCenter.LJII.getValue();
            if (set2 != null && set2.contains(pageName)) {
                return;
            }
            if (!SwitchCenter.LIZ() && ((set = (Set) SwitchCenter.LJIIIIZZ.getValue()) == null || !set.contains(pageName))) {
                return;
            }
            if (!this.LJIIJJI) {
                LJI();
            }
            C790110UsI c790110UsI = new C790110UsI(pageName, System.currentTimeMillis());
            C790130UsK c790130UsK = (C790130UsK) this.LJII.getValue();
            c790130UsK.getClass();
            if (c790130UsK.LIZIZ == 0) {
                c790130UsK.LIZIZ = c790110UsI.LIZIZ;
            }
            c790130UsK.LIZ.add(c790110UsI);
            HandlerC789670Ura handlerC789670UraLIZLLL = LIZLLL();
            if (handlerC789670UraLIZLLL != null) {
                QmiHandler.removeMessages2(handlerC789670UraLIZLLL, 2);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = c790110UsI;
            HandlerC789670Ura handlerC789670UraLIZLLL2 = LIZLLL();
            if (handlerC789670UraLIZLLL2 == null) {
                return;
            }
            handlerC789670UraLIZLLL2.sendMessageDelayed(messageObtain, ((Number) SwitchCenter.LJIIJ.getValue()).longValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(final C790040UsB scene) throws JSONException {
        final LinkedHashMap linkedHashMap;
        T tLJIIJ;
        long jLongValue;
        final C790040UsB c790040UsB;
        T tLJIIJ2;
        final double size;
        double dDoubleValue;
        double dDoubleValue2;
        Double d;
        double dDoubleValue3;
        Double d2;
        HotUrlCache hotUrlCacheLIZJ = LIZJ();
        if (hotUrlCacheLIZJ != null) {
            synchronized (hotUrlCacheLIZJ) {
                HotUrlCache$map$1 hotUrlCache$map$1 = hotUrlCacheLIZJ.LIZIZ;
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(hotUrlCache$map$1.size()));
                Iterator<T> it = hotUrlCache$map$1.entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(((Map.Entry) it.next()).getKey(), Double.valueOf(1.0d / (Math.log10(((Number) ((Map.Entry) r1).getValue()).intValue() + 1.0d) + 1.0d)));
                }
            }
        } else {
            linkedHashMap = null;
        }
        C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.core.SceneManager$handleSceneFingerprint$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 当前运行时热力图 = ");
                sb.append(linkedHashMap);
                return StringBuilderCache.release(sb);
            }
        });
        C790040UsB c790040UsB2 = this.LIZLLL;
        if (c790040UsB2 != null) {
            Intrinsics.checkNotNullParameter(scene, "other");
            Set<C790100UsH> set = c790040UsB2.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it2 = set.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C790100UsH) it2.next()).LIZ);
            }
            Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList);
            Set<C790100UsH> set3 = scene.LIZIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
            Iterator<T> it3 = set3.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((C790100UsH) it3.next()).LIZ);
            }
            Set set4 = CollectionsKt___CollectionsKt.toSet(arrayList2);
            Set setIntersect = CollectionsKt___CollectionsKt.intersect(set2, set4);
            Set setUnion = CollectionsKt___CollectionsKt.union(set2, set4);
            final double dSqrt = 0.0d;
            if (setUnion.isEmpty()) {
                size = 0.0d;
            } else {
                size = setIntersect.size() / setUnion.size();
            }
            final Set<C790100UsH> set5 = c790040UsB2.LIZIZ;
            Map mapEachCount = GroupingKt__GroupingJVMKt.eachCount(new Grouping<C790100UsH, String>() { // from class: X.0UsL
                @Override // kotlin.collections.Grouping
                public final Iterator<C790100UsH> sourceIterator() {
                    return set5.iterator();
                }

                @Override // kotlin.collections.Grouping
                public final String keyOf(C790100UsH c790100UsH) {
                    return c790100UsH.LIZ;
                }
            });
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapEachCount.size()));
            for (Map.Entry entry : mapEachCount.entrySet()) {
                Object key = entry.getKey();
                Object key2 = entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (linkedHashMap != null && (d2 = (Double) linkedHashMap.get(key2)) != null) {
                    dDoubleValue3 = d2.doubleValue();
                } else {
                    dDoubleValue3 = 1.0d;
                }
                linkedHashMap2.put(key, Double.valueOf(dDoubleValue3 * iIntValue));
            }
            final Set<C790100UsH> set6 = scene.LIZIZ;
            Map mapEachCount2 = GroupingKt__GroupingJVMKt.eachCount(new Grouping<C790100UsH, String>() { // from class: X.0UsM
                @Override // kotlin.collections.Grouping
                public final Iterator<C790100UsH> sourceIterator() {
                    return set6.iterator();
                }

                @Override // kotlin.collections.Grouping
                public final String keyOf(C790100UsH c790100UsH) {
                    return c790100UsH.LIZ;
                }
            });
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapEachCount2.size()));
            for (Map.Entry entry2 : mapEachCount2.entrySet()) {
                Object key3 = entry2.getKey();
                Object key4 = entry2.getKey();
                int iIntValue2 = ((Number) entry2.getValue()).intValue();
                if (linkedHashMap != null && (d = (Double) linkedHashMap.get(key4)) != null) {
                    dDoubleValue2 = d.doubleValue();
                } else {
                    dDoubleValue2 = 1.0d;
                }
                linkedHashMap3.put(key3, Double.valueOf(dDoubleValue2 * iIntValue2));
            }
            double d3 = 0.0d;
            double d4 = 0.0d;
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                Object key5 = entry3.getKey();
                double dDoubleValue4 = ((Number) entry3.getValue()).doubleValue();
                Double d5 = (Double) linkedHashMap3.get(key5);
                if (d5 != null) {
                    dDoubleValue = d5.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                d4 += dDoubleValue * dDoubleValue4;
                d3 += dDoubleValue4 * dDoubleValue4;
            }
            Iterator it4 = linkedHashMap3.values().iterator();
            double d6 = 0.0d;
            while (it4.hasNext()) {
                double dDoubleValue5 = ((Number) it4.next()).doubleValue();
                d6 += dDoubleValue5 * dDoubleValue5;
            }
            if (d3 != 0.0d && d6 != 0.0d) {
                dSqrt = d4 / (Math.sqrt(d3) * Math.sqrt(d6));
            }
            C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.core.SceneManager$handleSceneFingerprint$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 相似度对比 jacquard = ");
                    sb.append(size);
                    sb.append(", cosine = ");
                    sb.append(dSqrt);
                    return StringBuilderCache.release(sb);
                }
            });
            if (size >= ((Number) SwitchCenter.LJIILIIL.getValue()).doubleValue() || dSqrt >= ((Number) SwitchCenter.LJIILJJIL.getValue()).doubleValue()) {
                C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS544S0200000_19(scene, this, 2));
                return;
            }
        }
        C790170UsO c790170UsO = (C790170UsO) this.LJIIIIZZ.getValue();
        c790170UsO.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        String str = scene.LIZ;
        Map<String, Integer> map = c790170UsO.LIZ;
        map.put(str, Integer.valueOf(((Number) ((LinkedHashMap) map).getOrDefault(str, 0)).intValue() + 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("📊 行为模型记录场景：");
        sb.append(str);
        sb.append(" 次数=");
        sb.append(((LinkedHashMap) c790170UsO.LIZ).get(str));
        System.out.println((Object) StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (((LruCache) this.LIZIZ.getValue()).size() > 0) {
            C790180UsP c790180UsP = (C790180UsP) this.LIZIZ.getValue();
            String str2 = c790180UsP.LIZ;
            if (str2 != null && (c790040UsB = c790180UsP.get(str2)) != null) {
                final long j = scene.LIZJ - c790040UsB.LIZJ;
                C790170UsO c790170UsO2 = (C790170UsO) this.LJIIIIZZ.getValue();
                String from = c790040UsB.LIZ;
                String to = scene.LIZ;
                c790170UsO2.getClass();
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) c790170UsO2.LIZIZ;
                Object linkedHashMap5 = linkedHashMap4.get(from);
                if (linkedHashMap5 == null) {
                    linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap4.put(from, linkedHashMap5);
                }
                Map map2 = (Map) linkedHashMap5;
                map2.put(to, Integer.valueOf(((Number) map2.getOrDefault(to, 0)).intValue() + 1));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("🔁 行为模型记录跳转：");
                sb2.append(from);
                sb2.append(" → ");
                sb2.append(to);
                sb2.append(" 次数=");
                sb2.append(map2.get(to));
                System.out.println((Object) StringBuilderCache.release(sb2));
                SceneDbManager sceneDbManager = (SceneDbManager) this.LJIIIZ.getValue();
                if (sceneDbManager != null) {
                    tLJIIJ2 = sceneDbManager.LJIIJ(scene, c790040UsB.LIZ, j);
                } else {
                    tLJIIJ2 = 0;
                }
                objectRef.element = tLJIIJ2;
                C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.core.SceneManager$handleSceneFingerprint$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("【信息收集】上一跳数据收集 from：");
                        String base64Input = c790040UsB.LIZ;
                        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
                        sb3.append(base64Input);
                        sb3.append(" to:");
                        String base64Input2 = scene.LIZ;
                        Intrinsics.checkNotNullParameter(base64Input2, "base64Input");
                        sb3.append(base64Input2);
                        sb3.append(", duration:");
                        sb3.append(j);
                        return StringBuilderCache.release(sb3);
                    }
                });
            }
        } else {
            SceneDbManager sceneDbManager2 = (SceneDbManager) this.LJIIIZ.getValue();
            if (sceneDbManager2 != null) {
                tLJIIJ = sceneDbManager2.LJIIJ(scene, null, 0L);
            } else {
                tLJIIJ = 0;
            }
            objectRef.element = tLJIIJ;
        }
        C785530Uku c785530Uku = (C785530Uku) objectRef.element;
        if (c785530Uku != null) {
            SceneConnectCenter.LJ(scene, c785530Uku);
            SceneConnectCenter.LJFF(scene, c785530Uku);
            C790120UsJ c790120UsJ = new C790120UsJ(scene, c785530Uku);
            C790120UsJ c790120UsJ2 = this.LJFF;
            if (c790120UsJ2 != null) {
                SceneConnectCenter.LJI(c790120UsJ2.LIZ, c790120UsJ.LIZ, c790120UsJ2.LIZIZ);
            }
            this.LJFF = c790120UsJ;
            String str3 = PredictManager.LIZ;
            C788460Upd c788460Upd = new C788460Upd(scene.LIZ, c785530Uku.LIZIZ, c785530Uku.LIZJ);
            if (((Boolean) SwitchCenter.LJJIL.getValue()).booleanValue() && ((Boolean) SwitchCenter.LIZ.getValue()).booleanValue() && c788460Upd.LIZIZ >= ((Number) SwitchCenter.LJJIZ.getValue()).longValue()) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("调度预测任务: sceneId");
                sb3.append(c788460Upd.LIZ);
                sb3.append(", avg duration:");
                sb3.append(c788460Upd.LIZIZ);
                String strRelease = StringBuilderCache.release(sb3);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("PredictManager", strRelease, null, null);
                if (Build.VERSION.SDK_INT >= 26 && !PredictManager.LIZJ) {
                    if (((Boolean) SwitchCenter.LJJJIL.getValue()).booleanValue()) {
                        ((ArrayList) PredictManager.LJI).add(new InterfaceC788440Upb<String>() { // from class: X.0UpZ
                            public final C788430Upa LIZ = new Object() { // from class: X.0Upa
                            };
                            public final PredictElementType LIZIZ = PredictElementType.SceneId;
                            public final String LIZJ = "ThresholdStrategy";

                            @Override // X.InterfaceC788440Upb
                            public final PredictElementType LIZIZ() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC788440Upb
                            public final String getName() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC788440Upb
                            public final List<C788450Upc<String>> LIZ(C788460Upd input) {
                                Set<Map.Entry<String, Pair<Integer, Double>>> setEmptySet;
                                Intrinsics.checkNotNullParameter(input, "input");
                                float fFloatValue = ((Number) SwitchCenter.LJJJJ.getValue()).floatValue();
                                int iIntValue3 = ((Number) SwitchCenter.LJJJJI.getValue()).intValue();
                                getClass();
                                Map<String, Pair<Integer, Double>> map3 = input.LIZJ;
                                if (map3 == null || (setEmptySet = map3.entrySet()) == null) {
                                    setEmptySet = SetsKt__SetsKt.emptySet();
                                }
                                List<Map.Entry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setEmptySet, new Comparator() { // from class: X.02BP
                                    @Override // java.util.Comparator
                                    public final int compare(T t2, T t3) {
                                        return ComparisonsKt__ComparisonsKt.compareValues((Double) ((Pair) ((Map.Entry) t3).getValue()).getSecond(), (Double) ((Pair) ((Map.Entry) t2).getValue()).getSecond());
                                    }
                                });
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                                for (Map.Entry entry4 : listSortedWith) {
                                    arrayList3.add(new C785810UlM((String) entry4.getKey(), ((Number) ((Pair) entry4.getValue()).getSecond()).doubleValue()));
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    Object next = it5.next();
                                    if (((C785810UlM) next).LIZIZ > fFloatValue) {
                                        arrayList4.add(next);
                                    }
                                }
                                List<C785810UlM> listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(arrayList4, new AComparatorS72S0000000_19(79)), iIntValue3);
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                                for (C785810UlM c785810UlM : listTake) {
                                    arrayList5.add(new C788450Upc(PredictElementType.SceneId, c785810UlM.LIZ, c785810UlM.LIZIZ));
                                }
                                return arrayList5;
                            }
                        });
                        PredictElementType predictElementType = PredictElementType.SceneId;
                        SceneInfoTaskGenerator sceneInfoTaskGenerator = new SceneInfoTaskGenerator();
                        Intrinsics.checkNotNullParameter(predictElementType, "predictElementType");
                        ((ConcurrentHashMap) PredictManager.LJII.getValue()).put(predictElementType, sceneInfoTaskGenerator);
                    }
                    C789650UrY c789650UrY = C789660UrZ.LJI;
                    c789650UrY.LIZ().LIZ();
                    c789650UrY.LIZ().LJFF = new InterfaceC789690Urc() { // from class: X.0Ups
                        @Override // X.InterfaceC789690Urc
                        public final void LIZ(Message msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (msg.what == 8) {
                                Object sceneId = msg.obj;
                                if (sceneId instanceof String) {
                                    Map<PredictElementType, InterfaceC788570Upo> map3 = C788560Upn.LIZ;
                                    Intrinsics.checkNotNull(sceneId, "null cannot be cast to non-null type kotlin.String");
                                    Intrinsics.checkNotNullParameter(sceneId, "sceneId");
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        synchronized (C789530UrM.LIZ) {
                                            Iterator<AbstractC789500UrJ<?>> it5 = C789530UrM.LIZIZ.iterator();
                                            Intrinsics.checkNotNullExpressionValue(it5, "taskQueue.iterator()");
                                            while (it5.hasNext()) {
                                                AbstractC789500UrJ<?> next = it5.next();
                                                if (Intrinsics.areEqual(next.c, sceneId)) {
                                                    it5.remove();
                                                    C789530UrM.LIZJ.remove(next.a);
                                                    C789530UrM.LIZIZ(next, TaskStatus.TIMEOUT);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        @Override // X.InterfaceC789690Urc
                        public final void LIZIZ(Message msg) throws JSONException {
                            List listLIZ;
                            Integer numValueOf;
                            InterfaceC788620Upt interfaceC788620Upt;
                            C788580Upp c788580Upp;
                            double d7;
                            double d8;
                            Object next;
                            Object key6;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (msg.what == 7) {
                                Object obj = msg.obj;
                                if (obj instanceof C788460Upd) {
                                    String str4 = PredictManager.LIZ;
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.anniex.scene.next.SceneSwitchInput");
                                    C788460Upd input = (C788460Upd) obj;
                                    Intrinsics.checkNotNullParameter(input, "input");
                                    C790090UsG.LIZIZ(4, "PredictManager", new ALambdaS850S0100000_19(input, 8));
                                    String str5 = PredictManager.LIZ;
                                    PredictManager.LIZIZ = str5;
                                    String actualNextSceneId = input.LIZ;
                                    PredictManager.LIZ = actualNextSceneId;
                                    if (str5 != null) {
                                        Map<PredictElementType, InterfaceC788570Upo> map3 = C788560Upn.LIZ;
                                        Intrinsics.checkNotNullParameter(actualNextSceneId, "actualNextSceneId");
                                        Map<String, C788600Upr> mapRemove = C788560Upn.LIZIZ.remove(str5);
                                        if (mapRemove != null) {
                                            Collection<C788600Upr> collectionValues = mapRemove.values();
                                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                            for (Object obj2 : collectionValues) {
                                                PredictElementType predictElementType2 = ((C788600Upr) obj2).LIZ;
                                                Object arrayList3 = linkedHashMap6.get(predictElementType2);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    linkedHashMap6.put(predictElementType2, arrayList3);
                                                }
                                                ((List) arrayList3).add(obj2);
                                            }
                                            for (Map.Entry entry4 : linkedHashMap6.entrySet()) {
                                                Object key7 = entry4.getKey();
                                                List list = (List) entry4.getValue();
                                                LinkedHashMap linkedHashMap7 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                                                for (Object obj3 : list) {
                                                    Iterator<T> it5 = mapRemove.entrySet().iterator();
                                                    while (true) {
                                                        if (it5.hasNext()) {
                                                            next = it5.next();
                                                            if (Intrinsics.areEqual(((Map.Entry) next).getValue(), obj3)) {
                                                                break;
                                                            }
                                                        } else {
                                                            next = null;
                                                            break;
                                                        }
                                                    }
                                                    Map.Entry entry5 = (Map.Entry) next;
                                                    if (entry5 == null || (key6 = entry5.getKey()) == null) {
                                                        key6 = "Unknown";
                                                    }
                                                    linkedHashMap7.put(key6, obj3);
                                                }
                                                InterfaceC788570Upo interfaceC788570Upo = C788560Upn.LIZ.get(key7);
                                                if (interfaceC788570Upo != null) {
                                                    interfaceC788570Upo.evaluate(actualNextSceneId, linkedHashMap7);
                                                }
                                            }
                                            int i = C788560Upn.LIZJ + 1;
                                            C788560Upn.LIZJ = i;
                                            if (i % ((Number) SwitchCenter.LJJJI.getValue()).intValue() == 0) {
                                                InterfaceC788570Upo interfaceC788570Upo2 = C788560Upn.LIZ.get(PredictElementType.SceneId);
                                                if ((interfaceC788570Upo2 instanceof C788580Upp) && (c788580Upp = (C788580Upp) interfaceC788570Upo2) != null) {
                                                    Map map4 = MapsKt__MapsKt.toMap(c788580Upp.LIZ);
                                                    ((ConcurrentHashMap) c788580Upp.LIZ).clear();
                                                    for (Map.Entry entry6 : map4.entrySet()) {
                                                        Object key8 = entry6.getKey();
                                                        C788590Upq c788590Upq = (C788590Upq) entry6.getValue();
                                                        int i2 = c788590Upq.LIZ;
                                                        double d9 = 0.0d;
                                                        if (i2 > 0) {
                                                            d7 = c788590Upq.LIZIZ / i2;
                                                            d8 = c788590Upq.LIZJ / i2;
                                                        } else {
                                                            d7 = 0.0d;
                                                            d8 = 0.0d;
                                                        }
                                                        int i3 = c788590Upq.LIZJ;
                                                        if (i3 > 0) {
                                                            d9 = c788590Upq.LJ / i3;
                                                        }
                                                        Lazy lazy = SceneConnectCenter.LIZ;
                                                        JSONObject jSONObject = new JSONObject();
                                                        jSONObject.put("strategy", key8);
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        jSONObject2.put("top1_recall", d7);
                                                        jSONObject2.put("topN_recall", d8);
                                                        jSONObject2.put("delay_hit_rate", d9);
                                                        SceneConnectCenter.LIZIZ(jSONObject, jSONObject2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                    LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                                    Iterator it6 = ((ArrayList) PredictManager.LJI).iterator();
                                    while (it6.hasNext()) {
                                        InterfaceC788440Upb interfaceC788440Upb = (InterfaceC788440Upb) it6.next();
                                        List listLIZ2 = interfaceC788440Upb.LIZ(input);
                                        if (listLIZ2 != null) {
                                            linkedHashMap8.put(interfaceC788440Upb.getName(), new C788600Upr(interfaceC788440Upb.LIZIZ(), listLIZ2));
                                            PredictElementType predictElementTypeLIZIZ = interfaceC788440Upb.LIZIZ();
                                            Object linkedHashSet = linkedHashMap9.get(predictElementTypeLIZIZ);
                                            if (linkedHashSet == null) {
                                                linkedHashSet = new LinkedHashSet();
                                                linkedHashMap9.put(predictElementTypeLIZIZ, linkedHashSet);
                                            }
                                            ((Set) linkedHashSet).addAll(listLIZ2);
                                        } else {
                                            listLIZ2 = null;
                                        }
                                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("策略 ");
                                        sb4.append(interfaceC788440Upb.getName());
                                        sb4.append(" 预测结果: ");
                                        sb4.append(listLIZ2);
                                        String strRelease2 = StringBuilderCache.release(sb4);
                                        hybridLogger2.getClass();
                                        HybridLogger.LIZIZ("PredictManager", strRelease2, null, null);
                                    }
                                    for (Map.Entry entry7 : linkedHashMap9.entrySet()) {
                                        PredictElementType predictElementType3 = (PredictElementType) entry7.getKey();
                                        Set set7 = (Set) entry7.getValue();
                                        Object obj4 = ((ConcurrentHashMap) PredictManager.LJII.getValue()).get(predictElementType3);
                                        if ((obj4 instanceof InterfaceC788620Upt) && (interfaceC788620Upt = (InterfaceC788620Upt) obj4) != null) {
                                            listLIZ = interfaceC788620Upt.LIZ(predictElementType3, CollectionsKt___CollectionsKt.toList(set7));
                                        } else {
                                            listLIZ = null;
                                        }
                                        HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("构建任务 ");
                                        sb5.append(predictElementType3.getTag());
                                        sb5.append(" 数量: ");
                                        if (listLIZ != null) {
                                            numValueOf = Integer.valueOf(listLIZ.size());
                                        } else {
                                            numValueOf = null;
                                        }
                                        sb5.append(numValueOf);
                                        String strRelease3 = StringBuilderCache.release(sb5);
                                        hybridLogger3.getClass();
                                        HybridLogger.LIZIZ("PredictManager", strRelease3, null, null);
                                        if (listLIZ != null) {
                                            Iterator it7 = listLIZ.iterator();
                                            while (it7.hasNext()) {
                                                C789530UrM.LIZ.LIZ((AbstractC789500UrJ) it7.next());
                                            }
                                        }
                                    }
                                    Map<PredictElementType, InterfaceC788570Upo> map5 = C788560Upn.LIZ;
                                    String currentSceneId = input.LIZ;
                                    Intrinsics.checkNotNullParameter(currentSceneId, "currentSceneId");
                                    C788560Upn.LIZIZ.put(currentSceneId, linkedHashMap8);
                                }
                                PredictManager.LJ = false;
                                PredictManager.LIZLLL = System.currentTimeMillis();
                            }
                        }
                    };
                    PredictManager.LIZJ = true;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Lazy lazy = SwitchCenter.LJJJ;
                long jLongValue2 = ((Number) lazy.getValue()).longValue();
                if (!PredictManager.LJ) {
                    long j2 = jCurrentTimeMillis - PredictManager.LIZLLL;
                    if (j2 >= jLongValue2) {
                        jLongValue = ((Number) lazy.getValue()).longValue();
                    } else {
                        jLongValue = jLongValue2 - j2;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("调度预测任务: isScheduled");
                    sb4.append(PredictManager.LJ);
                    sb4.append(", delay:");
                    sb4.append(jLongValue);
                    HybridLogger.LIZIZ("PredictManager", StringBuilderCache.release(sb4), null, null);
                    PredictManager.LJFF = c788460Upd;
                    PredictManager.LJ = true;
                    C789650UrY c789650UrY2 = C789660UrZ.LJI;
                    HandlerC789670Ura handlerC789670Ura = c789650UrY2.LIZ().LIZIZ;
                    if (handlerC789670Ura != null) {
                        Message message = new Message();
                        message.what = 7;
                        message.obj = PredictManager.LJFF;
                        handlerC789670Ura.sendMessageDelayed(message, jLongValue);
                    }
                    HandlerC789670Ura handlerC789670Ura2 = c789650UrY2.LIZ().LIZIZ;
                    if (handlerC789670Ura2 != null) {
                        Message message2 = new Message();
                        message2.what = 8;
                        message2.obj = PredictManager.LIZIZ;
                        handlerC789670Ura2.sendMessageDelayed(message2, jLongValue);
                    }
                } else {
                    PredictManager.LJFF = c788460Upd;
                }
            }
        }
        C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS544S0200000_19(scene, this, 3));
        C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS544S0200000_19(scene, (C790040UsB) objectRef, (Ref.ObjectRef<C785530Uku>) 4));
        C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS850S0100000_19(objectRef, (Ref.ObjectRef<C785530Uku>) 4));
        C790180UsP c790180UsP2 = (C790180UsP) this.LIZIZ.getValue();
        c790180UsP2.getClass();
        String str4 = scene.LIZ;
        c790180UsP2.LIZ = str4;
        c790180UsP2.put(str4, scene);
        this.LIZLLL = scene;
    }

    public final void LJII(final String sessionId, final String type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (LIZLLL() == null && !this.LJIIJJI) {
            LJI();
        }
        HandlerC789670Ura handlerC789670UraLIZLLL = LIZLLL();
        if (handlerC789670UraLIZLLL != null) {
            handlerC789670UraLIZLLL.post(new Runnable() { // from class: X.0UsN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LruCache) this.a.LJIIJ.getValue()).put(sessionId, type);
                }
            });
        }
    }

    public final void LJIIIZ(String str, String str2) {
        Pair<String, String> pairLIZ;
        HandlerC789670Ura handlerC789670UraLIZLLL;
        Lazy lazy = SwitchCenter.LIZ;
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            return;
        }
        if (!this.LJIIJJI) {
            LJI();
        }
        if (SwitchCenter.LIZ() && !this.LJIIL && (handlerC789670UraLIZLLL = LIZLLL()) != null) {
            Message message = new Message();
            message.what = 3;
            handlerC789670UraLIZLLL.sendMessage(message);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(str) && loaderUtil.isNotNullOrEmpty(str2) && !Intrinsics.areEqual(str, "unknown") && !Intrinsics.areEqual(str2, "null") && str2 != null && ((LruCache) this.LIZ.getValue()).get(str) == null && (pairLIZ = C790360Ush.LIZ(str2)) != null) {
                String strLIZ = AnonymousClass0277.LIZ(pairLIZ.getFirst(), pairLIZ.getSecond());
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendViewLoadEvent item: ");
                sb.append(strLIZ);
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieXSceneManager", strRelease, null, null);
                if (((Boolean) lazy.getValue()).booleanValue() && strLIZ != null) {
                    C790100UsH c790100UsH = new C790100UsH(strLIZ, System.currentTimeMillis(), str);
                    C790080UsF c790080UsF = (C790080UsF) this.LJI.getValue();
                    c790080UsF.getClass();
                    C790090UsG.LIZ("AnnieXSceneManager", new ALambdaS850S0100000_19(c790100UsH, 2));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c790080UsF.LIZJ == 0) {
                        c790080UsF.LIZJ = jCurrentTimeMillis;
                    }
                    c790080UsF.LIZLLL++;
                    c790080UsF.LIZIZ.add(c790100UsH);
                    HotUrlCache hotUrlCacheLIZJ = LIZJ();
                    if (hotUrlCacheLIZJ != null) {
                        synchronized (hotUrlCacheLIZJ) {
                            HotUrlCache$map$1 hotUrlCache$map$1 = hotUrlCacheLIZJ.LIZIZ;
                            hotUrlCache$map$1.put(strLIZ, Integer.valueOf(((Number) hotUrlCache$map$1.getOrDefault((Object) strLIZ, (Object) 0)).intValue() + 1));
                        }
                    }
                    C790130UsK c790130UsK = (C790130UsK) this.LJII.getValue();
                    c790130UsK.LIZ.clear();
                    c790130UsK.LIZIZ = 0L;
                    HandlerC789670Ura handlerC789670UraLIZLLL2 = LIZLLL();
                    if (handlerC789670UraLIZLLL2 != null) {
                        QmiHandler.removeMessages2(handlerC789670UraLIZLLL2, 2);
                    }
                    HandlerC789670Ura handlerC789670UraLIZLLL3 = LIZLLL();
                    if (handlerC789670UraLIZLLL3 != null) {
                        QmiHandler.removeMessages2(handlerC789670UraLIZLLL3, 1);
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1;
                    messageObtain.obj = c790100UsH;
                    HandlerC789670Ura handlerC789670UraLIZLLL4 = LIZLLL();
                    if (handlerC789670UraLIZLLL4 != null) {
                        handlerC789670UraLIZLLL4.sendMessageDelayed(messageObtain, ((Number) SwitchCenter.LJIIIZ.getValue()).longValue());
                    }
                    ((LruCache) this.LIZ.getValue()).put(str, strLIZ);
                }
            }
        }
    }
}
