package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0Cyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC335460Cyj<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        AbstractC335680Cz5 abstractC335680Cz5 = new AbstractC335680Cz5() { // from class: X.0CzG
        };
        abstractC335680Cz5.b = null;
        if (C337620D5h.LIZJ(null)) {
            abstractC335680Cz5.a = null;
        }
        C335420Cyf.LIZIZ(abstractC335680Cz5, null);
        abstractC335680Cz5.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        abstractC335680Cz5.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return abstractC335680Cz5;
    }
}
