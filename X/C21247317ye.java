package X;

import Y.AObjectS134S0000000_43;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.17ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21247317ye {
    public volatile int LIZ;
    public volatile Map<String, C21247517yg> LIZIZ = MapsKt__MapsKt.emptyMap();
    public volatile Map<Class<?>, ? extends InterfaceC21248117ym<?>> LIZJ = MapsKt__MapsKt.emptyMap();
    public final Map<Class<? extends AbstractC21246917ya>, AbstractC21246917ya> LIZLLL = new ConcurrentHashMap();
    public final Set<Class<? extends AbstractC21246917ya>> LJ;
    public final C21247117yc LJFF;

    public C21247317ye() {
        Set<Class<? extends AbstractC21246917ya>> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.LJ = setNewSetFromMap;
        this.LJFF = new C21247117yc();
    }

    public final <T> InterfaceC21248117ym<T> LIZ(Class<T> clazz) {
        InterfaceC21248117ym<T> interfaceC21248117ym;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        boolean z = false;
        while (true) {
            interfaceC21248117ym = (InterfaceC21248117ym) this.LIZJ.get(clazz);
            if (interfaceC21248117ym != null || z) {
                break;
            }
            if (!C21248917yu.LIZIZ) {
                C21248917yu.LJFF();
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LIZLLL;
            if ((!concurrentHashMap.isEmpty()) && this.LJFF.LIZJ.contains(clazz)) {
                Collection collectionValues = concurrentHashMap.values();
                ArrayList arrayList = new ArrayList();
                for (T t2 : collectionValues) {
                    if (((AbstractC21246917ya) t2).LIZJ().contains(clazz)) {
                        arrayList.add(t2);
                    }
                }
                LIZIZ(arrayList);
            }
            z = true;
        }
        return interfaceC21248117ym;
    }

    public final C21247517yg LIZJ(InterfaceC21248017yl modelMeta) {
        Intrinsics.checkNotNullParameter(modelMeta, "modelMeta");
        boolean z = false;
        while (true) {
            C21247517yg c21247517yg = this.LIZIZ.get(modelMeta.getType().LIZ);
            if (c21247517yg == null) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("combined meta of '");
                    sb.append(modelMeta);
                    sb.append("' must not be null");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                if (!C21248917yu.LIZIZ) {
                    C21248917yu.LJFF();
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LIZLLL;
                if ((!concurrentHashMap.isEmpty()) && this.LJFF.LIZIZ().contains(modelMeta.getType().LIZ)) {
                    Collection collectionValues = concurrentHashMap.values();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : collectionValues) {
                        if (((AbstractC21246917ya) obj).LIZIZ().contains(modelMeta.getType().LIZ)) {
                            arrayList.add(obj);
                        }
                    }
                    LIZIZ(arrayList);
                }
                z = true;
            } else {
                return c21247517yg;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList, java.util.Collection] */
    public final void LIZIZ(List<? extends AbstractC21246917ya> list) {
        int i;
        HashMap map;
        HashMap map2;
        InterfaceC21248117ym interfaceC21248117ym;
        if (list.isEmpty()) {
            return;
        }
        synchronized (this) {
            i = this.LIZ;
            map = new HashMap(this.LIZIZ);
            map2 = new HashMap(this.LIZJ);
        }
        for (AbstractC21246917ya abstractC21246917ya : list) {
            if (!this.LJ.contains(abstractC21246917ya.getClass())) {
                for (Map.Entry entry : ((Map) abstractC21246917ya.LIZIZ.getValue()).entrySet()) {
                    Class cls = (Class) entry.getKey();
                    InterfaceC21248117ym interfaceC21248117ym2 = (InterfaceC21248117ym) entry.getValue();
                    Intrinsics.checkNotNull(interfaceC21248117ym2, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.internal.ModelMetaForSerialization");
                    InterfaceC21248017yl interfaceC21248017yl = (InterfaceC21248017yl) interfaceC21248117ym2;
                    String str = interfaceC21248017yl.getType().LIZ;
                    Object obj = map.get(str);
                    if (obj == null) {
                        final C21247617yh type = interfaceC21248017yl.getType();
                        obj = new InterfaceC21248017yl(type) { // from class: X.17yg
                            public final C21247617yh a;
                            public final Set<InterfaceC21248017yl> b;
                            public final CopyOnWriteArrayList<C21247917yk> c;
                            public final ConcurrentHashMap<Integer, C21247917yk> d;

                            @Override // X.InterfaceC21248017yl
                            public final Map<Integer, C21247917yk> LIZIZ() {
                                return this.d;
                            }

                            @Override // X.InterfaceC21248017yl
                            public final List<C21247917yk> getAllFields() {
                                return this.c;
                            }

                            @Override // X.InterfaceC21248017yl
                            public final C21247617yh getType() {
                                return this.a;
                            }

                            public final int hashCode() {
                                return this.a.hashCode();
                            }

                            public final boolean equals(Object obj2) {
                                if (this == obj2) {
                                    return true;
                                }
                                if ((obj2 instanceof C21247517yg) && Intrinsics.areEqual(this.a, ((C21247517yg) obj2).a)) {
                                    return true;
                                }
                                return false;
                            }

                            {
                                Intrinsics.checkNotNullParameter(type, "type");
                                this.a = type;
                                this.b = Collections.newSetFromMap(new ConcurrentHashMap(4));
                                this.c = new CopyOnWriteArrayList<>();
                                this.d = new ConcurrentHashMap<>();
                            }

                            public final void LIZ(InterfaceC21248017yl modelMeta) {
                                Intrinsics.checkNotNullParameter(modelMeta, "modelMeta");
                                ArrayList arrayList = new ArrayList();
                                this.b.add(modelMeta);
                                if (modelMeta instanceof C21247817yj) {
                                    for (C21247917yk c21247917yk : ((C21247817yj) modelMeta).d) {
                                        if (!this.d.containsKey(Integer.valueOf(c21247917yk.LIZIZ))) {
                                            arrayList.add(c21247917yk);
                                            this.d.put(Integer.valueOf(c21247917yk.LIZIZ), c21247917yk);
                                        }
                                    }
                                } else if (modelMeta instanceof C21247717yi) {
                                    for (C21247917yk c21247917yk2 : ((C21247717yi) modelMeta).c) {
                                        if (!this.d.containsKey(Integer.valueOf(c21247917yk2.LIZIZ))) {
                                            arrayList.add(c21247917yk2);
                                            this.d.put(Integer.valueOf(c21247917yk2.LIZIZ), c21247917yk2);
                                        }
                                    }
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Unsupported ModelMetaForSerialization impl: ");
                                    sb.append(modelMeta);
                                    String strRelease = StringBuilderCache.release(sb);
                                    strRelease.toString();
                                    throw new IllegalStateException(strRelease);
                                }
                                synchronized (this.c) {
                                    this.c.addAll(arrayList);
                                }
                            }
                        };
                        map.put(str, obj);
                    }
                    ((C21247517yg) obj).LIZ(interfaceC21248017yl);
                    InterfaceC21248117ym interfaceC21248117ym3 = (InterfaceC21248117ym) map2.put(cls, interfaceC21248117ym2);
                    if (interfaceC21248117ym3 != null && !Intrinsics.areEqual(interfaceC21248117ym3, interfaceC21248117ym2)) {
                        C21248717ys.LIZ(cls, interfaceC21248117ym3, interfaceC21248117ym2);
                    }
                    if (cls.isInterface() && !interfaceC21248117ym2.LIZ().isInterface() && (interfaceC21248117ym = (InterfaceC21248117ym) map2.put(interfaceC21248117ym2.LIZ(), interfaceC21248117ym2)) != null && !Intrinsics.areEqual(interfaceC21248117ym, interfaceC21248117ym2)) {
                        C21248717ys.LIZ(cls, interfaceC21248117ym, interfaceC21248117ym2);
                    }
                }
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt__CollectionsKt.emptyList();
        synchronized (this) {
            if (i != this.LIZ) {
                ?? arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((ConcurrentHashMap) this.LIZLLL).containsKey(((AbstractC21246917ya) obj2).getClass())) {
                        arrayList.add(obj2);
                    }
                }
                objectRef.element = arrayList;
                if (!arrayList.isEmpty()) {
                    LIZIZ((List) objectRef.element);
                    return;
                }
                return;
            }
            this.LIZIZ = map;
            this.LIZJ = map2;
            CollectionsKt__MutableCollectionsKt.removeAll(((ConcurrentHashMap) this.LIZLLL).keySet(), SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(list), new AObjectS134S0000000_43(43)));
            CollectionsKt__MutableCollectionsKt.addAll(this.LJ, SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(list), new AObjectS134S0000000_43(44)));
            this.LIZ = i + 1;
        }
    }
}
