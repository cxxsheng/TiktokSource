package X;

import android.widget.FrameLayout;

/* renamed from: X.0RVG, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RVG implements C0RVH {
    public final C0RS5 a;

    @Override // X.C0RVH
    public final void hide(boolean z) {
    }

    @Override // X.C0RVH
    public final boolean isShowing() {
        return false;
    }

    public C0RVG() {
    }

    public C0RVG(C0RS2 c0rs2) {
        this.a = c0rs2;
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) {
        C0RS5 c0rs5 = this.a;
        if (c0rs5 != null) {
            c0rs5.LIZ();
        }
    }
}
