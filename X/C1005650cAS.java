package X;

import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005650cAS<T> {
    public final List<String> LIZ;
    public final HashMap<String, C1005700cAX<T>> LIZIZ = new HashMap<>();

    public C1005650cAS(List<String> list) {
        this.LIZ = list;
    }

    public final synchronized void LIZ(final InterfaceC1005790cAg<T> listener) {
        Boolean boolValueOf;
        final C1005700cAX<T> c1005700cAXRemove;
        Intrinsics.checkNotNullParameter(listener, "listener");
        String tag = listener.getTag();
        List<String> list = this.LIZ;
        if (list != null) {
            boolValueOf = Boolean.valueOf(list.contains(tag));
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && this.LIZIZ.get(tag) != null && (c1005700cAXRemove = this.LIZIZ.remove(tag)) != null) {
            MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0cAb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1005790cAg<T> interfaceC1005790cAg = listener;
                    C1005700cAX<T> c1005700cAX = c1005700cAXRemove;
                    interfaceC1005790cAg.LJLIIL(c1005700cAX.LIZ, c1005700cAX.LIZIZ, c1005700cAX.LIZJ, c1005700cAX.LIZLLL, c1005700cAX.LJ);
                }
            });
        }
    }

    public final synchronized void LIZIZ(List<? extends InterfaceC1005790cAg<T>> listeners, C1005700cAX<T> msg) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<String> list = this.LIZ;
        if (list != null) {
            for (String str : list) {
                if (!(listeners instanceof Collection) || !listeners.isEmpty()) {
                    Iterator<? extends InterfaceC1005790cAg<T>> it = listeners.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.areEqual(it.next().getTag(), str)) {
                            if (this.LIZIZ.get(str) != null) {
                            }
                        }
                    }
                }
                this.LIZIZ.put(str, msg);
            }
        }
    }
}
