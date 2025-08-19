package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref;

/* renamed from: X.14Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20325714Yi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20325514Yg a;

    public RunnableC20325714Yi(C20325514Yg c20325514Yg) {
        this.a = c20325514Yg;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    @Override // java.lang.Runnable
    public final void run() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.a.LIZJ) {
            objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) this.a.LIZJ);
            ((ArrayList) this.a.LIZJ).clear();
        }
        this.a.LIZLLL.set(true);
        Iterator it = ((List) objectRef.element).iterator();
        while (it.hasNext()) {
            ((AbstractC20326314Yo) it.next()).LIZ();
            it.remove();
        }
        this.a.LIZLLL.set(false);
    }
}
