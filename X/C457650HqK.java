package X;

import com.bytedance.mira.hook.delegate.MiraHandlerCallback;
import com.bytedance.mira.hook.delegate.MiraInstrumentation;
import com.bytedance.mira.hook.proxy.AbsObjectProxy;
import com.bytedance.mira.log.MiraLogger;
import java.util.ArrayList;

/* renamed from: X.0HqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457650HqK {
    public static volatile C457650HqK LIZIZ;
    public final ArrayList<Class> LIZ = new ArrayList<>();

    public static C457650HqK LIZ() {
        if (LIZIZ == null) {
            synchronized (C457650HqK.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C457650HqK();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ() {
        try {
            LIZJ(new MiraInstrumentation());
            LIZLLL(new C457800HqZ());
            LIZLLL(new C457590HqE());
            LIZJ(new MiraHandlerCallback());
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/init", "MiraHookManager installNeedHook failed.", th);
        }
    }

    public final void LIZJ(InterfaceC457710HqQ interfaceC457710HqQ) {
        synchronized (this.LIZ) {
            if (!this.LIZ.contains(interfaceC457710HqQ.getClass())) {
                interfaceC457710HqQ.onHookInstall();
                this.LIZ.add(interfaceC457710HqQ.getClass());
            }
        }
    }

    public final void LIZLLL(AbsObjectProxy absObjectProxy) {
        synchronized (this.LIZ) {
            if (!this.LIZ.contains(absObjectProxy.getClass())) {
                absObjectProxy.onHookInstall();
                this.LIZ.add(absObjectProxy.getClass());
            }
        }
    }
}
