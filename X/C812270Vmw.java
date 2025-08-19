package X;

import Y.AObjectS331S0200000_19;
import Y.ARunnableS355S0100000_19;
import com.bytedance.keva.Keva;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812270Vmw implements InterfaceC812480VnH {
    public static final C812270Vmw LIZIZ = new C812270Vmw();
    public C812260Vmv LIZ;

    @Override // X.InterfaceC812480VnH
    public final void pause() {
    }

    @Override // X.InterfaceC812480VnH
    public final void resume() {
    }

    public C812270Vmw() {
        if (this.LIZ == null) {
            C812260Vmv c812260Vmv = new C812260Vmv();
            this.LIZ = c812260Vmv;
            Intrinsics.checkNotNull(c812260Vmv);
            ARunnableS355S0100000_19 aRunnableS355S0100000_19 = new ARunnableS355S0100000_19(this, 29);
            AObjectS331S0200000_19 aObjectS331S0200000_19 = new AObjectS331S0200000_19(c812260Vmv, this, 2);
            Map<Function0<Boolean>, Runnable> map = c812260Vmv.LIZIZ;
            if (map != null) {
                map.put(aObjectS331S0200000_19, aRunnableS355S0100000_19);
            }
        }
        Intrinsics.checkNotNull(this.LIZ);
        new Object() { // from class: X.0Vmx
            {
                Keva.getRepo("user_reminded_keva");
            }
        };
    }
}
