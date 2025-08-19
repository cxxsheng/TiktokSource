package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QLK, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0QLK extends C0QLY {
    public final List<C0QLJ> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QLK(InterfaceC672950QLa dependency) {
        super(dependency);
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LIZIZ = new ArrayList();
    }

    public final <T> T LJIJ(Function1<? super C0QLJ, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            T tInvoke = action.invoke(it.next());
            if (tInvoke != null) {
                return tInvoke;
            }
        }
        return null;
    }
}
