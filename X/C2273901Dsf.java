package X;

import androidx.lifecycle.ViewModelStore;
import com.bytedance.scene.Scene;

/* renamed from: X.1Dsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2273901Dsf implements InterfaceC2273621DsD {
    public final ViewModelStore LIZ;
    public final Class<? extends Scene> LIZIZ;

    public C2273901Dsf() {
        throw null;
    }

    @Override // X.InterfaceC2273621DsD
    public final void onUnRegister() {
        this.LIZ.clear();
    }

    public C2273901Dsf(ViewModelStore viewModelStore, Class cls) {
        this.LIZ = viewModelStore;
        this.LIZIZ = cls;
    }
}
