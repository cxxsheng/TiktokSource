package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.07WK, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C07WK<T> {
    public T LIZIZ;
    public final List<WeakReference<InterfaceC1698806eF<T>>> LIZ = new ArrayList();
    public final boolean LIZJ = true;

    public final T LJII() {
        return this.LIZIZ;
    }

    public final void LJI(InterfaceC1698806eF<T> interfaceC1698806eF) {
        if (interfaceC1698806eF == null) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == null) {
                it.remove();
            } else if (reference.get() == interfaceC1698806eF) {
                return;
            }
        }
        ((ArrayList) this.LIZ).add(new WeakReference(interfaceC1698806eF));
        if (this.LIZJ) {
            interfaceC1698806eF.onChanged(this.LIZIZ);
        }
    }

    public void LJIIIZ(InterfaceC1698806eF<T> interfaceC1698806eF) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ALogger.stacktrace(6, "ttlive_talk_room", ThreadMethodProxy.currentThread().getStackTrace());
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == null) {
                it.remove();
            } else if (reference.get() == interfaceC1698806eF) {
                it.remove();
                return;
            }
        }
    }

    public final void LJIIIIZZ(T t2) {
        if (t2 == this.LIZIZ) {
            return;
        }
        this.LIZIZ = t2;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ALogger.stacktrace(6, "ttlive_talk_room", ThreadMethodProxy.currentThread().getStackTrace());
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            if (((Reference) it.next()).get() == null) {
                it.remove();
            }
        }
        Iterator it2 = new ArrayList(this.LIZ).iterator();
        while (it2.hasNext()) {
            Reference reference = (Reference) it2.next();
            if (reference.get() != null) {
                ((InterfaceC1698806eF) reference.get()).onChanged(this.LIZIZ);
            }
        }
    }
}
