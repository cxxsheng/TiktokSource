package X;

import Y.ACallableS1S1110000_19;
import bolts.Task;
import java.util.concurrent.Callable;

/* renamed from: X.0Uqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final /* synthetic */ class C789140Uqj {
    public static void LIZIZ(InterfaceC789150Uqk interfaceC789150Uqk, String str, boolean z) {
        Task.call(new ACallableS1S1110000_19(interfaceC789150Uqk, str, z, 1), Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZ(final InterfaceC789150Uqk interfaceC789150Uqk, final String str, final boolean z, final int i) {
        Task.call(new Callable() { // from class: X.0Uqi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC789150Uqk interfaceC789150Uqk2 = interfaceC789150Uqk;
                String str2 = str;
                boolean z2 = z;
                int i2 = i;
                interfaceC789150Uqk2.onFailed(str2, z2);
                interfaceC789150Uqk2.onFailed(str2, z2, i2);
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
