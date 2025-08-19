package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3Q, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3Q<ElementA, ElementB, IN> extends C1G3M<IN> {
    public final Function2<ElementA, ElementB, IN> LJIIIZ;
    public final C1G3U<C1G3N<IN, ElementA>, C1G3N<IN, ElementB>> LJIIJ;

    @Override // X.C1G3M
    public final List<C1G3N<IN, ? extends Object>> LJI() {
        C1G3U<C1G3N<IN, ElementA>, C1G3N<IN, ElementB>> c1g3u = this.LJIIJ;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1G3N[]{c1g3u.LIZ, c1g3u.LIZIZ});
    }

    @Override // X.C1G3M
    public final IN LJII() {
        T t2;
        C1G3U<C1G3N<IN, ElementA>, C1G3N<IN, ElementB>> c1g3u = this.LJIIJ;
        T t3 = c1g3u.LIZ.LJIIIIZZ;
        if (t3 == 0 || (t2 = c1g3u.LIZIZ.LJIIIIZZ) == 0) {
            return null;
        }
        return (IN) this.LJIIIZ.invoke(t3, t2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G3Q(C1G3K nodeId, Function2 transformer) {
        super(nodeId);
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LJIIIZ = transformer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIIIIZZ);
        sb.append("-receiver-node1");
        C1G3N c1g3n = new C1G3N(StringBuilderCache.release(sb), this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIIIIZZ);
        sb2.append("-receiver-node2");
        this.LJIIJ = new C1G3U<>(c1g3n, new C1G3N(StringBuilderCache.release(sb2), this));
    }
}
