package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: X.1CGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231851CGu implements InterfaceC2231891CGy {
    public final ViewGroupOverlay LIZ;

    @Override // X.InterfaceC2231891CGy
    public final void LIZ(View view) {
        this.LIZ.remove(view);
    }

    public C2231851CGu(ViewGroup viewGroup) {
        this.LIZ = viewGroup.getOverlay();
    }
}
