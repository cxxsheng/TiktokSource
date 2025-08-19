package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0D63, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D63<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C0D64 c0d64 = new C0D64();
        c0d64.a = null;
        c0d64.b = null;
        c0d64.c = "half_screen";
        C335970CzY.LIZJ(c0d64, null);
        c0d64.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0d64.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0d64;
    }
}
