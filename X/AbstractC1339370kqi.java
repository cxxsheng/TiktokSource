package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.Rect;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0kqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1339370kqi {
    public final Rect LIZ = new Rect();
    public View LIZIZ;
    public C1339240kqV LIZJ;
    public ACListenerS16S0200000_2 LIZLLL;
    public Function0<Unit> LJ;

    public abstract View LIZIZ();

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public final void LIZ() {
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
            LIZJ();
        }
    }

    public final void LJ(C1339240kqV c1339240kqV) {
        this.LIZJ = c1339240kqV;
        View viewLIZIZ = this.LIZIZ;
        if (viewLIZIZ == null) {
            viewLIZIZ = LIZIZ();
            this.LIZIZ = viewLIZIZ;
        }
        viewLIZIZ.setVisibility(0);
        LIZLLL();
    }
}
