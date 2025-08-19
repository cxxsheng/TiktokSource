package X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849800XFf {
    public final Function0<View> LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public InterfaceC849730XEy LJI;
    public float LJII;
    public final Rect LJIIIIZZ;

    public final void LIZIZ() {
        View viewInvoke;
        if (!this.LJFF && this.LIZIZ && this.LIZJ) {
            if ((this.LIZLLL || this.LJ) && (viewInvoke = this.LIZ.invoke()) != null) {
                boolean localVisibleRect = viewInvoke.getLocalVisibleRect(this.LJIIIIZZ);
                if (viewInvoke.isShown() && localVisibleRect) {
                    if (this.LJII > 0.0f) {
                        Rect rect = this.LJIIIIZZ;
                        if (Math.abs(rect.bottom - rect.top) > viewInvoke.getHeight() * this.LJII) {
                            Rect rect2 = this.LJIIIIZZ;
                            if (Math.abs(rect2.right - rect2.left) <= viewInvoke.getWidth() * this.LJII) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    this.LJFF = true;
                    InterfaceC849730XEy interfaceC849730XEy = this.LJI;
                    if (interfaceC849730XEy != null) {
                        interfaceC849730XEy.LIZ();
                    }
                }
            }
        }
    }

    public final void LIZ(boolean z) {
        this.LIZJ = z;
        if (z) {
            LIZIZ();
        } else {
            this.LJFF = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C849800XFf(Function0<? extends View> getView, String businessId) {
        Intrinsics.checkNotNullParameter(getView, "getView");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = getView;
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJIIIIZZ = new Rect();
    }
}
