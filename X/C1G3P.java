package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3P<ElementA, ElementB, ElementC, IN> extends C1G3M<IN> {
    public final Function3<ElementA, ElementB, ElementC, IN> LJIIIZ;
    public final C1G3T<C1G3N<IN, ElementA>, C1G3N<IN, ElementB>, C1G3N<IN, ElementC>> LJIIJ;

    @Override // X.C1G3M
    public final List<C1G3N<IN, ? extends Object>> LJI() {
        C1G3T<C1G3N<IN, ElementA>, C1G3N<IN, ElementB>, C1G3N<IN, ElementC>> c1g3t = this.LJIIJ;
        Intrinsics.checkNotNullParameter(c1g3t, "<this>");
        return CollectionsKt__CollectionsKt.listOf(c1g3t.LIZ, c1g3t.LIZIZ, c1g3t.LIZJ);
    }

    @Override // X.C1G3M
    public final IN LJII() {
        T t2;
        T t3;
        C1G3T<C1G3N<IN, ElementA>, C1G3N<IN, ElementB>, C1G3N<IN, ElementC>> c1g3t = this.LJIIJ;
        T t4 = c1g3t.LIZ.LJIIIIZZ;
        if (t4 == 0 || (t2 = c1g3t.LIZIZ.LJIIIIZZ) == 0 || (t3 = c1g3t.LIZJ.LJIIIIZZ) == 0) {
            return null;
        }
        return (IN) this.LJIIIZ.invoke(t4, t2, t3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G3P(C1G3K nodeId, Function3 transformer) {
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
        C1G3N c1g3n2 = new C1G3N(StringBuilderCache.release(sb2), this);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJIIIIZZ);
        sb3.append("-receiver-node3");
        this.LJIIJ = new C1G3T<>(c1g3n, c1g3n2, new C1G3N(StringBuilderCache.release(sb3), this));
    }
}
