package X;

import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721270umg<T extends NestedRipsUI<?, ?>> extends C1721260umf<T> {
    public final void LIZJ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        RipsNode<T> ripsNode = this.a;
        if (ripsNode != 0) {
            ripsNode.LIZ(ripsContext);
        }
        List<InterfaceC1721300umj> list = this.b;
        if (list != null) {
            for (InterfaceC1721300umj interfaceC1721300umj : list) {
                T tLIZ = LIZ();
                Intrinsics.checkNotNull(tLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rips.NestedRipsUI<*, *>");
                interfaceC1721300umj.LIZIZ(tLIZ);
            }
        }
    }

    public C1721270umg(RipsNode<? extends T> ripsNode, List<? extends InterfaceC1721300umj> list) {
        super(ripsNode, list);
    }
}
