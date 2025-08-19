package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241781Chx implements InterfaceC2241791Chy {
    public final ViewGroup LIZ;
    public final boolean LIZIZ;
    public InterfaceC2241831Ci2 LIZJ;
    public InterfaceC2241831Ci2 LIZLLL;

    @Override // X.InterfaceC2241791Chy
    public final ViewGroup getContainer() {
        return this.LIZ;
    }

    public C2241781Chx(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC2241791Chy
    public final void LIZ(InterfaceC2241831Ci2 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Intrinsics.areEqual(this.LIZJ, view) && this.LIZJ == null) {
            if (this.LIZIZ) {
                this.LIZJ = view;
                this.LIZLLL = null;
                this.LIZ.addView(view.getContentView());
                this.LIZ.setVisibility(0);
                view.onShow();
                return;
            }
            this.LIZLLL = view;
        }
    }

    @Override // X.InterfaceC2241791Chy
    public final boolean LIZIZ(InterfaceC2241831Ci2 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(this.LIZLLL, view)) {
            this.LIZLLL = null;
        }
        if (Intrinsics.areEqual(this.LIZJ, view) && Intrinsics.areEqual(view.getContentView().getParent(), this.LIZ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, view.getContentView());
            view.onHide();
            this.LIZ.setVisibility(8);
            this.LIZJ = null;
            return true;
        }
        return false;
    }
}
