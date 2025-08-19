package X;

import com.bytedance.platform.godzilla.GodzillaCore;
import com.bytedance.platform.godzilla.common.Logger;
import com.bytedance.platform.godzilla.plugin.StartType;

/* renamed from: X.0IHO, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IHO extends C0IHK implements C0IHW {
    @Override // X.C0IHW
    public abstract boolean LIZ(Thread thread, Throwable th);

    public abstract boolean LJFF();

    @Override // X.C0IHK
    public final StartType LJ() {
        return StartType.REGISTER_EXCEPTION;
    }

    @Override // X.C0IHK
    public void LIZLLL() {
        if (LJFF()) {
            GodzillaCore.INSTANCE.addUncaughtExceptionConsumer(this);
            LIZIZ();
            Logger.LIZ();
        }
    }
}
