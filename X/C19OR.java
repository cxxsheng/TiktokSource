package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OR {
    public Function1<? super C413501cQ, Unit> LIZ;
    public final List<C413501cQ> LIZIZ = new ArrayList();

    public final synchronized void onEvent(C413501cQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function1<? super C413501cQ, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(event);
        } else {
            ((ArrayList) this.LIZIZ).add(event);
        }
    }

    public final synchronized void LIZ(Function1<? super C413501cQ, Unit> sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            sender.invoke((C413501cQ) it.next());
        }
        this.LIZ = sender;
    }
}
