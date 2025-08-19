package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4N, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4N<T> implements C1F4J<T> {
    public final C1F4H<T> LIZ;
    public final List<C1F4H<T>> LIZIZ;

    @Override // X.C1F4H
    public final C11IG<T> LIZ() {
        return this.LIZ.LIZ();
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlternativesParsing(");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1F4H
    public final C1F42<T> parser() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add(this.LIZ.parser());
        Iterator<C1F4H<T>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            listCreateListBuilder.add(it.next().parser());
        }
        return new C1F42<>(listEmptyList, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1F4N) {
            C1F4N c1f4n = (C1F4N) obj;
            if (Intrinsics.areEqual(this.LIZ, c1f4n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1f4n.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1F4N(List formats, C1F4M mainFormat) {
        Intrinsics.checkNotNullParameter(mainFormat, "mainFormat");
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.LIZ = mainFormat;
        this.LIZIZ = formats;
    }
}
