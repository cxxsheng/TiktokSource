package X;

import X.InterfaceC21248317yo;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.EmptyDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.17yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21247817yj<T extends InterfaceC21248317yo<?>> implements InterfaceC21248117ym<T>, InterfaceC21248017yl {
    public final Class<T> a;
    public final C21247617yh b;
    public final List<Class<?>> c;
    public final List<C21247917yk> d;
    public final Function1<FlexDataNode, T> e;
    public final C21252917zY f;
    public volatile boolean g;
    public volatile List<C21247917yk> h;
    public volatile Map<Integer, C21247917yk> i;

    @Override // X.InterfaceC21248117ym
    public final Class<T> LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC21248017yl
    public final C21247617yh getType() {
        return this.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeclaredModelMeta(type=");
        sb.append(this.b);
        sb.append(", jvmClass=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21248017yl
    public final Map<Integer, C21247917yk> LIZIZ() {
        Map<Integer, C21247917yk> map = this.i;
        if (map != null) {
            return map;
        }
        if (this.c.isEmpty()) {
            List<C21247917yk> list = this.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(Integer.valueOf(((C21247917yk) obj).LIZIZ), obj);
            }
            this.i = linkedHashMap;
            return linkedHashMap;
        }
        List<C21247917yk> allFields = getAllFields();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(allFields, 10)), 16));
        for (Object obj2 : allFields) {
            linkedHashMap2.put(Integer.valueOf(((C21247917yk) obj2).LIZIZ), obj2);
        }
        if (this.h != null) {
            this.i = linkedHashMap2;
        }
        return linkedHashMap2;
    }

    @Override // X.InterfaceC21248117ym
    public final Object LIZJ() {
        Integer num;
        EmptyDataNode emptyDataNode = EmptyDataNode.INSTANCE;
        List<Integer> listLIZJ = emptyDataNode.getFieldValues$lib_modelx().LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "keys(...)");
        if (((ArrayList) listLIZJ).size() == 1 && (num = (Integer) CollectionsKt___CollectionsKt.single((List) listLIZJ)) != null && num.intValue() == 0) {
            InterfaceC21248317yo interfaceC21248317yoLIZLLL = LIZLLL(emptyDataNode);
            C21247217yd.LIZ(interfaceC21248317yoLIZLLL).initWith$lib_modelx(C21247417yf.LIZ.LIZJ(this));
            return interfaceC21248317yoLIZLLL;
        }
        "EmptyDataNode has content, compiler plugin logic error".toString();
        throw new IllegalStateException("EmptyDataNode has content, compiler plugin logic error");
    }

    @Override // X.InterfaceC21248017yl
    public final List<C21247917yk> getAllFields() {
        if (this.c.isEmpty()) {
            return this.d;
        }
        List<C21247917yk> list = this.h;
        if (list != null) {
            return list;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        List<C21247917yk> list2 = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.distinctBy(SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.onEach(CollectionsKt___CollectionsKt.asSequence(this.f), new AObjectS332S0100000_43(booleanRef, 63))), new AObjectS134S0000000_43(41)), new AObjectS134S0000000_43(42)));
        if (booleanRef.element) {
            this.h = list2;
        }
        return list2;
    }

    @Override // X.InterfaceC21248117ym
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final T LIZLLL(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        if (this.g) {
            return this.e.invoke(dataNode);
        }
        for (C21247917yk c21247917yk : this.d) {
            if (c21247917yk.LIZLLL != null) {
                c21247917yk.LIZIZ();
            }
        }
        this.g = true;
        return this.e.invoke(dataNode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21247817yj)) {
            return false;
        }
        C21247817yj c21247817yj = (C21247817yj) obj;
        if (Intrinsics.areEqual(this.a, c21247817yj.a) && Intrinsics.areEqual(this.b, c21247817yj.b)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.17zY] */
    public C21247817yj(Class<T> jvmClass, C21247617yh type, final List<? extends Class<?>> parents, List<C21247917yk> declaredFields, Function1<? super FlexDataNode, ? extends T> creator) {
        Intrinsics.checkNotNullParameter(jvmClass, "jvmClass");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parents, "parents");
        Intrinsics.checkNotNullParameter(declaredFields, "declaredFields");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.a = jvmClass;
        this.b = type;
        this.c = parents;
        this.d = declaredFields;
        this.e = creator;
        this.f = new AbstractList<C21247817yj<?>>(parents) { // from class: X.17zY
            public final List<Class<?>> a;
            public final List<C21247817yj<?>> b;

            @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
            public final int getSize() {
                return this.a.size();
            }

            @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj != null && !(obj instanceof C21247817yj)) {
                    return false;
                }
                return super.contains(obj);
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj != null && !(obj instanceof C21247817yj)) {
                    return -1;
                }
                return super.indexOf(obj);
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj != null && !(obj instanceof C21247817yj)) {
                    return -1;
                }
                return super.lastIndexOf(obj);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(parents, "realList");
                this.a = parents;
                int size = ((ArrayList) parents).size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(null);
                }
                this.b = arrayList;
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final Object get(int i) {
                Object objLIZ = ((ArrayList) this.b).get(i);
                if (objLIZ == null) {
                    objLIZ = C21247417yf.LIZ.LIZ(this.a.get(i));
                    if (objLIZ instanceof C21247817yj) {
                        if (objLIZ != null) {
                            ((ArrayList) this.b).set(i, objLIZ);
                        }
                    } else {
                        return null;
                    }
                }
                return objLIZ;
            }
        };
    }
}
