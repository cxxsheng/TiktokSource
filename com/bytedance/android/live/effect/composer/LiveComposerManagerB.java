package com.bytedance.android.live.effect.composer;

import X.C0GD3;
import X.C1431610nFU;
import X.C1431860nFt;
import X.C1431890nFw;
import X.C1433560nId;
import X.C1433580nIf;
import X.C1434660nKP;
import X.C1434700nKT;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435430nLe;
import X.C1435470nLi;
import X.C1435480nLj;
import X.C1435520nLn;
import X.C1435700nM5;
import X.C1435730nM8;
import X.C1435750nMA;
import X.C1435760nMB;
import X.C1435850nMK;
import X.C1435870nMM;
import X.C1435880nMN;
import X.C1435900nMP;
import X.C1436050nMe;
import X.C1436560nNT;
import X.C289870BHq;
import X.C638600OuV;
import X.C638980Ov7;
import X.InterfaceC1425160n55;
import X.InterfaceC1428290nA8;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433650nIm;
import X.InterfaceC1433670nIo;
import X.InterfaceC1434160nJb;
import X.InterfaceC1435770nMC;
import X.InterfaceC1435890nMO;
import X.InterfaceC1435920nMR;
import X.InterfaceC1435930nMS;
import X.InterfaceC671050QDs;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import Y.AOSubscribeS49S1200000_9;
import android.os.Looper;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveCompanyUtil;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.composer.LiveComposerManagerB;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_ENABLE_VIDEO_MOCK_PUSH_STREAM;
import com.bytedance.android.livesdk.config.LIVE_CORE_PERFORMANCE_CALLBACK_LOG;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class LiveComposerManagerB implements ILiveEffectComposerManager {
    public static final /* synthetic */ int LJJJJI = 0;
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Lazy LIZIZ;
    public C1433580nIf LIZJ;
    public final LiveComposerRepelHelper LIZLLL;
    public final List<InterfaceC1435890nMO> LJ;
    public final List<InterfaceC1433670nIo> LJFF;
    public final List<C1435700nM5> LJI;
    public final List<C1435700nM5> LJII;
    public final ArrayList<C1435700nM5> LJIIIIZZ;
    public final Map<String, List<C1435700nM5>> LJIIIZ;
    public final ArrayList<String> LJIIJ;
    public final CopyOnWriteArrayList<C1435700nM5> LJIIJJI;
    public final Map<String, List<C1435700nM5>> LJIIL;
    public final CopyOnWriteArrayList<Pair<C1435700nM5, List<String>>> LJIILIIL;
    public final CopyOnWriteArrayList<C1435700nM5> LJIILJJIL;
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<String>> LJIILL;
    public final Map<String, List<Sticker>> LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final CompositeDisposable LJIJI;
    public long LJIJJ;
    public String LJIJJLI;
    public PthreadHandlerThreadV2 LJIL;
    public TransmitHandler LJJ;
    public boolean LJJI;
    public final List<Object> LJJIFFI;
    public Sticker LJJII;
    public boolean LJJIII;
    public RenderLogSendTask LJJIIJ;
    public final CompositeDisposable LJJIIJZLJL;
    public final List<InterfaceC1428290nA8> LJJIIZ;
    public long LJJIIZI;
    public final Map<String, Long> LJJIJ;
    public int LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public final List<String> LJJIJL;
    public final List<InterfaceC1434160nJb> LJJIJLIJ;
    public final List<InterfaceC671050QDs> LJJIL;
    public final List<C1433560nId> LJJIZ;
    public boolean LJJJ;
    public final List<String> LJJJI;
    public final Map<String, List<InterfaceC1435930nMS>> LJJJIL;
    public final C1434700nKT LJJJJ;

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final Sticker LLLZIIL() {
        return this.LJJII;
    }

    public final C1435730nM8 LJI() {
        return (C1435730nM8) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LJJJZ() {
        InterfaceC1435770nMC interfaceC1435770nMC;
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.LJJJZ();
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LJJL() {
        InterfaceC1435770nMC interfaceC1435770nMC;
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.LJJL();
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LJJLIIIIJ() {
        InterfaceC1435770nMC interfaceC1435770nMC;
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.LJJLIIIIJ();
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LJJLIIIJ() {
        InterfaceC1435770nMC interfaceC1435770nMC;
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.LJJLIIIJ();
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLZI() {
        ((C1435760nMB) this.LJIIZILJ.getValue()).LIZIZ(this.LJIILJJIL);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final boolean LLZILL() {
        if (this.LIZJ == null) {
            ALogger.e("LiveComposerManagerB", "config is null");
            return false;
        }
        return true;
    }

    public static boolean LJII() {
        Boolean value = LiveEffectSettings.LIVE_ENABLE_DISCRETE_SQLITE_OPERATION.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final Pair<Boolean, Boolean> LLLZZ() {
        List<Sticker> currentSticker = getCurrentSticker(C1431860nFt.LIZIZ);
        if (currentSticker.isEmpty()) {
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        Iterator<T> it = currentSticker.iterator();
        while (it.hasNext()) {
            if (!((Sticker) it.next()).isDoubleHandGesture()) {
                return new Pair<>(Boolean.TRUE, Boolean.FALSE);
            }
        }
        Boolean bool2 = Boolean.TRUE;
        return new Pair<>(bool2, bool2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1435700nM5> LLLLL() {
        /*
            r8 = this;
            java.util.List<X.0nM5> r2 = r8.LJII
            Y.AComparatorS78S0000000_25 r1 = new Y.AComparatorS78S0000000_25
            r0 = 6
            r1.<init>(r0)
            java.util.List r7 = kotlin.collections.CollectionsKt.sortedWith(r2, r1)
            java.util.Iterator r6 = r7.iterator()
        L10:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r5 = r6.next()
            X.0nM5 r5 = (X.C1435700nM5) r5
            java.lang.String r0 = r5.LJIIJJI
            int r0 = r0.length()
            if (r0 != 0) goto L10
            java.util.Map<java.lang.String, java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker>> r1 = r8.LJIILLIIL
            java.lang.String r0 = r5.LIZ
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L62
            java.util.Iterator r4 = r0.iterator()
        L36:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            java.lang.String r2 = r5.LIZIZ
            long r0 = r0.getId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L36
        L53:
            com.bytedance.android.livesdkapi.depend.model.Sticker r3 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r3
            if (r3 == 0) goto L62
            java.lang.String r0 = r3.getExtra()
            if (r0 == 0) goto L62
        L5d:
            r5.LJIIJJI = r0
            goto L10
        L60:
            r3 = 0
            goto L53
        L62:
            java.lang.String r0 = ""
            goto L5d
        L65:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LLLLL():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1435700nM5> LLLLLZIL() {
        /*
            r8 = this;
            java.util.List<X.0nM5> r2 = r8.LJI
            Y.AComparatorS78S0000000_25 r1 = new Y.AComparatorS78S0000000_25
            r0 = 5
            r1.<init>(r0)
            java.util.List r7 = kotlin.collections.CollectionsKt.sortedWith(r2, r1)
            java.util.Iterator r6 = r7.iterator()
        L10:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r5 = r6.next()
            X.0nM5 r5 = (X.C1435700nM5) r5
            java.lang.String r0 = r5.LJIIJJI
            int r0 = r0.length()
            if (r0 != 0) goto L10
            java.util.Map<java.lang.String, java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker>> r1 = r8.LJIILLIIL
            java.lang.String r0 = r5.LIZ
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L62
            java.util.Iterator r4 = r0.iterator()
        L36:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            java.lang.String r2 = r5.LIZIZ
            long r0 = r0.getId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L36
        L53:
            com.bytedance.android.livesdkapi.depend.model.Sticker r3 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r3
            if (r3 == 0) goto L62
            java.lang.String r0 = r3.getExtra()
            if (r0 == 0) goto L62
        L5d:
            r5.LJIIJJI = r0
            goto L10
        L60:
            r3 = 0
            goto L53
        L62:
            java.lang.String r0 = ""
            goto L5d
        L65:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LLLLLZIL():java.util.List");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLJLJLL() {
        List arrayList;
        List arrayList2;
        if (LiveEffectSettings.LIVE_ANCHOR_FIX_RESTART_STICKER_STATUS.getValue().booleanValue()) {
            CopyOnWriteArrayList<C1435700nM5> copyOnWriteArrayList = this.LJIILJJIL;
            List<C1435700nM5> list = this.LJI;
            ArrayList arrayList3 = new ArrayList();
            for (C1435700nM5 c1435700nM5 : list) {
                C1435700nM5 c1435700nM52 = c1435700nM5;
                C1433580nIf c1433580nIf = this.LIZJ;
                if (c1433580nIf == null || (arrayList2 = c1433580nIf.LIZIZ) == null) {
                    arrayList2 = new ArrayList();
                }
                if (arrayList2.contains(c1435700nM52.LIZ)) {
                    arrayList3.add(c1435700nM5);
                }
            }
            copyOnWriteArrayList.addAll(arrayList3);
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        for (C1435700nM5 c1435700nM53 : this.LJI) {
            if (!arrayList4.contains(c1435700nM53.LIZ)) {
                arrayList4.add(c1435700nM53.LIZ);
            }
        }
        Iterator<C1435700nM5> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            C1435700nM5 next = it.next();
            if (!arrayList4.contains(next.LIZ)) {
                List<C1435700nM5> list2 = this.LJI;
                Intrinsics.checkNotNull(next);
                ((ArrayList) list2).add(next);
            }
        }
        this.LJIIJJI.clear();
        CopyOnWriteArrayList<C1435700nM5> copyOnWriteArrayList2 = this.LJIIJJI;
        List<C1435700nM5> list3 = this.LJI;
        ArrayList arrayList5 = new ArrayList();
        for (C1435700nM5 c1435700nM54 : list3) {
            C1435700nM5 c1435700nM55 = c1435700nM54;
            C1433580nIf c1433580nIf2 = this.LIZJ;
            if (c1433580nIf2 == null || (arrayList = c1433580nIf2.LIZIZ) == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.contains(c1435700nM55.LIZ)) {
                arrayList5.add(c1435700nM54);
            }
        }
        copyOnWriteArrayList2.addAll(arrayList5);
        this.LJIILJJIL.addAll(this.LJIIJJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLLZZ() {
        float fFloatValue;
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            C1435700nM5 c1435700nM5 = (C1435700nM5) it.next();
            if (c1435700nM5.LJIIIZ) {
                List list = (List) ((HashMap) this.LJIILLIIL).get(c1435700nM5.LIZ);
                Sticker sticker = null;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((Sticker) next).getEffectId(), c1435700nM5.LIZIZ)) {
                            sticker = next;
                            break;
                        }
                    }
                    sticker = sticker;
                }
                Iterator it3 = ((CopyOnWriteArrayList) this.LJ).iterator();
                while (it3.hasNext()) {
                    InterfaceC1435890nMO interfaceC1435890nMO = (InterfaceC1435890nMO) it3.next();
                    if (interfaceC1435890nMO instanceof InterfaceC1425160n55) {
                        ((InterfaceC1425160n55) interfaceC1435890nMO).LIZIZ(sticker, c1435700nM5.LIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("restore_optimize", "")), true);
                    } else {
                        interfaceC1435890nMO.onChange(true, c1435700nM5.LIZ, sticker);
                    }
                }
                Iterator it4 = ((ArrayList) c1435700nM5.LJIIIIZZ).iterator();
                while (it4.hasNext()) {
                    C1435850nMK c1435850nMK = (C1435850nMK) it4.next();
                    Iterator it5 = ((ArrayList) this.LJFF).iterator();
                    while (it5.hasNext()) {
                        InterfaceC1433670nIo interfaceC1433670nIo = (InterfaceC1433670nIo) it5.next();
                        String str = c1435700nM5.LIZ;
                        String str2 = c1435850nMK.LIZ;
                        Float f = c1435850nMK.LIZIZ;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        interfaceC1433670nIo.LLILLL(str, sticker, str2, fFloatValue);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final Map<String, Map<String, Sticker>> getCurrentSticker() {
        Object next;
        Object next2;
        if (LJII()) {
            C1435730nM8 c1435730nM8LJI = LJI();
            c1435730nM8LJI.getClass();
            HashMap map = new HashMap();
            List<C1435700nM5> listLIZ = c1435730nM8LJI.LIZ.LIZ();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next3 = it.next();
                C1435700nM5 c1435700nM5 = (C1435700nM5) next3;
                if (((HashMap) c1435730nM8LJI.LIZIZ).containsKey(c1435700nM5.LIZ) && c1435700nM5.LJIIIZ) {
                    arrayList.add(next3);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1435700nM5 c1435700nM52 = (C1435700nM5) it2.next();
                if (!map.containsKey(c1435700nM52.LIZ)) {
                    map.put(c1435700nM52.LIZ, new HashMap());
                }
                Map map2 = (Map) map.get(c1435700nM52.LIZ);
                if (map2 == null) {
                    map2 = new HashMap();
                }
                if (!map2.containsKey(c1435700nM52.LIZIZ)) {
                    List list = (List) ((HashMap) c1435730nM8LJI.LIZIZ).get(c1435700nM52.LIZ);
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next2 = it3.next();
                                if (Intrinsics.areEqual(((Sticker) next2).getEffectId(), c1435700nM52.LIZIZ)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        Sticker sticker = (Sticker) next2;
                        if (sticker != null) {
                            map2.put(sticker.getEffectId(), sticker);
                        }
                    }
                }
            }
            return map;
        }
        HashMap map3 = new HashMap();
        List<C1435700nM5> list2 = this.LJI;
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = ((ArrayList) list2).iterator();
        while (it4.hasNext()) {
            Object next4 = it4.next();
            C1435700nM5 c1435700nM53 = (C1435700nM5) next4;
            if (((HashMap) this.LJIILLIIL).containsKey(c1435700nM53.LIZ) && c1435700nM53.LJIIIZ) {
                arrayList2.add(next4);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            C1435700nM5 c1435700nM54 = (C1435700nM5) it5.next();
            if (!map3.containsKey(c1435700nM54.LIZ)) {
                map3.put(c1435700nM54.LIZ, new HashMap());
            }
            Object obj = map3.get(c1435700nM54.LIZ);
            Intrinsics.checkNotNull(obj);
            Map map4 = (Map) obj;
            if (!map4.containsKey(c1435700nM54.LIZIZ)) {
                List list3 = (List) ((HashMap) this.LJIILLIIL).get(c1435700nM54.LIZ);
                if (list3 != null) {
                    Iterator it6 = list3.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            next = it6.next();
                            if (Intrinsics.areEqual(((Sticker) next).getEffectId(), c1435700nM54.LIZIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Sticker sticker2 = (Sticker) next;
                    if (sticker2 != null) {
                        String effectId = sticker2.getEffectId();
                        Intrinsics.checkNotNull(effectId);
                        map4.put(effectId, sticker2);
                    }
                }
            }
        }
        return map3;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLJ(InterfaceC671050QDs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJJIL).remove(listener);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLZLL(InterfaceC1435890nMO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.LJ).remove(listener);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLZ(String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        LJIIZILJ(true, "refresh_area", trace, null);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLZI(C1435520nLn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJJIJLIJ).add(listener);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLZ(InterfaceC1433650nIm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJFF).remove(listener);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final int LLZL(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        return this.LIZLLL.LIZIZ(panel);
    }

    public static boolean LJIILLIIL(C1431610nFU c1431610nFU) {
        if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue() && c1431610nFU != null && Intrinsics.areEqual(c1431610nFU.LIZJ, C1431860nFt.LIZJ)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LJJLI(SurfaceView surfaceView) {
        InterfaceC1435770nMC interfaceC1435770nMC;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.LJJLI(surfaceView);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLJJIJIIJIL(InterfaceC671050QDs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LJJIL).contains(listener)) {
            ((ArrayList) this.LJJIL).add(listener);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLL(InterfaceC1433650nIm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LJFF).contains(listener)) {
            ((ArrayList) this.LJFF).add(listener);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLZ(ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        Iterator it = ((ArrayList) this.LJJIZ).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final Map<Long, String> LLZIL(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LiveComposerRepelHelper liveComposerRepelHelper = this.LIZLLL;
        liveComposerRepelHelper.getClass();
        Map<Long, String> map = (Map) ((HashMap) liveComposerRepelHelper.LIZLLL).get(panel);
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLZLI(InterfaceC1435890nMO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((CopyOnWriteArrayList) this.LJ).contains(listener)) {
            ((CopyOnWriteArrayList) this.LJ).add(listener);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLZLZ(InterfaceC1428290nA8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        long j = this.LJJIIZI;
        if (j != 0) {
            listener.LIZ(j, this.LJJIJ);
        }
        if (!((ArrayList) this.LJJIIZ).contains(listener)) {
            ((ArrayList) this.LJJIIZ).add(listener);
        }
    }

    public final void LIZ(List<Sticker> list) {
        for (Sticker sticker : list) {
            if (LJII()) {
                LJI().LIZIZ(sticker, C1431860nFt.LJIIIZ);
            } else {
                Map<String, List<Sticker>> map = this.LJIILLIIL;
                String str = C1431860nFt.LJIIIZ;
                if (!((HashMap) map).containsKey(str)) {
                    ((HashMap) this.LJIILLIIL).put(str, new ArrayList());
                }
                List list2 = (List) ((HashMap) this.LJIILLIIL).get(str);
                if (list2 != null && !list2.contains(sticker)) {
                    list2.add(sticker);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLLZ(String newModeKey) {
        Intrinsics.checkNotNullParameter(newModeKey, "newModeKey");
        C1436560nNT<android.util.Pair<String, String>> c1436560nNT = InterfaceC1432320nGd.LJJJJZ;
        if (Intrinsics.areEqual(c1436560nNT.LIZ(this.LIZ).first, newModeKey)) {
            return;
        }
        Map<String, List<C1435700nM5>> map = this.LJIIL;
        Object obj = c1436560nNT.LIZ(this.LIZ).first;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LJI);
        map.put(obj, arrayList);
        this.LJIIJJI.clear();
        List list = (List) ((LinkedHashMap) this.LJIIL).get(newModeKey);
        if (list != null) {
            this.LJIIJJI.addAll(list);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final boolean LLLLLLLLL(Sticker sticker) {
        C1435700nM5 next;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Effect effect = sticker.getEffect();
        if (effect != null && effect.getEffectType() == 1 && !CollectionUtils.isEmpty(sticker.getSubStickers())) {
            List<Sticker> subStickers = sticker.getSubStickers();
            if (subStickers == null) {
                subStickers = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<Sticker> it = subStickers.iterator();
            while (it.hasNext()) {
                if (LLLLLLLLL(it.next())) {
                    return true;
                }
            }
        } else {
            List<C1434790nKc> composerConfigList = sticker.getComposerConfigList();
            Iterator<C1435700nM5> it2 = this.LJII.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(next.LIZIZ, sticker.getEffectId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1435700nM5 c1435700nM5 = next;
            if (c1435700nM5 == null || !c1435700nM5.LJIIIZ) {
                return false;
            }
            if (composerConfigList.isEmpty()) {
                return true;
            }
            Iterator<C1434790nKc> it3 = composerConfigList.iterator();
            while (it3.hasNext()) {
                Float fLLLZLL = LLLZLL(sticker.getEffectId(), it3.next().LJFF());
                if (fLLLZLL != null && fLLLZLL.floatValue() != 0.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLZIL(C1433580nIf config) {
        Looper looper;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZJ = config;
        if (LJII()) {
            C1435730nM8 c1435730nM8LJI = LJI();
            Collection arrayList = config.LIZIZ;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            c1435730nM8LJI.getClass();
            LiveComposerNodeListCache liveComposerNodeListCache = c1435730nM8LJI.LIZ;
            liveComposerNodeListCache.getClass();
            ((ArrayList) liveComposerNodeListCache.LIZJ).addAll(arrayList);
        }
        LLZLI(this.LJJJJ);
        if (!this.LJJI) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LiveComposerManagerB");
            this.LJIL = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LJIL;
            if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looper);
                QmiHandler.setName2(transmitHandler, "LiveComposerManagerB_initHandler_handler");
                this.LJJ = transmitHandler;
            }
            this.LJJI = true;
        }
        LIVE_ANCHOR_ENABLE_VIDEO_MOCK_PUSH_STREAM.INSTANCE.getValue().booleanValue();
        this.LJJIJIIJI = config.LIZIZ.size();
        if (config.LIZIZ.contains("beauty")) {
            this.LJJIJIIJI--;
        }
        if (config.LIZIZ.contains(C1431860nFt.LIZJ)) {
            this.LJJIJIIJI--;
        }
        this.LJJIJIL = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0020 A[SYNTHETIC] */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZL(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "panel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.LLZILL()
            if (r0 != 0) goto Lc
            return
        Lc:
            java.util.Map<java.lang.String, java.util.List<X.0nM5>> r0 = r6.LJIIIZ
            boolean r0 = r0.containsKey(r7)
            if (r0 == 0) goto L15
            return
        L15:
            java.util.concurrent.CopyOnWriteArrayList<X.0nM5> r0 = r6.LJIIJJI
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r5 = r0.iterator()
        L20:
            boolean r0 = r5.hasNext()
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L70
            java.lang.Object r1 = r5.next()
            r3 = r1
            X.0nM5 r3 = (X.C1435700nM5) r3
            java.lang.String r0 = r3.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L20
            java.lang.String r0 = X.C1431860nFt.LJIIIIZZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L58
            X.0nNT<java.lang.Boolean> r0 = X.InterfaceC1432320nGd.LIZLLL
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L4e:
            if (r0 == 0) goto L20
        L50:
            boolean r0 = r3.LJIIIZ
            if (r0 == 0) goto L20
            r2.add(r1)
            goto L20
        L58:
            java.lang.String r0 = "livebody"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L50
            X.0nNT<java.lang.Boolean> r0 = X.InterfaceC1432320nGd.LJIILLIIL
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L4e
        L70:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r2)
            java.util.Map<java.lang.String, java.util.List<X.0nM5>> r0 = r6.LJIIIZ
            r0.put(r7, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r6.LIZIZ(r1, r0, r3)
            long r2 = java.lang.System.currentTimeMillis()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.CURRENT_PREVIEW_START_TIME_V2
            r0.getClass()
            java.lang.Object r1 = X.C289870BHq.LIZIZ(r0)
            java.lang.String r0 = "getCommonValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            long r0 = r1.longValue()
            long r2 = r2 - r0
            X.C1436050nMe.LJIIL(r2, r7, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LLLZL(java.lang.String):void");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final List<Sticker> getCurrentSticker(String panel) {
        List list;
        Object next;
        List list2;
        Object next2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (LJII()) {
            C1435730nM8 c1435730nM8LJI = LJI();
            c1435730nM8LJI.getClass();
            HashMap map = new HashMap();
            if (!((HashMap) c1435730nM8LJI.LIZIZ).containsKey(panel)) {
                return CollectionsKt___CollectionsKt.toList(map.values());
            }
            List<C1435700nM5> listLIZ = c1435730nM8LJI.LIZ.LIZ();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next3 = it.next();
                C1435700nM5 c1435700nM5 = (C1435700nM5) next3;
                if (Intrinsics.areEqual(c1435700nM5.LIZ, panel)) {
                    if (((HashMap) c1435730nM8LJI.LIZIZ).containsKey(c1435700nM5.LIZ) && c1435700nM5.LJIIIZ) {
                        arrayList.add(next3);
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1435700nM5 c1435700nM52 = (C1435700nM5) it2.next();
                if (!map.containsKey(c1435700nM52.LIZIZ) && (list2 = (List) ((HashMap) c1435730nM8LJI.LIZIZ).get(panel)) != null) {
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (Intrinsics.areEqual(((Sticker) next2).getEffectId(), c1435700nM52.LIZIZ)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    Sticker sticker = (Sticker) next2;
                    if (sticker != null) {
                        map.put(sticker.getEffectId(), sticker);
                    }
                }
            }
            return CollectionsKt___CollectionsKt.toList(map.values());
        }
        HashMap map2 = new HashMap();
        if (!((HashMap) this.LJIILLIIL).containsKey(panel)) {
            return CollectionsKt___CollectionsKt.toList(map2.values());
        }
        List<C1435700nM5> list3 = this.LJI;
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = ((ArrayList) list3).iterator();
        while (it4.hasNext()) {
            Object next4 = it4.next();
            C1435700nM5 c1435700nM53 = (C1435700nM5) next4;
            if (Intrinsics.areEqual(c1435700nM53.LIZ, panel)) {
                if (((HashMap) this.LJIILLIIL).containsKey(c1435700nM53.LIZ) && c1435700nM53.LJIIIZ) {
                    arrayList2.add(next4);
                }
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            C1435700nM5 c1435700nM54 = (C1435700nM5) it5.next();
            if (!map2.containsKey(c1435700nM54.LIZIZ) && (list = (List) ((HashMap) this.LJIILLIIL).get(panel)) != null) {
                Iterator it6 = list.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (Intrinsics.areEqual(((Sticker) next).getEffectId(), c1435700nM54.LIZIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Sticker sticker2 = (Sticker) next;
                if (sticker2 != null) {
                    map2.put(sticker2.getEffectId(), sticker2);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(map2.values());
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void release(boolean z) {
        C1433580nIf c1433580nIf;
        InterfaceC1435770nMC interfaceC1435770nMC;
        List arrayList;
        if (z && C1435430nLe.LIZ(this.LIZ).LIZLLL()) {
            ((LinkedHashMap) this.LJIIIZ).clear();
            ((CopyOnWriteArrayList) this.LJ).clear();
            ((ArrayList) this.LJFF).clear();
            this.LIZJ = null;
            this.LIZLLL.LJ(true);
            this.LJIJI.clear();
            if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue()) {
                this.LJJIIJZLJL.clear();
                this.LJJIIJ = null;
            }
            this.LJJIIZI = 0L;
            ((LinkedHashMap) this.LJJIJ).clear();
            this.LJJIJIIJIL = false;
            ((ArrayList) this.LJJIIZ).clear();
            ((ArrayList) this.LJJIJLIJ).clear();
            ((ArrayList) this.LJJIL).clear();
            ((ArrayList) this.LJJIZ).clear();
            ((LinkedHashMap) this.LJJJIL).clear();
            return;
        }
        this.LJJIJIL = true;
        if (!LLZILL()) {
            return;
        }
        if (!LJII()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (it.hasNext()) {
                C1435700nM5 c1435700nM5 = (C1435700nM5) it.next();
                if (!arrayList2.contains(c1435700nM5.LIZ)) {
                    arrayList2.add(c1435700nM5.LIZ);
                }
            }
            Iterator<C1435700nM5> it2 = this.LJIIJJI.iterator();
            while (it2.hasNext()) {
                C1435700nM5 next = it2.next();
                if (!arrayList2.contains(next.LIZ)) {
                    List<C1435700nM5> list = this.LJI;
                    Intrinsics.checkNotNull(next);
                    ((ArrayList) list).add(next);
                }
            }
            this.LJIIJJI.clear();
            CopyOnWriteArrayList<C1435700nM5> copyOnWriteArrayList = this.LJIIJJI;
            List<C1435700nM5> list2 = this.LJI;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = ((ArrayList) list2).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                C1435700nM5 c1435700nM52 = (C1435700nM5) next2;
                C1433580nIf c1433580nIf2 = this.LIZJ;
                if (c1433580nIf2 == null || (arrayList = c1433580nIf2.LIZIZ) == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.contains(c1435700nM52.LIZ)) {
                    arrayList3.add(next2);
                }
            }
            copyOnWriteArrayList.addAll(arrayList3);
        }
        ((LinkedHashMap) this.LJIIIZ).clear();
        C1433580nIf c1433580nIf3 = this.LIZJ;
        if (c1433580nIf3 != null && c1433580nIf3.LIZJ != null) {
            if (c1433580nIf3 != null) {
                try {
                    InterfaceC1435770nMC interfaceC1435770nMC2 = c1433580nIf3.LIZJ;
                    if (interfaceC1435770nMC2 != null) {
                        interfaceC1435770nMC2.LIZLLL(new String[0]);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ef.com13.liv685", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("LiveComposerManagerB", th);
                }
            }
            C1433580nIf c1433580nIf4 = this.LIZJ;
            if (c1433580nIf4 != null && (interfaceC1435770nMC = c1433580nIf4.LIZJ) != null) {
                interfaceC1435770nMC.hide();
            }
        }
        if (LJII()) {
            LiveComposerNodeListCache liveComposerNodeListCache = LJI().LIZ;
            Iterator it4 = ((ArrayList) liveComposerNodeListCache.LIZIZ).iterator();
            while (it4.hasNext()) {
                ((C1435700nM5) it4.next()).LJIIJ = false;
            }
            C1435750nMA c1435750nMA = (C1435750nMA) liveComposerNodeListCache.LIZ.getValue();
            c1435750nMA.getClass();
            c1435750nMA.LJI("", true);
            c1435750nMA.b.post(c1435750nMA.d);
            c1435750nMA.LJI("onSQLiteHelperClose", false);
        } else {
            ((ArrayList) this.LJI).clear();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.LJIILLIIL);
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0nM4
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0124  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 501
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1435690nM4.run():void");
                }
            });
            ((HashMap) this.LJIILLIIL).clear();
        }
        C1433580nIf c1433580nIf5 = this.LIZJ;
        if (c1433580nIf5 != null && c1433580nIf5.LJFF) {
            this.LJJII = null;
        }
        if (LiveEffectSettings.LIVE_ENABLE_STICKER_DATA_PRE_LOAD_OPTIMIZE.getValue().booleanValue() && (c1433580nIf = this.LIZJ) != null && c1433580nIf.LJFF && !this.LJJJ) {
            InterfaceC1432320nGd.LIZJ.LIZJ(this.LIZ, Boolean.FALSE);
        }
        this.LJJJ = false;
        ((CopyOnWriteArrayList) this.LJ).clear();
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJII).clear();
        this.LJIIIIZZ.clear();
        this.LIZJ = null;
        this.LIZLLL.LJ(false);
        this.LJIJI.clear();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJIL;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
        TransmitHandler transmitHandler = this.LJJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = false;
        if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue()) {
            this.LJJIIJZLJL.clear();
            this.LJJIIJ = null;
        }
        this.LJJIIZI = 0L;
        ((LinkedHashMap) this.LJJIJ).clear();
        this.LJJIJIIJIL = false;
        ((ArrayList) this.LJJIIZ).clear();
        ((ArrayList) this.LJJIJLIJ).clear();
        ((ArrayList) this.LJJIL).clear();
        ((ArrayList) this.LJJIZ).clear();
        ((LinkedHashMap) this.LJJJIL).clear();
        this.LJIIJ.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x03ec, code lost:
    
        r12 = r2.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03ee, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r11 = new X.C1435850nMK(r5);
        r11.LIZIZ = java.lang.Float.valueOf(r17);
        ((java.util.ArrayList) r12).add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x042c, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0240, code lost:
    
        r12 = r2.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0242, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r8 = new X.C1435850nMK(r5);
        r8.LIZIZ = java.lang.Float.valueOf(r17);
        ((java.util.ArrayList) r12).add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x025c, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0263, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.b.a.l.ef.com13.LiveEffectComposerSQLiteHelper", "gcom6nodli", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0266, code lost:
    
        com.bytedance.android.live.core.log.ALogger.e("LiveComposerSQLiteHelper", r5);
        r27 = r27;
        r29 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x026b, code lost:
    
        if (r13 != null) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0272, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0274, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0275, code lost:
    
        if (r13 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0277, code lost:
    
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x027a, code lost:
    
        throw r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0476 A[LOOP:7: B:163:0x0470->B:165:0x0476, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0441 A[EXC_TOP_SPLITTER, PHI: r13 r27 r29
      0x0441: PHI (r13v1 android.database.Cursor) = 
      (r13v2 android.database.Cursor)
      (r13v3 android.database.Cursor)
      (r13v3 android.database.Cursor)
      (r13v3 android.database.Cursor)
     binds: [B:143:0x043f, B:120:0x0414, B:121:0x0416, B:124:0x041e] A[DONT_GENERATE, DONT_INLINE]
      0x0441: PHI (r27v11 ??) = (r27v28 ??), (r27v29 ??), (r27v30 ??), (r27v31 ??) binds: [B:143:0x043f, B:120:0x0414, B:121:0x0416, B:124:0x041e] A[DONT_GENERATE, DONT_INLINE]
      0x0441: PHI (r29v9 ??) = (r29v27 ??), (r29v28 ??), (r29v29 ??), (r29v30 ??) binds: [B:143:0x043f, B:120:0x0414, B:121:0x0416, B:124:0x041e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ea  */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v12 */
    /* JADX WARN: Type inference failed for: r27v13 */
    /* JADX WARN: Type inference failed for: r27v14, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r27v15 */
    /* JADX WARN: Type inference failed for: r27v16 */
    /* JADX WARN: Type inference failed for: r27v17 */
    /* JADX WARN: Type inference failed for: r27v18 */
    /* JADX WARN: Type inference failed for: r27v19 */
    /* JADX WARN: Type inference failed for: r27v2, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r27v20 */
    /* JADX WARN: Type inference failed for: r27v21 */
    /* JADX WARN: Type inference failed for: r27v22 */
    /* JADX WARN: Type inference failed for: r27v23, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r27v24 */
    /* JADX WARN: Type inference failed for: r27v25 */
    /* JADX WARN: Type inference failed for: r27v28 */
    /* JADX WARN: Type inference failed for: r27v29 */
    /* JADX WARN: Type inference failed for: r27v30 */
    /* JADX WARN: Type inference failed for: r27v31 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v11 */
    /* JADX WARN: Type inference failed for: r29v12, types: [java.lang.String, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r29v13 */
    /* JADX WARN: Type inference failed for: r29v14 */
    /* JADX WARN: Type inference failed for: r29v15 */
    /* JADX WARN: Type inference failed for: r29v16 */
    /* JADX WARN: Type inference failed for: r29v17 */
    /* JADX WARN: Type inference failed for: r29v18 */
    /* JADX WARN: Type inference failed for: r29v19 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v20 */
    /* JADX WARN: Type inference failed for: r29v21, types: [java.lang.String, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r29v22 */
    /* JADX WARN: Type inference failed for: r29v23 */
    /* JADX WARN: Type inference failed for: r29v24 */
    /* JADX WARN: Type inference failed for: r29v25 */
    /* JADX WARN: Type inference failed for: r29v26 */
    /* JADX WARN: Type inference failed for: r29v27 */
    /* JADX WARN: Type inference failed for: r29v28 */
    /* JADX WARN: Type inference failed for: r29v29 */
    /* JADX WARN: Type inference failed for: r29v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r29v30 */
    /* JADX WARN: Type inference failed for: r29v4, types: [java.lang.String, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r2v23, types: [X.0nKT] */
    /* JADX WARN: Type inference failed for: r2v96, types: [X.0nME] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveComposerManagerB(com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r40) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.<init>(com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type):void");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void removeCurrentPanelSticker(String panel, String trace) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(trace, "trace");
        LLLLLLL(panel, trace, null);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLJIL(final String panel, final InterfaceC1435920nMR listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TransmitHandler transmitHandler = this.LJJ;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0nMI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final InterfaceC1435920nMR interfaceC1435920nMR = listener;
                    final LiveComposerManagerB liveComposerManagerB = this;
                    final String str = panel;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0nMJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1435920nMR interfaceC1435920nMR2 = interfaceC1435920nMR;
                            List<String> listEmptyList = (CopyOnWriteArrayList) liveComposerManagerB.LJIILL.get(str);
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            interfaceC1435920nMR2.LIZ(listEmptyList);
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLLIL(String panel, C1431890nFw listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List list = (List) ((LinkedHashMap) this.LJJJIL).get(panel);
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLZLLIL(String key, String path) {
        InterfaceC1435770nMC interfaceC1435770nMC;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.LJIIIZ(Boolean.TRUE, key, path);
        }
    }

    public static boolean LJIIIIZZ(List list, List list2) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (list2.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                return true;
            }
        }
        return false;
    }

    public static final void LJIILL(final LiveComposerManagerB liveComposerManagerB, final String str) {
        if (LiveEffectSettings.LIVE_EFFECT_ENABLE_START_LIVE_RESTORE_OPTIMIZE.getValue().booleanValue()) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0nMG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveComposerManagerB liveComposerManagerB2 = this.a;
                    List listEmptyList = (List) ((LinkedHashMap) liveComposerManagerB2.LJIIIZ).get(str);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    liveComposerManagerB2.LJIIJ(new StringBuilder(), listEmptyList);
                }
            });
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0nMD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJ.put(str, Long.valueOf(System.currentTimeMillis()));
                int size = this.a.LJJIJ.size();
                LiveComposerManagerB liveComposerManagerB2 = this.a;
                if (size == liveComposerManagerB2.LJJIJIIJI && !liveComposerManagerB2.LJJIJIIJIL) {
                    liveComposerManagerB2.LJJIJIIJIL = true;
                    liveComposerManagerB2.LJJIIZI = System.currentTimeMillis();
                    LiveComposerManagerB liveComposerManagerB3 = this.a;
                    Iterator<InterfaceC1428290nA8> it = liveComposerManagerB3.LJJIIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(liveComposerManagerB3.LJJIIZI, liveComposerManagerB3.LJJIJ);
                    }
                }
            }
        });
        final C1435470nLi c1435470nLiLJ = C1435430nLe.LIZIZ(liveComposerManagerB.LIZ).LJ();
        if (c1435470nLiLJ.LIZ()) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0nL4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (c1435470nLiLJ.LJFF()) {
                        C1435060nL3 c1435060nL3 = InterfaceC1435140nLB.LIZ;
                        c1435060nL3.getClass();
                        if (C1435060nL3.LIZIZ.contains(str) || Intrinsics.areEqual(str, C1431860nFt.LIZ)) {
                            if (!((ArrayList) liveComposerManagerB.LJJIJL).contains(str)) {
                                ((ArrayList) liveComposerManagerB.LJJIJL).add(str);
                                c1435060nL3.getClass();
                                if (((ArrayList) liveComposerManagerB.LJJIJL).size() == C1435060nL3.LIZJ) {
                                    Iterator it = ((ArrayList) liveComposerManagerB.LJJIJLIJ).iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC1434160nJb) it.next()).LIZ();
                                    }
                                    ((ArrayList) liveComposerManagerB.LJJIJLIJ).clear();
                                    ((ArrayList) liveComposerManagerB.LJJIJL).clear();
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLILLIL(String panel, C1431890nFw listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((LinkedHashMap) this.LJJJIL).get(panel) == null) {
            this.LJJJIL.put(panel, new ArrayList());
        }
        List<InterfaceC1435930nMS> list = (List) ((LinkedHashMap) this.LJJJIL).get(panel);
        if (list == null) {
            return;
        }
        if (!list.contains(listener)) {
            list.add(listener);
        }
        this.LJJJIL.put(panel, list);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLZLLLI(String panel, String effectId) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        for (Sticker sticker : getCurrentSticker(panel)) {
            if (Intrinsics.areEqual(sticker.getEffectId(), effectId)) {
                LJIILIIL(panel, sticker, "WishFinishGestureWidget_removeGesture");
            }
        }
    }

    public final int LJIIJ(StringBuilder sb, List list) {
        int iLJ;
        InterfaceC1435770nMC interfaceC1435770nMC;
        if (!list.isEmpty()) {
            System.currentTimeMillis();
        }
        LJIJI(list, false);
        Map<ILiveEffectComposerManager.EffectInstanceType, String[]> map = C1434810nKe.LJ(list, true).LIZ;
        sb.append(" addComposerNodes [");
        int i = 0;
        for (Map.Entry<ILiveEffectComposerManager.EffectInstanceType, String[]> entry : map.entrySet()) {
            ILiveEffectComposerManager.EffectInstanceType key = entry.getKey();
            String[] value = entry.getValue();
            if (value.length != 0) {
                C1433580nIf c1433580nIf = this.LIZJ;
                if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
                    iLJ = interfaceC1435770nMC.LJ(value, key);
                } else {
                    iLJ = -1;
                }
                i += iLJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(", ");
                sb2.append(key);
                sb2.append(": size_");
                sb2.append(value.length);
                sb2.append(" result_");
                sb2.append(iLJ);
                sb2.append(" ,");
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        sb.append(" ];");
        return i;
    }

    public final void LJIJI(List<C1435700nM5> list, boolean z) {
        Object next;
        boolean z2;
        InterfaceC1435770nMC interfaceC1435770nMC;
        C1433580nIf c1433580nIf;
        InterfaceC1435770nMC interfaceC1435770nMC2;
        if (C1435900nMP.LIZ.getValue().LIZIZ()) {
            C1433580nIf c1433580nIf2 = this.LIZJ;
            int i = 1;
            if (c1433580nIf2 != null && c1433580nIf2.LJII) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1435700nM5) next).LIZ, C1431860nFt.LIZJ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1435700nM5 c1435700nM5 = (C1435700nM5) next;
                if (c1435700nM5 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z) {
                    if (z2 && (c1433580nIf = this.LIZJ) != null && (interfaceC1435770nMC2 = c1433580nIf.LIZJ) != null) {
                        interfaceC1435770nMC2.LIZ(0);
                        return;
                    }
                    return;
                }
                if (z2 && c1435700nM5 != null) {
                    if (!C1435900nMP.LIZ.getValue().LIZ() && c1435700nM5.LJIILIIL < 7) {
                        i = 0;
                    }
                    C1433580nIf c1433580nIf3 = this.LIZJ;
                    if (c1433580nIf3 != null && (interfaceC1435770nMC = c1433580nIf3.LIZJ) != null) {
                        interfaceC1435770nMC.LIZ(i);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        r9.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        r5.add(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList LJFF(com.bytedance.android.livesdkapi.depend.model.Sticker r10, java.util.List r11) {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.addAll(r11)
            java.util.List r0 = r10.getComposerConfigList()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r0.iterator()
        L15:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r7 = r8.next()
            r5 = r7
            X.0nKc r5 = (X.C1434790nKc) r5
            java.util.Iterator r4 = r6.iterator()
        L26:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r3 = r4.next()
            r2 = r3
            X.0nMK r2 = (X.C1435850nMK) r2
            java.lang.String r1 = r2.LIZ
            java.lang.String r0 = r5.LJFF()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L26
            java.lang.Float r0 = r2.LIZIZ
            if (r0 == 0) goto L26
            if (r3 != 0) goto L15
        L45:
            r9.add(r7)
            goto L15
        L49:
            java.util.Iterator r4 = r9.iterator()
        L4d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r3 = r4.next()
            X.0nKc r3 = (X.C1434790nKc) r3
            java.util.Iterator r2 = r6.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r2.next()
            X.0nMK r0 = (X.C1435850nMK) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = r3.LJFF()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L62
            r2.remove()
            goto L62
        L7e:
            X.0nMK r1 = new X.0nMK
            java.lang.String r0 = r3.LJFF()
            r1.<init>(r0)
            int r0 = r3.LIZ()
            float r0 = X.C1434810nKe.LIZLLL(r3, r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.LIZIZ = r0
            r6.add(r1)
            goto L4d
        L99:
            java.util.ArrayList r0 = r10.getUpdateKeys()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        La6:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lcf
            java.lang.Object r3 = r4.next()
            java.util.Iterator r2 = r6.iterator()
        Lb4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0nMK r0 = (X.C1435850nMK) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lb4
            if (r1 != 0) goto La6
        Lcb:
            r5.add(r3)
            goto La6
        Lcf:
            java.util.Iterator r2 = r5.iterator()
        Ld3:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le8
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            X.0nMK r0 = new X.0nMK
            r0.<init>(r1)
            r6.add(r0)
            goto Ld3
        Le8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LJFF(com.bytedance.android.livesdkapi.depend.model.Sticker, java.util.List):java.util.ArrayList");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLIL(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        Iterator it = ((ArrayList) this.LJJIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC671050QDs) it.next()).qg(msg, effectInstanceType);
        }
        if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue() && msg.LIZ == 17 && effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.DEFAULT && msg.LIZIZ == 10) {
            RenderLogSendTask renderLogSendTask = this.LJJIIJ;
            if (renderLogSendTask != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!renderLogSendTask.LJII) {
                    Disposable disposable = renderLogSendTask.LJI;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    renderLogSendTask.LIZIZ.LJIIIZ = jCurrentTimeMillis;
                    renderLogSendTask.LJ(0);
                }
            }
            this.LJJIIJ = null;
        }
        if (msg.LIZ == 17 && msg.LIZIZ == 10) {
            if (LIVE_CORE_PERFORMANCE_CALLBACK_LOG.INSTANCE.getValue().getEnable()) {
                RxBus.LIZJ().LIZ(new Object() { // from class: X.0OuW
                });
            }
            LiveCompanyUtil.INSTANCE.getClass();
            if (C1435870nMM.LIZ.getValue().booleanValue()) {
                ALogger.i("ttlive_live_company", "finishBeauty");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MTS:setScene:109/");
                sb.append(C1435880nMN.LIZ.getValue());
                LiveCompanyUtil.LIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final Float LLLZLL(String effectId, String tag) {
        Object next;
        C1435700nM5 c1435700nM5;
        C1435700nM5 next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LJII()) {
            C1435730nM8 c1435730nM8LJI = LJI();
            c1435730nM8LJI.getClass();
            LiveComposerNodeListCache liveComposerNodeListCache = c1435730nM8LJI.LIZ;
            liveComposerNodeListCache.getClass();
            Iterator it = ((ArrayList) liveComposerNodeListCache.LIZIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next4 = it.next();
                    if (Intrinsics.areEqual(((C1435700nM5) next4).LIZIZ, effectId)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            c1435700nM5 = (C1435700nM5) next4;
            if (c1435700nM5 == null) {
                return null;
            }
        } else {
            Iterator it2 = ((ArrayList) this.LJI).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C1435700nM5) next).LIZIZ, effectId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1435700nM5 = (C1435700nM5) next;
            if (c1435700nM5 == null) {
                Iterator<C1435700nM5> it3 = this.LJIIJJI.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (Intrinsics.areEqual(next2.LIZIZ, effectId)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                c1435700nM5 = next2;
                if (c1435700nM5 == null) {
                    return null;
                }
            }
        }
        Iterator it4 = ((ArrayList) c1435700nM5.LJIIIIZZ).iterator();
        while (true) {
            if (it4.hasNext()) {
                next3 = it4.next();
                if (Intrinsics.areEqual(((C1435850nMK) next3).LIZ, tag)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        C1435850nMK c1435850nMK = (C1435850nMK) next3;
        if (c1435850nMK == null) {
            return null;
        }
        return c1435850nMK.LIZIZ;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void refresh(boolean z, String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (z) {
            this.LJIIIIZZ.clear();
            ((ArrayList) this.LJII).clear();
            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_START_LIVE_RESTORE_OPTIMIZE.getValue().booleanValue() && C638980Ov7.LIZ.getValue().intValue() > 0) {
                for (Map.Entry entry : ((LinkedHashMap) this.LJIIIZ).entrySet()) {
                    if (!((Collection) entry.getValue()).isEmpty()) {
                        LIZIZ((List) entry.getValue(), new StringBuilder(), true);
                        String str = (String) entry.getKey();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        PluginProperty<Long> pluginProperty = LivePluginProperties.CURRENT_PREVIEW_START_TIME_V2;
                        pluginProperty.getClass();
                        Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
                        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
                        C1436050nMe.LJIIL(jCurrentTimeMillis - ((Number) objLIZIZ).longValue(), str, true);
                    }
                }
            }
        }
        LJIIZILJ(false, "refresh", trace, null);
    }

    public final void LJIIIZ(Map<String, ? extends List<String>> map, Map<String, ? extends List<String>> map2) {
        if (map.isEmpty() && map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.LJJJIL).entrySet()) {
            String str = (String) entry.getKey();
            List<InterfaceC1435930nMS> list = (List) entry.getValue();
            List listEmptyList = (List) ((LinkedHashMap) map).get(str);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List listEmptyList2 = (List) ((LinkedHashMap) map2).get(str);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty() || !listEmptyList2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    List list2 = (List) ((HashMap) this.LJIILLIIL).get(str);
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (Intrinsics.areEqual(((Sticker) next).getEffectId(), obj)) {
                                    if (next != null) {
                                        arrayList.add(next);
                                    }
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listEmptyList2) {
                    List list3 = (List) ((HashMap) this.LJIILLIIL).get(str);
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (Intrinsics.areEqual(((Sticker) next2).getEffectId(), obj2)) {
                                    if (next2 != null) {
                                        arrayList2.add(next2);
                                    }
                                }
                            }
                        }
                    }
                }
                for (InterfaceC1435930nMS interfaceC1435930nMS : list) {
                    if (!arrayList.isEmpty()) {
                        interfaceC1435930nMS.LIZ(str, arrayList, false);
                    }
                    if (!arrayList2.isEmpty()) {
                        interfaceC1435930nMS.LIZ(str, arrayList2, true);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLLL(String panel, String trace, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(trace, "trace");
        LJIIJJI(panel, trace, map, false);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
        InterfaceC1435770nMC interfaceC1435770nMC;
        C1433580nIf c1433580nIf = this.LIZJ;
        if (c1433580nIf != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            return interfaceC1435770nMC.setStickerPaths(strArr, iArr, str);
        }
        return 0;
    }

    public final void LJIILIIL(String panel, Sticker sticker, String trace) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(trace, "trace");
        LJIIL(panel, sticker, true, trace, null, false);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLZL(String panel, Sticker sticker, Sticker sticker2) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LLLLLZ(panel, sticker, sticker2, "EffectLiveBroadcastActivityProxy_changeSelectSticker_select", null, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void addCurrentSticker(String panel, Sticker sticker, String trace) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(trace, "trace");
        LLLZZIL(panel, sticker, trace, null, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void removeCurrentSticker(String panel, Sticker sticker, String trace) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(trace, "trace");
        LJIILIIL(panel, sticker, trace);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final Disposable LLLLLLJ(String panel, String effectId, C0GD3 c0gd3) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C1435480nLj c1435480nLjLIZIZ = C1435430nLe.LIZIZ(this.LIZ).LIZIZ();
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS49S1200000_9(c1435480nLjLIZIZ, effectId, c0gd3, 0)).flatMap(new AFunctionS463S0100000_30((Function1) new ALambdaS253S0300000_30(c1435480nLjLIZIZ, this, c0gd3, 26), 26)).observeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, panel, c0gd3, 6), 357), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(79), 357));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJILLL(X.C638600OuV r10, com.bytedance.android.live.effect.api.ILiveEffectComposerManager.EffectInstanceType r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r7 = "effectInstanceType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r7)
            java.lang.String r3 = "trace"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            X.0nIf r0 = r9.LIZJ
            if (r0 == 0) goto L66
            X.0nMC r0 = r0.LIZJ
            if (r0 == 0) goto L66
            boolean r1 = r0.isInit()
            r0 = 1
            if (r1 != r0) goto L66
        L1e:
            java.lang.String r8 = "ttlive_anchor_prefix_send_effect_msg"
            r1 = 0
            java.lang.String r2 = "arg3"
            java.lang.String r4 = "arg2"
            java.lang.String r5 = "arg1"
            java.lang.String r6 = "msgType"
            if (r0 != 0) goto L68
            X.0aa5 r1 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r8, r1, r1, r1)
            r0 = 1000(0x3e8, float:1.401E-42)
            r1.LJIILIIL(r0)
            java.lang.String r0 = r11.name()
            r1.LJIIIIZZ(r0, r7)
            int r0 = r10.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIIIIZZ(r0, r6)
            int r0 = r10.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIIIIZZ(r0, r5)
            int r0 = r10.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIIIIZZ(r0, r4)
            java.lang.String r0 = r10.LIZLLL
            r1.LJIIIIZZ(r0, r2)
            r1.LJIIIIZZ(r12, r3)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
            r0.LIZ()
            return
        L66:
            r0 = 0
            goto L1e
        L68:
            X.0nIf r0 = r9.LIZJ
            if (r0 == 0) goto L73
            X.0nMC r0 = r0.LIZJ
            if (r0 == 0) goto L73
            r0.LIZIZ(r10, r11)
        L73:
            X.0aa5 r1 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r8, r1, r1, r1)
            java.lang.String r0 = r11.name()
            r1.LJIIIIZZ(r0, r7)
            int r0 = r10.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIIIIZZ(r0, r6)
            int r0 = r10.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIIIIZZ(r0, r5)
            int r0 = r10.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJIIIIZZ(r0, r4)
            java.lang.String r0 = r10.LIZLLL
            r1.LJIIIIZZ(r0, r2)
            r1.LJIIIIZZ(r12, r3)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
            r0.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LLJILLL(X.0OuV, com.bytedance.android.live.effect.api.ILiveEffectComposerManager$EffectInstanceType, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r1 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        LJIILL(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (r3.LJIIJJI.isEmpty() != false) goto L29;
     */
    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLJI(final java.lang.String r4, final java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect> r5, final kotlin.jvm.functions.Function1<? super com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Boolean> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "originpanel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "allSticker"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "isDownload"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = X.C1431860nFt.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L30
            java.lang.String r0 = X.C1431860nFt.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L30
            java.lang.String r0 = X.C1431860nFt.LJIIJJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L29
            java.lang.String r4 = X.C1431860nFt.LIZ
        L29:
            boolean r0 = r3.LLZILL()
            if (r0 != 0) goto L33
            return
        L30:
            java.lang.String r4 = X.C1431860nFt.LIZJ
            goto L29
        L33:
            X.0nIf r0 = r3.LIZJ
            if (r0 == 0) goto L3b
            java.util.List<java.lang.String> r0 = r0.LIZIZ
            if (r0 != 0) goto L40
        L3b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L40:
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto L47
            return
        L47:
            boolean r0 = LJII()
            if (r0 == 0) goto L74
            X.0nM8 r0 = r3.LJI()
            com.bytedance.android.live.effect.composer.LiveComposerNodeListCache r0 = r0.LIZ
            java.util.List<X.0nM5> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L5b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0nM5 r0 = (X.C1435700nM5) r0
            boolean r0 = r0.LJIIJ
            r0 = r0 ^ 1
            if (r0 == 0) goto L5b
            if (r1 != 0) goto L7d
        L70:
            LJIILL(r3, r4)
            return
        L74:
            java.util.concurrent.CopyOnWriteArrayList<X.0nM5> r0 = r3.LJIIJJI
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7d
            goto L70
        L7d:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r3.LJJ
            if (r1 == 0) goto L89
            X.0nM7 r0 = new X.0nM7
            r0.<init>()
            r1.post(r0)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LLLLJI(java.lang.String, java.util.List, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c8, code lost:
    
        r0 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(java.util.List<X.C1435700nM5> r20, java.lang.StringBuilder r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LIZIZ(java.util.List, java.lang.StringBuilder, boolean):int");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLLLLLL(String panel, HashMap map, boolean z, String trace) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(trace, "trace");
        LJIIJJI(panel, trace, map, z);
    }

    public final void LJIIJJI(String panel, String str, HashMap map, boolean z) {
        ArrayList arrayList;
        Object next;
        Object next2;
        if (LJII()) {
            C1435730nM8 c1435730nM8LJI = LJI();
            c1435730nM8LJI.getClass();
            Intrinsics.checkNotNullParameter(panel, "panel");
            LiveComposerNodeListCache liveComposerNodeListCache = c1435730nM8LJI.LIZ;
            liveComposerNodeListCache.getClass();
            List<C1435700nM5> list = liveComposerNodeListCache.LIZIZ;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next3 = it.next();
                C1435700nM5 c1435700nM5 = (C1435700nM5) next3;
                if (Intrinsics.areEqual(c1435700nM5.LIZ, panel) && c1435700nM5.LJIIJ) {
                    arrayList2.add(next3);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C1435700nM5 c1435700nM52 = (C1435700nM5) it2.next();
                List list2 = (List) ((HashMap) c1435730nM8LJI.LIZIZ).get(c1435700nM52.LIZ);
                if (list2 != null) {
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (Intrinsics.areEqual(((Sticker) next2).getEffectId(), c1435700nM52.LIZIZ)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                } else {
                    next2 = null;
                }
                arrayList.add(next2);
            }
        } else {
            List<C1435700nM5> list3 = this.LJI;
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = ((ArrayList) list3).iterator();
            while (it4.hasNext()) {
                Object next4 = it4.next();
                if (Intrinsics.areEqual(((C1435700nM5) next4).LIZ, panel)) {
                    arrayList3.add(next4);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                C1435700nM5 c1435700nM53 = (C1435700nM5) it5.next();
                List list4 = (List) ((HashMap) this.LJIILLIIL).get(c1435700nM53.LIZ);
                if (list4 != null) {
                    Iterator it6 = list4.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            next = it6.next();
                            if (Intrinsics.areEqual(((Sticker) next).getEffectId(), c1435700nM53.LIZIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                } else {
                    next = null;
                }
                arrayList.add(next);
            }
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            Sticker sticker = (Sticker) it7.next();
            if (sticker != null) {
                LJIIL(panel, sticker, true, str, map, z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:244:0x06a7, code lost:
    
        r15 = r12.LJ().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x06b3, code lost:
    
        if (r15.hasNext() == false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x06b5, code lost:
    
        r13 = r15.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x06c7, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(((X.C1435850nMK) r13).LIZ(), 0.0f)) == false) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x06c9, code lost:
    
        if (r13 == null) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x06cb, code lost:
    
        if (r16 == null) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x06d7, code lost:
    
        if (r28.LJJJI.contains(r12.LIZLLL()) == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x06e3, code lost:
    
        if ((!r12.LJ().isEmpty()) == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x06e5, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0667, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.bytedance.android.live.effect.composer.LiveComposerManagerB] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJIIZILJ(boolean r29, java.lang.String r30, java.lang.String r31, X.C1431610nFU r32) {
        /*
            Method dump skipped, instructions count: 1981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LJIIZILJ(boolean, java.lang.String, java.lang.String, X.0nFU):void");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLLLZIL(String panel, Sticker sticker, String tag, float f, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        LJIJJ(this, panel, sticker, tag, f, effectInstanceType, null, null, 128);
    }

    public final void LJIILJJIL(final String str, Effect effect, final String str2, List<String> list, Function1<? super Effect, Boolean> function1) {
        Iterable iterable;
        Object next;
        if (LJII()) {
            iterable = LJI().LIZ.LIZIZ;
        } else {
            iterable = this.LJIIJJI;
        }
        Iterator it = iterable.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1435700nM5 c1435700nM5 = (C1435700nM5) next;
                if (!function1.invoke(effect).booleanValue()) {
                    if (Intrinsics.areEqual(c1435700nM5.LIZJ, effect.getResourceId()) || list.contains(c1435700nM5.LIZIZ)) {
                        this.LJIILIIL.add(new Pair<>(c1435700nM5, list));
                        if (c1435700nM5.LJIIIZ) {
                            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.LJIILL.get(str);
                            if (copyOnWriteArrayList == null) {
                                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                            }
                            copyOnWriteArrayList.add(c1435700nM5.LIZJ);
                            this.LJIILL.put(str, copyOnWriteArrayList);
                        }
                    }
                } else if (Intrinsics.areEqual(c1435700nM5.LIZJ, effect.getResourceId()) || list.contains(c1435700nM5.LIZIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final C1435700nM5 c1435700nM52 = (C1435700nM5) next;
        if (c1435700nM52 != null) {
            final Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable(this) { // from class: X.0nKG
                public CallbackRunnable _d_p;
                public final /* synthetic */ LiveComposerManagerB d;

                {
                    this.d = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object next2;
                    float fFloatValue;
                    C1479200oUF c1479200oUF = C1479200oUF.LIZ;
                    long jLJFF = C1479200oUF.LJFF("restore_effect_total_in_room");
                    String str3 = str2;
                    LiveComposerManagerB liveComposerManagerB = this.d;
                    String str4 = str;
                    C1435700nM5 c1435700nM53 = c1435700nM52;
                    Sticker sticker = stickerLIZIZ;
                    Intrinsics.checkNotNull(sticker);
                    sticker.setParentResId(str3);
                    Iterator it2 = ((ArrayList) c1435700nM53.LJIIIIZZ).iterator();
                    while (it2.hasNext()) {
                        sticker.getUpdateKeys().add(((C1435850nMK) it2.next()).LIZ);
                    }
                    Iterator it3 = ((ArrayList) c1435700nM53.LJIIIIZZ).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (((C1435850nMK) next2).LIZIZ != null) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (next2 != null) {
                        liveComposerManagerB.LIZLLL(str4, sticker, false, c1435700nM53.LJIIIZ, Long.valueOf(c1435700nM53.LJI), "_restoreEffect", c1435700nM53.LJIIL, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")), null);
                        List<C1435850nMK> list2 = c1435700nM53.LJIIIIZZ;
                        ArrayList arrayList = new ArrayList();
                        Iterator it4 = ((ArrayList) list2).iterator();
                        while (it4.hasNext()) {
                            Object next3 = it4.next();
                            if (((C1435850nMK) next3).LIZIZ != null) {
                                arrayList.add(next3);
                            }
                        }
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            C1435850nMK c1435850nMK = (C1435850nMK) it5.next();
                            String str5 = c1435850nMK.LIZ;
                            Float f = c1435850nMK.LIZIZ;
                            if (f != null) {
                                fFloatValue = f.floatValue();
                            } else {
                                fFloatValue = 0.0f;
                            }
                            LiveComposerManagerB.LJIJJ(liveComposerManagerB, str4, sticker, str5, fFloatValue, c1435700nM53.LJIIL, Long.valueOf(c1435700nM53.LJI), MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")), 64);
                        }
                    } else {
                        boolean z = c1435700nM53.LJIIIZ;
                        liveComposerManagerB.LIZLLL(str4, sticker, z, z, Long.valueOf(c1435700nM53.LJI), "_restoreEffect", c1435700nM53.LJIIL, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")), null);
                    }
                    C1479200oUF c1479200oUF2 = C1479200oUF.LIZ;
                    C1479200oUF.LJI(jLJFF, "restore_effect_total_in_room");
                }
            });
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLZIL(String panel, Sticker sticker, String tag, float f, ILiveEffectComposerManager.EffectInstanceType effectInstanceType, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        LJIJJ(this, panel, sticker, tag, f, effectInstanceType, null, map, 64);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLZZIL(final String panel, final Sticker sticker, final String trace, final HashMap<String, String> map, final C1431610nFU c1431610nFU, final ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nKH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(panel, sticker, true, true, null, trace, effectInstanceType, map, c1431610nFU);
                }
            });
        } else {
            LIZLLL(panel, sticker, true, true, null, trace, effectInstanceType, map, c1431610nFU);
        }
    }

    public final void LJIIL(String panel, Sticker sticker, boolean z, String str, HashMap<String, String> map, boolean z2) {
        Object next;
        List arrayList;
        C1433580nIf c1433580nIf;
        InterfaceC1435770nMC interfaceC1435770nMC;
        List arrayList2;
        C1433580nIf c1433580nIf2;
        Sticker sticker2;
        if (!LLZILL()) {
            return;
        }
        if (Intrinsics.areEqual(panel, C1431860nFt.LIZJ) && (c1433580nIf2 = this.LIZJ) != null && c1433580nIf2.LJI && (sticker2 = this.LJJII) != null && sticker.getId() == sticker2.getId()) {
            this.LJJII = null;
        }
        if (LJII()) {
            C1435700nM5 c1435700nM5LIZJ = LJI().LIZJ(sticker);
            if (c1435700nM5LIZJ == null) {
                return;
            }
            C1435730nM8 c1435730nM8LJI = LJI();
            c1435730nM8LJI.getClass();
            c1435730nM8LJI.LIZ.LIZIZ(c1435700nM5LIZJ);
            C1433580nIf c1433580nIf3 = this.LIZJ;
            if (c1433580nIf3 == null || (arrayList2 = c1433580nIf3.LJ) == null) {
                arrayList2 = new ArrayList();
            }
            if (arrayList2.contains(c1435700nM5LIZJ.LIZ)) {
                c1435700nM5LIZJ.LJIIIZ = false;
                LJI().LIZ(c1435700nM5LIZJ);
            }
        } else {
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1435700nM5) next).LIZIZ, sticker.getEffectId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1435700nM5 c1435700nM5 = (C1435700nM5) next;
            if (c1435700nM5 == null) {
                return;
            }
            ((ArrayList) this.LJI).remove(c1435700nM5);
            if (!z2) {
                C1433580nIf c1433580nIf4 = this.LIZJ;
                if (c1433580nIf4 == null || (arrayList = c1433580nIf4.LJ) == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.contains(c1435700nM5.LIZ)) {
                    c1435700nM5.LJIIIZ = false;
                    ((ArrayList) this.LJI).add(c1435700nM5);
                }
            }
        }
        this.LIZLLL.LJFF(false, panel, sticker);
        if (z) {
            LJIIZILJ(false, "remove_sticker", str + '_' + sticker.getEffectId(), null);
            Intrinsics.checkNotNullParameter(panel, "panel");
            if (Intrinsics.areEqual(panel, C1431860nFt.LIZJ) && (c1433580nIf = this.LIZJ) != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
                interfaceC1435770nMC.resetFrameCostStatistics();
            }
        }
        Iterator it2 = ((CopyOnWriteArrayList) this.LJ).iterator();
        while (it2.hasNext()) {
            InterfaceC1435890nMO interfaceC1435890nMO = (InterfaceC1435890nMO) it2.next();
            if (interfaceC1435890nMO instanceof InterfaceC1425160n55) {
                ((InterfaceC1425160n55) interfaceC1435890nMO).LIZIZ(sticker, panel, map, false);
            } else {
                interfaceC1435890nMO.onChange(false, panel, sticker);
            }
        }
    }

    public static final void LJIJ(String str, String str2, Ref.IntRef intRef, LiveComposerManagerB liveComposerManagerB, List<C1435700nM5> list, List<C1435700nM5> list2, StringBuilder sb) {
        String string;
        int i = intRef.element;
        liveComposerManagerB.getClass();
        SettingKey<Boolean> settingKey = LiveEffectSettings.LIVE_EFFECT_ENABLE_ZERO_VALUE_RESOURCE_OPTIMIZE;
        String string2 = "";
        if (!settingKey.getValue().booleanValue()) {
            string = "";
        } else {
            string = list.toString();
        }
        if (settingKey.getValue().booleanValue()) {
            string2 = list2.toString();
        }
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        C1436050nMe.LJIILL(i, null, str, str2, "", string, string2, LiveAudienceAvatarConfig.DEFAULT, string3);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveEffectComposerManager
    public final void LLLLLZ(String panel, Sticker sticker, Sticker sticker2, String trace, HashMap<String, String> map, C1431610nFU c1431610nFU, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Long lValueOf;
        C1433580nIf c1433580nIf;
        InterfaceC1435770nMC interfaceC1435770nMC;
        boolean z;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (!LLZILL()) {
            return;
        }
        if (sticker != null) {
            LJIIL(panel, sticker, false, trace, map, false);
        }
        if (sticker2 != null) {
            LIZLLL(panel, sticker2, false, true, null, trace, effectInstanceType, map, null);
        } else if (sticker == null) {
            return;
        }
        if (c1431610nFU != null) {
            if (sticker2 != null) {
                z = true;
            } else {
                z = false;
            }
            c1431610nFU.LIZ = z;
        }
        StringBuilder sb = StringBuilderCache.get();
        Long lValueOf2 = null;
        if (sticker != null) {
            lValueOf = Long.valueOf(sticker.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("_to_");
        if (sticker2 != null) {
            lValueOf2 = Long.valueOf(sticker2.getId());
        }
        sb.append(lValueOf2);
        LJIIZILJ(false, "replace_sticker", StringBuilderCache.release(sb), c1431610nFU);
        if (Intrinsics.areEqual(panel, C1431860nFt.LIZJ) && (c1433580nIf = this.LIZJ) != null && (interfaceC1435770nMC = c1433580nIf.LIZJ) != null) {
            interfaceC1435770nMC.resetFrameCostStatistics();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(com.bytedance.android.live.effect.composer.LiveComposerManagerB r18, java.lang.String r19, com.bytedance.android.livesdkapi.depend.model.Sticker r20, java.lang.String r21, float r22, com.bytedance.android.live.effect.api.ILiveEffectComposerManager.EffectInstanceType r23, java.lang.Long r24, java.util.HashMap r25, int r26) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LJIJJ(com.bytedance.android.live.effect.composer.LiveComposerManagerB, java.lang.String, com.bytedance.android.livesdkapi.depend.model.Sticker, java.lang.String, float, com.bytedance.android.live.effect.api.ILiveEffectComposerManager$EffectInstanceType, java.lang.Long, java.util.HashMap, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5  */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.bytedance.android.live.effect.composer.LiveComposerManagerB] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r26, com.bytedance.android.livesdkapi.depend.model.Sticker r27, boolean r28, boolean r29, java.lang.Long r30, java.lang.String r31, com.bytedance.android.live.effect.api.ILiveEffectComposerManager.EffectInstanceType r32, java.util.HashMap<java.lang.String, java.lang.String> r33, X.C1431610nFU r34) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.LIZLLL(java.lang.String, com.bytedance.android.livesdkapi.depend.model.Sticker, boolean, boolean, java.lang.Long, java.lang.String, com.bytedance.android.live.effect.api.ILiveEffectComposerManager$EffectInstanceType, java.util.HashMap, X.0nFU):void");
    }
}
