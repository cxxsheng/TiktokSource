package X;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.ViewCompat;

/* renamed from: X.1CKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232821CKn extends C2232731CKe {
    public final /* synthetic */ C2232811CKm LIZ;

    public C2232821CKn(C2232811CKm c2232811CKm) {
        this.LIZ = c2232811CKm;
    }

    @Override // X.InterfaceC2232881CKt
    public final void LIZ(View view) {
        View view2;
        C2232811CKm c2232811CKm = this.LIZ;
        if (c2232811CKm.LJIILL && (view2 = c2232811CKm.LJI) != null) {
            view2.setTranslationY(0.0f);
            this.LIZ.LIZLLL.setTranslationY(0.0f);
        }
        this.LIZ.LIZLLL.setVisibility(8);
        this.LIZ.LIZLLL.setTransitioning(false);
        C2232811CKm c2232811CKm2 = this.LIZ;
        c2232811CKm2.LJIJJ = null;
        InterfaceC2232761CKh interfaceC2232761CKh = c2232811CKm2.LJIIJ;
        if (interfaceC2232761CKh != null) {
            interfaceC2232761CKh.LIZIZ(c2232811CKm2.LJIIIZ);
            c2232811CKm2.LJIIIZ = null;
            c2232811CKm2.LJIIJ = null;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.LIZ.LIZJ;
        if (actionBarOverlayLayout != null) {
            ViewCompat.requestApplyInsets(actionBarOverlayLayout);
        }
    }
}
