package X;

import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUI implements InterfaceC852270XOs {
    public final /* synthetic */ C856600XcF LIZ;
    public final /* synthetic */ InterfaceC852270XOs LIZIZ;
    public final /* synthetic */ C0XUG LIZJ;

    @Override // X.InterfaceC852270XOs
    public final void onShowStart() {
        InterfaceC852270XOs interfaceC852270XOs = this.LIZIZ;
        if (interfaceC852270XOs != null) {
            interfaceC852270XOs.onShowStart();
        }
    }

    @Override // X.InterfaceC852270XOs
    public final void onShowCancel() {
        this.LIZ.LIZIZ();
        InterfaceC852270XOs interfaceC852270XOs = this.LIZIZ;
        if (interfaceC852270XOs != null) {
            interfaceC852270XOs.onShowCancel();
        }
        this.LIZJ.a = null;
    }

    @Override // X.InterfaceC852270XOs
    public final void onShowEnd() {
        this.LIZ.LIZIZ();
        InterfaceC852270XOs interfaceC852270XOs = this.LIZIZ;
        if (interfaceC852270XOs != null) {
            interfaceC852270XOs.onShowEnd();
        }
        this.LIZJ.a = null;
    }

    @Override // X.InterfaceC852270XOs
    public final void LIZ(SideBarEntryAnimFailReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LIZJ();
        InterfaceC852270XOs interfaceC852270XOs = this.LIZIZ;
        if (interfaceC852270XOs != null) {
            interfaceC852270XOs.LIZ(reason);
        }
        this.LIZJ.a = null;
    }

    public C0XUI(C856600XcF c856600XcF, InterfaceC852270XOs interfaceC852270XOs, C0XUG c0xug) {
        this.LIZ = c856600XcF;
        this.LIZIZ = interfaceC852270XOs;
        this.LIZJ = c0xug;
    }
}
