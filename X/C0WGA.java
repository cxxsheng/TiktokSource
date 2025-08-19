package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WGA, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0WGA<D> {
    public final List<Function1<D, Unit>> a = new ArrayList();

    public final void LIZ(D d) {
        Iterator<Function1<D, Unit>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().invoke(d);
        }
    }

    public final C0WGB LIZIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.a).add(callback);
        return new C0WGB(this, callback);
    }
}
