package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0Cff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323640Cff<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C323650Cfg c323650Cfg = new C323650Cfg();
        C335970CzY.LIZJ(c323650Cfg, null);
        c323650Cfg.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323650Cfg.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323650Cfg;
    }
}
