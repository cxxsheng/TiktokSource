package X;

import com.bytedance.dux.popover.DuxPopover;

/* renamed from: X.1BWG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BWG implements InterfaceC2265571DfE {
    public final C1BWQ LIZ = new C1BWQ();

    @Override // X.InterfaceC2265571DfE
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // X.InterfaceC2265571DfE
    public final boolean LIZIZ() {
        C1BWQ c1bwq = this.LIZ;
        DuxPopover duxPopover = c1bwq.LIZ;
        if (duxPopover == null || !duxPopover.isShowing()) {
            DuxPopover duxPopover2 = c1bwq.LIZIZ;
            if (duxPopover2 != null && duxPopover2.isShowing()) {
                return true;
            }
            return false;
        }
        return true;
    }
}
