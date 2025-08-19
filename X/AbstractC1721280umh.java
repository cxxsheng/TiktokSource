package X;

import X.AbstractC1865070yWc;
import android.content.Context;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1721280umh<T extends AbstractC1865070yWc<?, ?, ?>> extends AbstractC1718970uiy {
    public abstract T LJ(InterfaceC1728110uxi interfaceC1728110uxi);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1718970uiy
    public final void LIZIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        AbstractC1865070yWc abstractC1865070yWcLJ = LJ(ripsContext);
        abstractC1865070yWcLJ.getClass();
        RipsNode<T> ripsNode = abstractC1865070yWcLJ.a;
        if (ripsNode != 0) {
            ripsNode.LIZ(ripsContext);
        }
        List<InterfaceC1721300umj> list = abstractC1865070yWcLJ.b;
        if (list != null) {
            for (InterfaceC1721300umj interfaceC1721300umj : list) {
                T tLIZ = abstractC1865070yWcLJ.LIZ();
                Intrinsics.checkNotNull(tLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rips.NestedRipsUI<*, *>");
                interfaceC1721300umj.LIZIZ((NestedRipsUI) tLIZ);
            }
        }
    }
}
