package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0Cfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323680Cfj<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C323690Cfk c323690Cfk = new C323690Cfk(null);
        C335970CzY.LIZJ(c323690Cfk, null);
        c323690Cfk.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323690Cfk.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323690Cfk;
    }
}
