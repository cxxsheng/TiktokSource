package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0Cfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323600Cfb<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C323620Cfd c323620Cfd = new C323620Cfd("new_user_channel_click");
        C335970CzY.LIZJ(c323620Cfd, null);
        c323620Cfd.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323620Cfd.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323620Cfd;
    }
}
