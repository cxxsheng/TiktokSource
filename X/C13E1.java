package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressApi;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: X.13E1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13E1 implements Callable {
    public final /* synthetic */ int a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            return ((AddressApi.RealApi) AddressApi.LIZ.create(AddressApi.RealApi.class)).getAddressList(this.a, 20).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.add.AddressApi", "getAddressList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw AddressApi.LIZIZ.propagateCompatibleException(e);
        }
    }

    public C13E1(int i) {
        this.a = i;
    }
}
