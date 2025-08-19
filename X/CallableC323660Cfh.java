package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0Cfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323660Cfh<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C323670Cfi c323670Cfi = new C323670Cfi();
        C335970CzY.LIZJ(c323670Cfi, null);
        c323670Cfi.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323670Cfi.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323670Cfi;
    }
}
