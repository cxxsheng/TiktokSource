package com.bytedance.android.livesdk.dynamicstrategy.impl;

import O.O;
import X.AbstractC1620380s9x;
import X.C1594080rTX;
import X.C1620000s9L;
import X.C1620030s9O;
import X.C1620270s9m;
import X.C1620290s9o;
import X.C1620310s9q;
import X.C1620320s9r;
import X.C1620340s9t;
import X.C1620350s9u;
import X.C1620370s9w;
import X.C1620390s9y;
import X.C1620460sA5;
import X.C1620480sA7;
import X.C1620490sA8;
import X.C1620650sAO;
import X.C1J8I;
import X.C515530K3o;
import X.C944720aaB;
import X.InterfaceC1620250s9k;
import X.InterfaceC1620430sA2;
import X.InterfaceC1620440sA3;
import X.InterfaceC1620450sA4;
import X.InterfaceC1620620sAL;
import X.InterfaceC1620630sAM;
import X.InterfaceC1620640sAN;
import X.InterfaceC1620680sAR;
import Y.AActionS415S0200000_32;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.MutableProperty;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor;
import com.bytedance.android.livesdk.dynamicstrategy.impl.nfa.EventCepNfa;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public abstract class AbsDynamicStrategyContext extends ViewModel implements IDynamicStrategyContext {
    public static volatile C1620310s9q g;
    public final String a;
    public final C1620350s9u b;
    public final C1620310s9q c;
    public final Map<String, PropertyOwner<C1594080rTX>> d;
    public final CompositeDisposable e;
    public volatile boolean f;

    public abstract List<AbstractC1620380s9x<? extends Object>> al1();

    public abstract InterfaceC1620630sAM bl1(String str);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() throws JSONException {
        super.onCleared();
        this.e.clear();
        String roomId = this.a;
        String contextTag = String.valueOf(hashCode());
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(contextTag, "contextTag");
        C1620030s9O.LJI("DynamicStrategy_room_context", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "destroy"), TuplesKt.to("room_id", roomId), TuplesKt.to("context_tag", contextTag)));
        C1620320s9r c1620320s9r = this.b.LIZIZ;
        long j = c1620320s9r.LJI;
        if (j > 0) {
            long j2 = (c1620320s9r.LJII / j) + 1;
            if (j2 > 0) {
                String roomId2 = this.a;
                String contextTag2 = String.valueOf(hashCode());
                Intrinsics.checkNotNullParameter(roomId2, "roomId");
                Intrinsics.checkNotNullParameter(contextTag2, "contextTag");
                C1620030s9O.LJI("DynamicStrategy_cost", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "strategy execute"), TuplesKt.to("room_id", roomId2), TuplesKt.to("context_tag", contextTag2), TuplesKt.to("cost", String.valueOf(j2))));
                C944720aaB c944720aaBLIZ = DynamicStrategyMonitor.LIZ(DynamicStrategyMonitor.Event.StrategyExecuteCost);
                c944720aaBLIZ.LJII(j2);
                c944720aaBLIZ.LIZ().LIZ();
            }
        }
        C1620350s9u c1620350s9u = this.b;
        c1620350s9u.LIZJ = null;
        Iterator<C1620390s9y> itLIZ = c1620350s9u.LIZ.LIZ();
        while (itLIZ.hasNext()) {
            AbstractC1620380s9x<Object> abstractC1620380s9x = itLIZ.next().LIZIZ;
            abstractC1620380s9x.a = null;
            abstractC1620380s9x.LJ();
        }
        Iterator<C1J8I> itLJFF = c1620350s9u.LIZ.LJFF();
        if (!itLJFF.hasNext()) {
            Iterator<C1620480sA7> itLJ = c1620350s9u.LIZ.LJ();
            while (itLJ.hasNext()) {
                itLJ.next().LIZIZ.onDestroy();
            }
            C1620340s9t c1620340s9t = c1620350s9u.LIZ;
            c1620340s9t.LIZ.clear();
            c1620340s9t.LIZIZ.clear();
            c1620340s9t.LIZJ.clear();
            C1620320s9r c1620320s9r2 = c1620350s9u.LIZIZ;
            c1620320s9r2.LJFF = null;
            ((ConcurrentHashMap) c1620320s9r2.LIZIZ).clear();
            c1620320s9r2.LJ.clear();
            ((ConcurrentHashMap) c1620320s9r2.LIZJ).clear();
            ((ConcurrentHashMap) c1620320s9r2.LIZLLL).clear();
            C1620310s9q c1620310s9q = this.c;
            Collection<HashMap<String, InterfaceC1620440sA3>> collectionValues = c1620310s9q.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((HashMap) it.next()).clear();
            }
            c1620310s9q.LIZIZ.clear();
            c1620310s9q.LIZJ.clear();
            c1620310s9q.LJI.clear();
            C1620650sAO c1620650sAO = c1620310s9q.LJFF;
            c1620650sAO.LIZIZ.clear();
            Disposable disposable = c1620650sAO.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            c1620650sAO.LIZLLL = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Room(");
            sb.append(c1620650sAO.LIZ);
            sb.append(") NfaTimerManager release");
            C1620270s9m.LIZLLL(StringBuilderCache.release(sb));
            c1620310s9q.LJ.clear();
            C515530K3o.a.getClass();
            ArrayList arrayList = (ArrayList) C515530K3o.b;
            arrayList.remove(c1620310s9q);
            if (arrayList.isEmpty()) {
                MiddlewareLiveLogger.inst().removeSendLogFilter(C515530K3o.class);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Room(");
            sb2.append(c1620310s9q.LIZ);
            sb2.append(") NfaManager release");
            String info = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(info, "info");
            ALogger.i("StrategyCepNfa", info);
            return;
        }
        itLJFF.next().getClass();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onInit() {
        for (AbstractC1620380s9x<? extends Object> factor : al1()) {
            Yk1(factor, "context init");
            final C1620350s9u c1620350s9u = this.b;
            c1620350s9u.getClass();
            Intrinsics.checkNotNullParameter(factor, "factor");
            final C1620460sA5 c1620460sA5 = new C1620460sA5(factor.LIZIZ(), factor.LIZ());
            C1620390s9y c1620390s9y = new C1620390s9y(c1620460sA5, factor, new InterfaceC1620640sAN<Object>() { // from class: X.0s9z
                @Override // X.InterfaceC1620640sAN
                public final void update(Object state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    c1620350s9u.LIZIZ.LIZJ(state, c1620460sA5.LIZ);
                }
            });
            C1620340s9t c1620340s9t = c1620350s9u.LIZ;
            c1620340s9t.getClass();
            c1620340s9t.LIZ.put(c1620390s9y.LIZ.LIZ, c1620390s9y);
            InterfaceC1620620sAL interfaceC1620620sAL = c1620340s9t.LIZLLL;
            if (interfaceC1620620sAL != null) {
                interfaceC1620620sAL.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c1620390s9y.LIZ));
            }
        }
        String roomId = this.a;
        String contextTag = String.valueOf(hashCode());
        C1620350s9u c1620350s9u2 = this.b;
        c1620350s9u2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<C1620390s9y> itLIZ = c1620350s9u2.LIZ.LIZ();
        while (itLIZ.hasNext()) {
            arrayList.add(itLIZ.next().LIZ);
        }
        C1620350s9u c1620350s9u3 = this.b;
        c1620350s9u3.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1J8I> itLJFF = c1620350s9u3.LIZ.LJFF();
        while (itLJFF.hasNext()) {
            itLJFF.next().getClass();
            arrayList2.add(null);
        }
        C1620350s9u c1620350s9u4 = this.b;
        c1620350s9u4.getClass();
        ArrayList arrayList3 = new ArrayList();
        Iterator<C1620480sA7> itLJ = c1620350s9u4.LIZ.LJ();
        while (itLJ.hasNext()) {
            arrayList3.add(itLJ.next().LIZ);
        }
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(contextTag, "contextTag");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("action", "create");
        pairArr[1] = TuplesKt.to("room_id", roomId);
        pairArr[2] = TuplesKt.to("context_tag", contextTag);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1620460sA5 c1620460sA52 = (C1620460sA5) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1620460sA52.LIZ);
            sb.append('|');
            sb.append(c1620460sA52.LIZIZ);
            arrayList4.add(StringBuilderCache.release(sb));
        }
        pairArr[3] = TuplesKt.to("factor", CollectionsKt___CollectionsKt.toList(arrayList4));
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((C1620000s9L) it2.next()).LIZIZ());
        }
        pairArr[4] = TuplesKt.to(Scene.SCENE_SERVICE, CollectionsKt___CollectionsKt.toList(arrayList5));
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            InterfaceC1620450sA4 interfaceC1620450sA4 = (InterfaceC1620450sA4) it3.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(interfaceC1620450sA4.LIZLLL());
            sb2.append('|');
            sb2.append(interfaceC1620450sA4.LJ());
            arrayList6.add(StringBuilderCache.release(sb2));
        }
        pairArr[5] = TuplesKt.to("strategy", CollectionsKt___CollectionsKt.toList(arrayList6));
        C1620030s9O.LJI("DynamicStrategy_room_context", MapsKt__MapsKt.mutableMapOf(pairArr));
        C1620350s9u c1620350s9u5 = this.b;
        C1620320s9r c1620320s9r = c1620350s9u5.LIZIZ;
        c1620320s9r.LJIIIIZZ = true;
        Iterator<C1620390s9y> itLIZ2 = c1620320s9r.LIZ.LIZ();
        while (itLIZ2.hasNext()) {
            C1620460sA5<Object> c1620460sA53 = itLIZ2.next().LIZ;
            ((ConcurrentHashMap) c1620320s9r.LIZIZ).put(c1620460sA53.LIZ, c1620460sA53.LIZIZ);
        }
        Iterator<C1J8I> itLJFF2 = c1620320s9r.LIZ.LJFF();
        if (!itLJFF2.hasNext()) {
            Iterator<C1620480sA7> itLJ2 = c1620320s9r.LIZ.LJ();
            while (itLJ2.hasNext()) {
                C1620370s9w c1620370s9wLJ = c1620320s9r.LJ(itLJ2.next().LIZ);
                if (c1620370s9wLJ != null) {
                    C1620030s9O.LJ(c1620370s9wLJ.LIZ, c1620370s9wLJ.LIZIZ, c1620370s9wLJ.LIZJ, c1620370s9wLJ.LIZLLL);
                }
            }
            c1620320s9r.LIZ.LIZJ(c1620320s9r.LJIIIZ);
            c1620350s9u5.LIZIZ.LJFF = c1620350s9u5;
            Iterator<C1620390s9y> itLIZ3 = c1620350s9u5.LIZ.LIZ();
            while (itLIZ3.hasNext()) {
                C1620390s9y next = itLIZ3.next();
                AbstractC1620380s9x<Object> abstractC1620380s9x = next.LIZIZ;
                InterfaceC1620640sAN wrapper = next.LIZJ;
                abstractC1620380s9x.getClass();
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                abstractC1620380s9x.a = wrapper;
                abstractC1620380s9x.LIZLLL();
            }
            Iterator<C1J8I> itLJFF3 = c1620350s9u5.LIZ.LJFF();
            if (!itLJFF3.hasNext()) {
                Iterator<C1620480sA7> itLJ3 = c1620350s9u5.LIZ.LJ();
                while (itLJ3.hasNext()) {
                    C1620480sA7 next2 = itLJ3.next();
                    String name = next2.LIZ.LIZLLL();
                    C1620320s9r c1620320s9r2 = c1620350s9u5.LIZIZ;
                    c1620320s9r2.getClass();
                    Intrinsics.checkNotNullParameter(name, "name");
                    C1594080rTX c1594080rTX = (C1594080rTX) ((ConcurrentHashMap) c1620320s9r2.LIZLLL).get(name);
                    if (c1594080rTX == null) {
                        c1594080rTX = new C1594080rTX(next2.LIZ.LIZJ(), true);
                    }
                    next2.LIZIZ.LIZIZ(c1594080rTX);
                }
                this.c.LIZLLL();
                for (Map.Entry entry : ((ConcurrentHashMap) this.b.LIZIZ.LIZLLL).entrySet()) {
                    this.d.put(entry.getKey(), new PropertyOwner(entry.getValue()));
                }
                this.b.LIZJ = new ALambdaS969S0100000_32(this, 14);
                return;
            }
            itLJFF3.next().getClass();
            throw null;
        }
        itLJFF2.next().getClass();
        throw null;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext
    public final PropertyOwner<C1594080rTX> ZK0(String name) {
        InterfaceC1620630sAM interfaceC1620630sAMBl1;
        Intrinsics.checkNotNullParameter(name, "name");
        PropertyOwner<C1594080rTX> propertyOwner = (PropertyOwner) ((LinkedHashMap) this.d).get(name);
        if (propertyOwner == null && (interfaceC1620630sAMBl1 = bl1(name)) != null) {
            Zk1(name, interfaceC1620630sAMBl1);
            return (PropertyOwner) ((LinkedHashMap) this.d).get(name);
        }
        return propertyOwner;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext
    public final void ca1(List<? extends InterfaceC1620630sAM> strategies) {
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        for (InterfaceC1620630sAM interfaceC1620630sAM : strategies) {
            Zk1(interfaceC1620630sAM.getStrategy().LIZLLL(), interfaceC1620630sAM);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(strategies, 10));
        Iterator<T> it = strategies.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1620630sAM) it.next()).getStrategy().LIZLLL());
        }
        C1620030s9O.LIZ(O.C("upsert strategies: ", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList)));
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext
    public final void Uk0(List<? extends AbstractC1620380s9x<? extends Object>> factors) {
        Intrinsics.checkNotNullParameter(factors, "factors");
        Iterator<T> it = factors.iterator();
        while (it.hasNext()) {
            Yk1((AbstractC1620380s9x) it.next(), "upsert factor");
        }
        if (!factors.isEmpty()) {
            final C1620350s9u c1620350s9u = this.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(factors, 10));
            Iterator<T> it2 = factors.iterator();
            while (it2.hasNext()) {
                AbstractC1620380s9x abstractC1620380s9x = (AbstractC1620380s9x) it2.next();
                final C1620460sA5 c1620460sA5 = new C1620460sA5(abstractC1620380s9x.LIZIZ(), abstractC1620380s9x.LIZ());
                InterfaceC1620640sAN<Object> interfaceC1620640sAN = new InterfaceC1620640sAN<Object>() { // from class: X.0sA0
                    @Override // X.InterfaceC1620640sAN
                    public final void update(Object state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        c1620350s9u.LIZIZ.LIZJ(state, c1620460sA5.LIZ);
                    }
                };
                Intrinsics.checkNotNull(abstractC1620380s9x, "null cannot be cast to non-null type com.bytedance.android.livesdk.dynamicstrategy.api.DynamicFactor<kotlin.Any>");
                arrayList.add(new C1620390s9y(c1620460sA5, abstractC1620380s9x, interfaceC1620640sAN));
            }
            C1620340s9t c1620340s9t = c1620350s9u.LIZ;
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C1620390s9y c1620390s9y = (C1620390s9y) it3.next();
                c1620340s9t.LIZ.put(c1620390s9y.LIZ.LIZ, c1620390s9y);
            }
            InterfaceC1620620sAL interfaceC1620620sAL = c1620340s9t.LIZLLL;
            if (interfaceC1620620sAL != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((C1620390s9y) it4.next()).LIZ);
                }
                interfaceC1620620sAL.LIZ(arrayList2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(factors, 10));
        Iterator<T> it5 = factors.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((AbstractC1620380s9x) it5.next()).LIZIZ());
        }
        C1620030s9O.LIZ(O.C("upsert factors: ", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList3)));
    }

    public AbsDynamicStrategyContext(String roomId, IDynamicStrategyContext.Scope scope) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = roomId;
        this.b = new C1620350s9u();
        this.c = new C1620310s9q(roomId);
        this.d = new LinkedHashMap();
        this.e = new CompositeDisposable();
    }

    public final void Zk1(String name, InterfaceC1620630sAM strategy) {
        InterfaceC1620450sA4 interfaceC1620450sA4;
        C1620350s9u c1620350s9u = this.b;
        c1620350s9u.getClass();
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        InterfaceC1620450sA4 strategy2 = strategy.getStrategy();
        C1620340s9t c1620340s9t = c1620350s9u.LIZ;
        C1620480sA7 c1620480sA7 = new C1620480sA7(strategy2, strategy);
        c1620340s9t.getClass();
        c1620340s9t.LIZJ.put(c1620480sA7.LIZ.LIZLLL(), c1620480sA7);
        C1620350s9u c1620350s9u2 = this.b;
        c1620350s9u2.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        C1620340s9t c1620340s9t2 = c1620350s9u2.LIZ;
        c1620340s9t2.getClass();
        C1620480sA7 c1620480sA72 = c1620340s9t2.LIZJ.get(name);
        if (c1620480sA72 != null && (interfaceC1620450sA4 = c1620480sA72.LIZ) != null) {
            C1620320s9r c1620320s9r = c1620350s9u2.LIZIZ;
            c1620320s9r.getClass();
            C1620370s9w c1620370s9wLJ = c1620320s9r.LJ(interfaceC1620450sA4);
            if (c1620370s9wLJ != null) {
                C1620030s9O.LJ(c1620370s9wLJ.LIZ, c1620370s9wLJ.LIZIZ, c1620370s9wLJ.LIZJ, c1620370s9wLJ.LIZLLL);
                InterfaceC1620430sA2 interfaceC1620430sA2 = c1620320s9r.LJFF;
                if (interfaceC1620430sA2 != null) {
                    interfaceC1620430sA2.LIZ(c1620370s9wLJ.LIZ, c1620370s9wLJ.LIZJ, c1620370s9wLJ.LIZLLL);
                }
            }
        }
        C1620350s9u c1620350s9u3 = this.b;
        c1620350s9u3.getClass();
        C1620320s9r c1620320s9r2 = c1620350s9u3.LIZIZ;
        c1620320s9r2.getClass();
        Object obj = ((ConcurrentHashMap) c1620320s9r2.LIZLLL).get(name);
        if (obj != null) {
            if (((LinkedHashMap) this.d).get(name) == null) {
                this.d.put(name, new PropertyOwner<>(obj));
                return;
            }
            MutableProperty mutableProperty = (MutableProperty) ((LinkedHashMap) this.d).get(name);
            if (mutableProperty == null) {
                return;
            }
            mutableProperty.LIZJ(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0s2s, java.lang.Object] */
    public final void Yk1(final AbstractC1620380s9x<? extends Object> abstractC1620380s9x, String source) {
        C1620310s9q c1620310s9q;
        if (abstractC1620380s9x instanceof C1620490sA8) {
            C1620490sA8 c1620490sA8 = (C1620490sA8) abstractC1620380s9x;
            String str = c1620490sA8.b;
            NFA nfa = c1620490sA8.c;
            if (nfa.d == 2) {
                if (g == null) {
                    synchronized (InterfaceC1620680sAR.class) {
                        if (g == null) {
                            C1620310s9q c1620310s9q2 = new C1620310s9q("");
                            c1620310s9q2.LIZLLL();
                            g = c1620310s9q2;
                        }
                    }
                }
                c1620310s9q = g;
            } else {
                c1620310s9q = this.c;
            }
            if (c1620310s9q != null) {
                EventCepNfa eventCepNfa = new EventCepNfa(nfa, str, this.a);
                Intrinsics.checkNotNullParameter(source, "source");
                if (C1620290s9o.LIZ.getValue().LIZ()) {
                    InterfaceC1620440sA3 interfaceC1620440sA3 = c1620310s9q.LJ.get(eventCepNfa.LIZ);
                    if (interfaceC1620440sA3 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Room(");
                        sb.append(c1620310s9q.LIZ);
                        sb.append(") NfaManager Add Nfa:");
                        sb.append(eventCepNfa.LIZ);
                        sb.append(", From:");
                        sb.append(source);
                        sb.append(", exist same nfa");
                        String info = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(info, "info");
                        ALogger.i("StrategyCepNfa", info);
                        eventCepNfa = interfaceC1620440sA3;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Room(");
                        sb2.append(c1620310s9q.LIZ);
                        sb2.append(") NfaManager Add Nfa:");
                        sb2.append(eventCepNfa.LIZ);
                        sb2.append(", From:");
                        sb2.append(source);
                        sb2.append(", add success");
                        String info2 = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(info2, "info");
                        ALogger.i("StrategyCepNfa", info2);
                        c1620310s9q.LJ.put(eventCepNfa.LIZ, eventCepNfa);
                        eventCepNfa.LJ = c1620310s9q.LJFF;
                        eventCepNfa.LJFF = c1620310s9q;
                        Iterator<T> it = eventCepNfa.LIZLLL().iterator();
                        while (it.hasNext()) {
                            c1620310s9q.LJI.add(it.next());
                        }
                        for (Object obj : eventCepNfa.LIZJ()) {
                            HashMap map = c1620310s9q.LIZLLL.get(obj);
                            if (map == null) {
                                map = new HashMap();
                                c1620310s9q.LIZLLL.put(obj, map);
                            }
                            map.put(eventCepNfa.LIZ, eventCepNfa);
                        }
                    }
                    c1620490sA8.d = eventCepNfa.c8();
                    ?? r3 = new InterfaceC1620250s9k() { // from class: X.0s2s
                        @Override // X.InterfaceC1620250s9k
                        public final void LIZ(String name, boolean z) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            abstractC1620380s9x.LJFF(Boolean.valueOf(z));
                        }
                    };
                    eventCepNfa.b8(r3);
                    this.e.add(Disposables.LIZ(new AActionS415S0200000_32(eventCepNfa, r3, 9)));
                }
            }
        }
    }
}
