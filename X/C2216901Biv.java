package X;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.1Biv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216901Biv implements InterfaceC2216961Bj1 {
    public InterfaceC2216961Bj1 LIZ;
    public final ViewGroup LIZIZ;

    @Override // X.InterfaceC2216961Bj1
    public final void clean() {
        this.LIZ.clean();
    }

    @Override // X.InterfaceC2216961Bj1
    public final void recycle() {
        this.LIZ.recycle();
    }

    public C2216901Biv(ViewGroup viewGroup) {
        this.LIZIZ = viewGroup;
        this.LIZ = new C2219971Bns(viewGroup);
    }

    @Override // X.InterfaceC2216961Bj1
    public final void LIZ(Canvas canvas, View view, View view2, C2217061BjB c2217061BjB) {
        this.LIZ.LIZ(canvas, view, view2, c2217061BjB);
    }
}
