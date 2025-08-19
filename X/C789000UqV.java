package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper;
import com.ss.android.ugc.aweme.flux.exp.FluxFixBasic;
import defpackage.c3;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789000UqV implements c3 {
    public final C785980Uld LIZ = new C785980Uld(0);
    public final C785980Uld LIZIZ = new C785980Uld(0);
    public final Map<String, Boolean> LIZJ = new LinkedHashMap();

    @Override // defpackage.c3
    public final List<FluxComponentWrapper> LIZLLL() {
        return this.LIZ.LIZLLL;
    }

    @Override // defpackage.c3
    public final void LIZ() {
        this.LIZIZ.LIZIZ(this.LIZ);
        ((LinkedHashMap) this.LIZJ).clear();
    }

    @Override // defpackage.c3
    public final List<FluxComponentWrapper> LJFF() {
        List<FluxComponentWrapper> list = this.LIZIZ.LIZLLL;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((LinkedHashMap) this.LIZJ).get(((FluxComponentWrapper) obj).LIZIZ), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.c3
    public final FluxComponentWrapper LIZJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.LIZIZ.LIZ.get(id);
    }

    @Override // defpackage.c3
    public final List<FluxComponentWrapper> LJ(String dependencyId) {
        Intrinsics.checkNotNullParameter(dependencyId, "dependencyId");
        Pair<Set<String>, List<FluxComponentWrapper>> pair = this.LIZIZ.LIZIZ.get(dependencyId);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    @Override // defpackage.c3
    public final Map LIZIZ(VideoItemParams model) {
        boolean zBooleanValue;
        boolean zLIZ;
        Boolean bool;
        Intrinsics.checkNotNullParameter(model, "model");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<FluxComponentWrapper> list = this.LIZIZ.LIZLLL;
        synchronized (list) {
            for (FluxComponentWrapper fluxComponentWrapper : list) {
                String str = fluxComponentWrapper.LIZJ;
                if (str != null && (bool = (Boolean) ((LinkedHashMap) this.LIZJ).get(str)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                Map<String, Boolean> map = this.LIZJ;
                String str2 = fluxComponentWrapper.LIZIZ;
                if (zBooleanValue) {
                    zLIZ = fluxComponentWrapper.LIZ.LIZ(model);
                    if (zLIZ) {
                        linkedHashMap.put(fluxComponentWrapper.LIZIZ, fluxComponentWrapper);
                    }
                } else {
                    zLIZ = false;
                }
                map.put(str2, Boolean.valueOf(zLIZ));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c3
    public final void LJI(List<FluxComponentWrapper> visibleComponents) {
        Intrinsics.checkNotNullParameter(visibleComponents, "visibleComponents");
        HashSet hashSet = new HashSet();
        Iterator<T> it = visibleComponents.iterator();
        while (it.hasNext()) {
            hashSet.add(((FluxComponentWrapper) it.next()).LIZIZ);
        }
        Set<String> setMinus = SetsKt___SetsKt.minus((Set) this.LIZIZ.LIZ.keySet(), (Iterable) hashSet);
        if (setMinus.isEmpty()) {
            return;
        }
        if (FluxFixBasic.LIZ()) {
            Iterator<T> it2 = setMinus.iterator();
            while (it2.hasNext()) {
                this.LIZJ.put(it2.next(), Boolean.FALSE);
            }
        }
        Iterator<String> it3 = LJIIIIZZ(setMinus).iterator();
        while (it3.hasNext()) {
            this.LIZJ.put(it3.next(), Boolean.FALSE);
        }
    }

    public final Set<String> LJIIIIZZ(Set<String> set) {
        Set<String> first;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addAll(set);
        while (!arrayDeque.isEmpty()) {
            Object objPoll = arrayDeque.poll();
            Intrinsics.checkNotNull(objPoll, "null cannot be cast to non-null type kotlin.String");
            Pair<Set<String>, List<FluxComponentWrapper>> pair = this.LIZIZ.LIZIZ.get(objPoll);
            if (pair != null && (first = pair.getFirst()) != null) {
                for (Object obj : first) {
                    if (!linkedHashSet.contains(obj)) {
                        linkedHashSet.add(obj);
                        arrayDeque.add(obj);
                    }
                }
            }
        }
        return linkedHashSet;
    }

    public static final void LJII(Set<String> set, Set<String> set2, Set<String> set3, Map<String, ? extends List<String>> map, String str) {
        if (set.contains(str)) {
            set2.add(str);
            return;
        }
        if (set3.contains(str)) {
            return;
        }
        set3.add(str);
        set.add(str);
        List<String> list = (List) ((LinkedHashMap) map).get(str);
        if (list != null) {
            for (String str2 : list) {
                LJII(set, set2, set3, map, str2);
                if (set2.contains(str2)) {
                    set2.add(str);
                }
            }
        }
        set.remove(str);
    }
}
