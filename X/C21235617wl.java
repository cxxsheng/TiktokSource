package X;

import Y.AActionS418S0200000_43;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21235617wl<E> {
    public final ArrayDeque<E> LIZ = new ArrayDeque<>();
    public final Set<Function1<E, Boolean>> LIZIZ = new LinkedHashSet();

    public final Disposable LIZ(final Function1<? super E, Boolean> function1) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1996007l5.LIZ.post(new Runnable() { // from class: X.17wm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = this.a.LIZ.iterator();
                    Intrinsics.checkExpressionValueIsNotNull(it, "elementQueue.iterator()");
                    while (it.hasNext()) {
                        if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                            it.remove();
                        }
                    }
                    this.a.LIZIZ.add(function1);
                }
            });
        } else {
            Iterator<E> it = this.LIZ.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "elementQueue.iterator()");
            while (it.hasNext()) {
                if (function1.invoke(it.next()).booleanValue()) {
                    it.remove();
                }
            }
            this.LIZIZ.add(function1);
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS418S0200000_43(this, function1, 5));
        Intrinsics.checkExpressionValueIsNotNull(disposableLIZ, "Disposables.fromAction {…r\n            }\n        }");
        return disposableLIZ;
    }

    public final void LIZIZ(final E e) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1996007l5.LIZ.post(new Runnable() { // from class: X.17wn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Set<Function1<E, Boolean>> set = this.a.LIZIZ;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (((Boolean) ((Function1) it.next()).invoke(e)).booleanValue()) {
                                return;
                            }
                        }
                    }
                    this.a.LIZ.push(e);
                }
            });
            return;
        }
        Set<Function1<E, Boolean>> set = this.LIZIZ;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<Function1<E, Boolean>> it = set.iterator();
            while (it.hasNext()) {
                if (it.next().invoke(e).booleanValue()) {
                    return;
                }
            }
        }
        this.LIZ.push(e);
    }
}
