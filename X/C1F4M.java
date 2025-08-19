package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4M, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1F4M<T> implements C1F4H<T> {
    public final List<C1F4J<T>> LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // X.C1F4H
    public C11IG<T> LIZ() {
        List<C1F4J<T>> list = this.LIZ;
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1F4H) it.next()).LIZ());
        }
        if (arrayList.size() == 1) {
            return (C11IG) CollectionsKt___CollectionsKt.single((List) arrayList);
        }
        return new C11IG<T>(arrayList) { // from class: X.1F4X
            public final List<C11IG<T>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList, "formatters");
                this.LIZ = arrayList;
            }
        };
    }

    @Override // X.C1F4H
    public C1F42<T> parser() {
        List<C1F4J<T>> list = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1F4H) it.next()).parser());
        }
        return C1F48.LIZ(arrayList);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConcatenatedFormatStructure(");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, ", ", null, null, 0, null, null, 62, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1F4M(List<? extends C1F4J<? super T>> formats) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.LIZ = formats;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1F4M) && Intrinsics.areEqual(this.LIZ, ((C1F4M) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
