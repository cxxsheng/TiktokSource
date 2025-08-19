package X;

import com.bytedance.jedi.model.cache.AbstractListCache;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C346040Dah<V> extends AbstractListCache<Unit, V> {
    public List<? extends V> LIZIZ;

    public final void LJIIIIZZ() {
        this.LIZIZ = null;
    }

    @Override // com.bytedance.jedi.model.cache.AbstractListCache
    public final List<Pair<Unit, List<V>>> LJI() {
        List<Pair<Unit, List<V>>> listListOf;
        List<? extends V> list = this.LIZIZ;
        if (list == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Pair(Unit.INSTANCE, list))) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listListOf;
    }

    @Override // com.bytedance.jedi.model.cache.AbstractListCache
    public final List LJFF(Unit k) {
        Intrinsics.checkNotNullParameter(k, "k");
        return this.LIZIZ;
    }

    @Override // com.bytedance.jedi.model.cache.AbstractListCache
    public final void LJII(Unit k, List list) {
        Intrinsics.checkNotNullParameter(k, "k");
        this.LIZIZ = list;
    }
}
