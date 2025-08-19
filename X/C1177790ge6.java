package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ge6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177790ge6 extends C1177600gdn {
    public final View LJI;
    public float LJII;
    public float LJIIIIZZ;

    @Override // X.C1177600gdn
    public final float LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C1177600gdn, X.InterfaceC1177850geC
    public final View getTargetView() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1177790ge6(View targetView) {
        super(targetView);
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LJI = targetView;
    }

    @Override // X.C1177600gdn, X.InterfaceC1177850geC
    public final void LIZ(float f) {
        this.LJI.setTranslationY((this.LIZLLL * this.LJFF) + f + this.LJII);
        this.LJIIIIZZ = f;
    }
}
