package X;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.smartrefresh.layout.constant.RefreshState;
import defpackage.v2;

/* renamed from: X.1ET1, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1ET1 extends RelativeLayout implements C1ET2 {
    public final View a;
    public C1ET0 b;
    public final C1ET2 c;

    @Override // X.C1ET2
    public View getView() {
        View view = this.a;
        if (view == null) {
            return this;
        }
        return view;
    }

    public boolean LJ() {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this && c1et2.LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1ET2
    public C1ET0 getSpinnerStyle() {
        int i;
        C1ET0 c1et0 = this.b;
        if (c1et0 != null) {
            return c1et0;
        }
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            return c1et2.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof C2285981ESz) {
                C1ET0 c1et02 = ((C2285981ESz) layoutParams).LIZIZ;
                this.b = c1et02;
                if (c1et02 != null) {
                    return c1et02;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                C1ET0[] c1et0Arr = C1ET0.LJI;
                int i2 = 0;
                do {
                    C1ET0 c1et03 = c1et0Arr[i2];
                    if (c1et03.LIZIZ) {
                        this.b = c1et03;
                        return c1et03;
                    }
                    i2++;
                } while (i2 < 5);
            }
        }
        C1ET0 c1et04 = C1ET0.LIZJ;
        this.b = c1et04;
        return c1et04;
    }

    public C1ET1(Context context) {
        super(context, null, 0);
    }

    public void setPrimaryColors(int... iArr) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            c1et2.setPrimaryColors(iArr);
        }
    }

    public final boolean LIZIZ(boolean z) {
        C1ET2 c1et2 = this.c;
        if ((c1et2 instanceof C1ET4) && ((C1ET4) c1et2).LIZIZ(z)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if ((obj instanceof C1ET2) && getView() == ((C1ET2) obj).getView()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1ET1(View view) {
        C1ET2 c1et2;
        super(view.getContext(), null, 0);
        if (view instanceof C1ET2) {
            c1et2 = (C1ET2) view;
        } else {
            c1et2 = null;
        }
        this.a = view;
        this.c = c1et2;
        if ((this instanceof C1AKO) && (c1et2 instanceof C1ET5) && c1et2.getSpinnerStyle() == C1ET0.LJFF) {
            c1et2.getView().setScaleY(-1.0f);
        } else {
            if (!(this instanceof C1AKP) || !(c1et2 instanceof C1ET4) || c1et2.getSpinnerStyle() != C1ET0.LJFF) {
                return;
            }
            c1et2.getView().setScaleY(-1.0f);
        }
    }

    public int LJIIIZ(C1EZB c1ezb, boolean z) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            return c1et2.LJIIIZ(c1ezb, z);
        }
        return 0;
    }

    public void LJIIIIZZ(float f, int i, int i2) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            c1et2.LJIIIIZZ(f, i, i2);
        }
    }

    public void LJIILIIL(InterfaceC2285931ESu interfaceC2285931ESu, int i, int i2) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            c1et2.LJIILIIL(interfaceC2285931ESu, i, i2);
        }
    }

    public void LJIIZILJ(InterfaceC2285931ESu interfaceC2285931ESu, int i, int i2) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            c1et2.LJIIZILJ(interfaceC2285931ESu, i, i2);
        }
    }

    public void LJIILJJIL(InterfaceC2285931ESu interfaceC2285931ESu, RefreshState refreshState, RefreshState refreshState2) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            if ((this instanceof C1AKO) && (c1et2 instanceof C1ET5)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof C1AKP) && (c1et2 instanceof C1ET4)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            C1ET2 c1et22 = this.c;
            if (c1et22 != null) {
                c1et22.LJIILJJIL(interfaceC2285931ESu, refreshState, refreshState2);
            }
        }
    }

    @Override // X.C1ET2
    public final void LJIILLIIL(C1EZC c1ezc, int i, int i2) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            c1et2.LJIILLIIL(c1ezc, i, i2);
            return;
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C2285981ESz)) {
            return;
        }
        int i3 = ((C2285981ESz) layoutParams).LIZ;
        C1EZB c1ezb = c1ezc.LIZ;
        if (c1ezb.v2 == null && i3 != 0) {
            c1ezb.v2 = new Paint();
        }
        if (equals(c1ezc.LIZ.g2)) {
            c1ezc.LIZ.P2 = i3;
        } else {
            if (!equals(c1ezc.LIZ.p2)) {
                return;
            }
            c1ezc.LIZ.T2 = i3;
        }
    }

    public void LIZ(float f, int i, int i2, boolean z, int i3) {
        C1ET2 c1et2 = this.c;
        if (c1et2 != null && c1et2 != this) {
            c1et2.LIZ(f, i, i2, z, i3);
        }
    }
}
