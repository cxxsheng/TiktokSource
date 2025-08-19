package X;

import X.C286750B5q;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.performance.MultiLinkAllPerfAbilityManager$initSourceCombined$1;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0B5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286760B5r {
    public Disposable LIZIZ;
    public boolean LIZLLL;
    public final Map<String, BehaviorSubject<C286750B5q>> LIZ = new LinkedHashMap();
    public final Map<String, C286770B5s> LIZJ = new LinkedHashMap();

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPerfAbilityManager init=");
        sb.append(this.LIZLLL);
        sb.append(" enable=");
        C286780B5t c286780B5t = C286780B5t.LIZ;
        sb.append(c286780B5t.getValue().LIZIZ());
        ALogger.i("MultiLinkAtomicAbility-Manager", StringBuilderCache.release(sb));
        if (c286780B5t.getValue().LIZIZ() && !this.LIZLLL) {
            Map<String, BehaviorSubject<C286750B5q>> map = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject = C286630B5e.LIZ;
            map.put("multilink_base_degrade", C286630B5e.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map2 = this.LIZ;
            boolean z = C286620B5d.LIZ;
            map2.put("multilink_dynamic_bg", C286620B5d.LIZIZ);
            Map<String, BehaviorSubject<C286750B5q>> map3 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject2 = C286640B5f.LIZ;
            map3.put("multilink_extreme_degrade", C286640B5f.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map4 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject3 = C286650B5g.LIZ;
            map4.put("multilink_ktv_base", C286650B5g.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map5 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject4 = C286660B5h.LIZ;
            map5.put("multilink_ktv_preview_song", C286660B5h.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map6 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject5 = C286670B5i.LIZ;
            map6.put("multilink_radio_base_degrade", C286670B5i.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map7 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject6 = C286680B5j.LIZ;
            map7.put("multilink_sei_consume", C286680B5j.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map8 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject7 = C286690B5k.LIZ;
            map8.put("multilink_shake_match", C286690B5k.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map9 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject8 = C286700B5l.LIZ;
            map9.put("multilink_battle_base_degrade", C286700B5l.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map10 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject9 = C286710B5m.LIZ;
            map10.put("multilink_toolbar_degrade", C286710B5m.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map11 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject10 = C286720B5n.LIZ;
            map11.put("multilink_video_effect", C286720B5n.LIZ);
            Map<String, BehaviorSubject<C286750B5q>> map12 = this.LIZ;
            BehaviorSubject<C286750B5q> behaviorSubject11 = C286730B5o.LIZ;
            map12.put("multilink_video_link_enable", C286730B5o.LIZ);
            if (!this.LIZ.isEmpty()) {
                Disposable disposable = this.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                Map<String, BehaviorSubject<C286750B5q>> map13 = this.LIZ;
                ArrayList arrayList = new ArrayList(map13.size());
                for (Map.Entry entry : ((LinkedHashMap) map13).entrySet()) {
                    arrayList.add(((Observable) entry.getValue()).distinctUntilChanged().map(new AFunctionS440S0100000_6(new ALambdaS57S1000000_6((String) entry.getKey(), 5), 9)));
                }
                this.LIZIZ = Observable.combineLatest(arrayList, new AFunctionS440S0100000_6((MultiLinkAllPerfAbilityManager$initSourceCombined$1) new Function1<Object[], Map<String, ? extends C286750B5q>>() { // from class: com.bytedance.android.live.liveinteract.plantform.performance.MultiLinkAllPerfAbilityManager$initSourceCombined$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Map<String, ? extends C286750B5q> invoke(Object[] objArr) {
                        Object[] results = objArr;
                        Intrinsics.checkNotNullParameter(results, "results");
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(results.length), 16));
                        for (Object obj : results) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<kotlin.String, com.bytedance.android.live.liveinteract.plantform.performance.PerfAbilitySource>");
                            Pair pair = (Pair) obj;
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        return linkedHashMap;
                    }
                }, 9)).debounce(500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 297), 133));
            }
            this.LIZLLL = true;
        }
    }

    public final boolean LIZ(String abilityKey) {
        C286750B5q c286750B5q;
        Intrinsics.checkNotNullParameter(abilityKey, "abilityKey");
        BehaviorSubject behaviorSubject = (BehaviorSubject) ((LinkedHashMap) this.LIZ).get(abilityKey);
        if (behaviorSubject != null && (c286750B5q = (C286750B5q) behaviorSubject.getValue()) != null) {
            return c286750B5q.LIZ;
        }
        return true;
    }

    public final void LJ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.remove(String.valueOf(callback.hashCode()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegisterPerfAbilityCBForAllAbility  bizSize=");
        sb.append(this.LIZJ.size());
        ALogger.i("MultiLinkAtomicAbility-Manager", StringBuilderCache.release(sb));
    }

    public final boolean LIZLLL(String abilityKey, String cbId) {
        Intrinsics.checkNotNullParameter(abilityKey, "abilityKey");
        Intrinsics.checkNotNullParameter(cbId, "cbId");
        C286770B5s c286770B5s = (C286770B5s) ((LinkedHashMap) this.LIZJ).get(cbId);
        if (c286770B5s != null) {
            Iterator<String> it = c286770B5s.LIZ.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (Intrinsics.areEqual(next, abilityKey)) {
                    if (next != null) {
                        c286770B5s.LIZ.remove(abilityKey);
                        if (c286770B5s.LIZ.isEmpty()) {
                            this.LIZJ.remove(cbId);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unRegisterPerfAbilityCBById abilityKey=");
                        sb.append(abilityKey);
                        sb.append(" cbId=");
                        sb.append(cbId);
                        sb.append(" currentBizSubSize=");
                        sb.append(c286770B5s.LIZ.size());
                        sb.append(" bizSize=");
                        sb.append(this.LIZJ.size());
                        ALogger.i("MultiLinkAtomicAbility-Manager", StringBuilderCache.release(sb));
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final String LIZJ(String abilityKey, Function1<? super Map<String, C286750B5q>, Unit> callback) {
        Integer numValueOf;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        Intrinsics.checkNotNullParameter(abilityKey, "abilityKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C286780B5t.LIZ.getValue().LIZIZ()) {
            return "";
        }
        String strValueOf = String.valueOf(callback.hashCode());
        if (this.LIZJ.containsKey(strValueOf)) {
            C286770B5s c286770B5s = (C286770B5s) ((LinkedHashMap) this.LIZJ).get(strValueOf);
            if (c286770B5s != null && (hashSet2 = c286770B5s.LIZ) != null) {
                hashSet2.add(abilityKey);
            }
        } else {
            this.LIZJ.put(strValueOf, new C286770B5s(SetsKt__SetsKt.hashSetOf(abilityKey), callback));
        }
        StringBuilder sb = new StringBuilder("registerPerfAbilityCB abilityKey=");
        sb.append(abilityKey);
        sb.append(" cbId=");
        sb.append(strValueOf);
        sb.append(" currentBizSubSize=");
        C286770B5s c286770B5s2 = (C286770B5s) ((LinkedHashMap) this.LIZJ).get(strValueOf);
        if (c286770B5s2 != null && (hashSet = c286770B5s2.LIZ) != null) {
            numValueOf = Integer.valueOf(hashSet.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" bizSize=");
        sb.append(this.LIZJ.size());
        ALogger.i("MultiLinkAtomicAbility-Manager", sb.toString());
        return strValueOf;
    }
}
