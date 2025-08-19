package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19772212Hl extends AbstractC1138030fby {
    public final C19772012Hj a;

    @Override // X.AbstractC1138030fby, X.AbstractC19821912aE
    public final void dismiss() {
        C19772012Hj c19772012Hj = this.a;
        C856600XcF c856600XcF = c19772012Hj.LIZ;
        if (c856600XcF != null) {
            c856600XcF.LIZIZ();
        }
        c19772012Hj.LIZ = null;
        c19772012Hj.LIZIZ = false;
    }

    public C19772212Hl(C19772012Hj manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = manager;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C19772012Hj c19772012Hj = this.a;
        c19772012Hj.getClass();
        c19772012Hj.LIZ = wrapper;
        if (!c19772012Hj.LIZIZ) {
            wrapper.LIZIZ();
            c19772012Hj.LIZ = null;
        }
    }
}
