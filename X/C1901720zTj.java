package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901720zTj {

    @SerializedName("clazz")
    public final Class<?> LIZ;

    @SerializedName("identifier")
    public final String LIZIZ;

    @SerializedName("stringFields")
    public final List<Field> LIZJ;

    @SerializedName("javaListFields")
    public final List<Field> LIZLLL;

    @SerializedName("kotlinListFields")
    public final List<Field> LJ;

    @SerializedName("arrayFields")
    public final List<Field> LJFF;

    @SerializedName("javaMapFields")
    public final List<Field> LJI;

    @SerializedName("subTransClassWrapList")
    public final List<C1901720zTj> LJII;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1901720zTj) {
            return CheckNpe.checkEqual(((C1901720zTj) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransClassWrap:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final List<Field> LIZ() {
        return this.LJFF;
    }

    public final Class<?> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<Field> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<Field> LJ() {
        return this.LJI;
    }

    public final List<Field> LJFF() {
        return this.LJ;
    }

    public final List<Field> LJII() {
        return this.LIZJ;
    }

    public final List<C1901720zTj> LJIIIIZZ() {
        return this.LJII;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [X.0zTl] */
    public final C1901740zTl LJIIIZ() {
        final String canonicalName = this.LIZ.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
        final String str = this.LIZIZ;
        List<Field> list = this.LIZJ;
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Field field : list) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("class : ");
            sb.append(field.getType().getCanonicalName());
            sb.append(", name : ");
            sb.append(field.getName());
            arrayList.add(StringBuilderCache.release(sb));
        }
        List<Field> list2 = this.LIZLLL;
        final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Field field2 : list2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("class : ");
            sb2.append(field2.getType().getCanonicalName());
            sb2.append(", name : ");
            sb2.append(field2.getName());
            arrayList2.add(StringBuilderCache.release(sb2));
        }
        List<Field> list3 = this.LJ;
        final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (Field field3 : list3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("class : ");
            sb3.append(field3.getType().getCanonicalName());
            sb3.append(", name : ");
            sb3.append(field3.getName());
            arrayList3.add(StringBuilderCache.release(sb3));
        }
        List<Field> list4 = this.LJFF;
        final ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (Field field4 : list4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("class : ");
            sb4.append(field4.getType().getCanonicalName());
            sb4.append(", name : ");
            sb4.append(field4.getName());
            arrayList4.add(StringBuilderCache.release(sb4));
        }
        List<Field> list5 = this.LJI;
        final ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (Field field5 : list5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("class : ");
            sb5.append(field5.getType().getCanonicalName());
            sb5.append(", name : ");
            sb5.append(field5.getName());
            arrayList5.add(StringBuilderCache.release(sb5));
        }
        List<C1901720zTj> list6 = this.LJII;
        final ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
        Iterator<T> it = list6.iterator();
        while (it.hasNext()) {
            arrayList6.add(((C1901720zTj) it.next()).LJIIIZ());
        }
        return new Object(canonicalName, str, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6) { // from class: X.0zTl

            @SerializedName("clazz")
            public final String LIZ;

            @SerializedName("identifier")
            public final String LIZIZ;

            @SerializedName("stringFields")
            public final List<String> LIZJ;

            @SerializedName("javaListFields")
            public final List<String> LIZLLL;

            @SerializedName("kotlinListFields")
            public final List<String> LJ;

            @SerializedName("arrayFields")
            public final List<String> LJFF;

            @SerializedName("javaMapFields")
            public final List<String> LJI;

            @SerializedName("subTransClassWrapList")
            public final List<C1901740zTl> LJII;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C1901740zTl) {
                    return CheckNpe.checkEqual(((C1901740zTl) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("TransClassWrapDesc:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(canonicalName, "clazz");
                Intrinsics.checkNotNullParameter(str, "identifier");
                Intrinsics.checkNotNullParameter(arrayList, "stringFields");
                Intrinsics.checkNotNullParameter(arrayList2, "javaListFields");
                Intrinsics.checkNotNullParameter(arrayList3, "kotlinListFields");
                Intrinsics.checkNotNullParameter(arrayList4, "arrayFields");
                Intrinsics.checkNotNullParameter(arrayList5, "javaMapFields");
                Intrinsics.checkNotNullParameter(arrayList6, "subTransClassWrapList");
                this.LIZ = canonicalName;
                this.LIZIZ = str;
                this.LIZJ = arrayList;
                this.LIZLLL = arrayList2;
                this.LJ = arrayList3;
                this.LJFF = arrayList4;
                this.LJI = arrayList5;
                this.LJII = arrayList6;
            }
        };
    }

    public C1901720zTj(Class<?> clazz, String identifier, List<Field> stringFields, List<Field> javaListFields, List<Field> kotlinListFields, List<Field> arrayFields, List<Field> javaMapFields, List<C1901720zTj> subTransClassWrapList) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(stringFields, "stringFields");
        Intrinsics.checkNotNullParameter(javaListFields, "javaListFields");
        Intrinsics.checkNotNullParameter(kotlinListFields, "kotlinListFields");
        Intrinsics.checkNotNullParameter(arrayFields, "arrayFields");
        Intrinsics.checkNotNullParameter(javaMapFields, "javaMapFields");
        Intrinsics.checkNotNullParameter(subTransClassWrapList, "subTransClassWrapList");
        this.LIZ = clazz;
        this.LIZIZ = identifier;
        this.LIZJ = stringFields;
        this.LIZLLL = javaListFields;
        this.LJ = kotlinListFields;
        this.LJFF = arrayFields;
        this.LJI = javaMapFields;
        this.LJII = subTransClassWrapList;
    }
}
