package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0CfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323520CfT<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C323170Ceu c323170Ceu = new C323170Ceu();
        c323170Ceu.a = 0L;
        C335970CzY.LIZJ(c323170Ceu, null);
        c323170Ceu.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323170Ceu.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323170Ceu;
    }
}
