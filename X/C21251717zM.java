package X;

import Y.AComparatorS91S0000000_41;
import Y.AObjectS521S0100000_43;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21251717zM extends AbstractC21251817zN {
    public final List<AbstractC21251817zN> LIZIZ;
    public final int LIZJ;
    public final Lazy LIZLLL;

    @Override // X.AbstractC21251817zN
    public final int LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21251817zN
    public final int LIZIZ() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    public final boolean LIZLLL() {
        return !this.LIZIZ.isEmpty();
    }

    @Override // X.AbstractC21251817zN
    public final void LIZ(C21137017gr writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        for (AbstractC21251817zN abstractC21251817zN : CollectionsKt___CollectionsKt.sortedWith(this.LIZIZ, new AComparatorS91S0000000_41(11))) {
            abstractC21251817zN.getClass();
            writer.LIZIZ.writeVarint32((abstractC21251817zN.LIZ << 3) | abstractC21251817zN.LIZJ());
            if (abstractC21251817zN.LIZJ() == 2) {
                writer.LIZIZ.writeVarint32(abstractC21251817zN.LIZIZ());
            }
            abstractC21251817zN.LIZ(writer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21251717zM(int i, List<? extends AbstractC21251817zN> payloads) {
        super(i);
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.LIZIZ = payloads;
        this.LIZJ = 2;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 106));
    }
}
