package X;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import defpackage.v2;

/* renamed from: X.1EZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2287641EZj extends RelativeLayout implements InterfaceC2287771EZw {
    public final View a;
    public C2287831Ea2 b;
    public final InterfaceC2287771EZw c;

    public View getView() {
        View view = this.a;
        if (view == null) {
            return this;
        }
        return view;
    }

    public boolean LJ() {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this && interfaceC2287771EZw.LJ()) {
            return true;
        }
        return false;
    }

    public C2287831Ea2 getSpinnerStyle() {
        int i;
        C2287831Ea2 c2287831Ea2 = this.b;
        if (c2287831Ea2 != null) {
            return c2287831Ea2;
        }
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            return interfaceC2287771EZw.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof C618820O8v) {
                C2287831Ea2 c2287831Ea22 = ((C618820O8v) layoutParams).LIZIZ;
                this.b = c2287831Ea22;
                if (c2287831Ea22 != null) {
                    return c2287831Ea22;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                C2287831Ea2[] c2287831Ea2Arr = C2287831Ea2.LJI;
                int i2 = 0;
                do {
                    C2287831Ea2 c2287831Ea23 = c2287831Ea2Arr[i2];
                    if (c2287831Ea23.LIZIZ) {
                        this.b = c2287831Ea23;
                        return c2287831Ea23;
                    }
                    i2++;
                } while (i2 < 5);
            }
        }
        C2287831Ea2 c2287831Ea24 = C2287831Ea2.LIZJ;
        this.b = c2287831Ea24;
        return c2287831Ea24;
    }

    public void setPrimaryColors(int... iArr) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            interfaceC2287771EZw.setPrimaryColors(iArr);
        }
    }

    public boolean LIZIZ(boolean z) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if ((interfaceC2287771EZw instanceof InterfaceC2287851Ea4) && ((InterfaceC2287851Ea4) interfaceC2287771EZw).LIZIZ(z)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if ((obj instanceof InterfaceC2287771EZw) && getView() == ((InterfaceC2287771EZw) obj).getView()) {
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
    public AbstractC2287641EZj(View view) {
        InterfaceC2287771EZw interfaceC2287771EZw;
        super(view.getContext(), null, 0);
        if (view instanceof InterfaceC2287771EZw) {
            interfaceC2287771EZw = (InterfaceC2287771EZw) view;
        } else {
            interfaceC2287771EZw = null;
        }
        this.a = view;
        this.c = interfaceC2287771EZw;
        if ((this instanceof C0O11) && (interfaceC2287771EZw instanceof InterfaceC564930Lyy) && interfaceC2287771EZw.getSpinnerStyle() == C2287831Ea2.LJFF) {
            interfaceC2287771EZw.getView().setScaleY(-1.0f);
        } else {
            if (!(this instanceof C0O12) || !(interfaceC2287771EZw instanceof InterfaceC2287851Ea4) || interfaceC2287771EZw.getSpinnerStyle() != C2287831Ea2.LJFF) {
                return;
            }
            interfaceC2287771EZw.getView().setScaleY(-1.0f);
        }
    }

    public int LJIILL(SmartRefreshLayout smartRefreshLayout, boolean z) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            return interfaceC2287771EZw.LJIILL(smartRefreshLayout, z);
        }
        return 0;
    }

    public AbstractC2287641EZj(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void LJIIIIZZ(float f, int i, int i2) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            interfaceC2287771EZw.LJIIIIZZ(f, i, i2);
        }
    }

    public void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            interfaceC2287771EZw.LJIIJ(refreshLayout, i, i2);
        }
    }

    public void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            interfaceC2287771EZw.LJIILIIL(refreshLayout, i, i2);
        }
    }

    public void LJIILLIIL(RefreshLayout refreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            if ((this instanceof C0O11) && (interfaceC2287771EZw instanceof InterfaceC564930Lyy)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof C0O12) && (interfaceC2287771EZw instanceof InterfaceC2287851Ea4)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            InterfaceC2287771EZw interfaceC2287771EZw2 = this.c;
            if (interfaceC2287771EZw2 != null) {
                interfaceC2287771EZw2.LJIILLIIL(refreshLayout, refreshState, refreshState2);
            }
        }
    }

    public void LJIILJJIL(C2287631EZi c2287631EZi, int i, int i2) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            interfaceC2287771EZw.LJIILJJIL(c2287631EZi, i, i2);
            return;
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C618820O8v)) {
            return;
        }
        int i3 = ((C618820O8v) layoutParams).LIZ;
        SmartRefreshLayout smartRefreshLayout = c2287631EZi.LIZ;
        if (smartRefreshLayout.v2 == null && i3 != 0) {
            smartRefreshLayout.v2 = new Paint();
        }
        if (equals(c2287631EZi.LIZ.g2)) {
            c2287631EZi.LIZ.P2 = i3;
        } else {
            if (!equals(c2287631EZi.LIZ.p2)) {
                return;
            }
            c2287631EZi.LIZ.T2 = i3;
        }
    }

    public void LIZ(float f, int i, int i2, boolean z, int i3) {
        InterfaceC2287771EZw interfaceC2287771EZw = this.c;
        if (interfaceC2287771EZw != null && interfaceC2287771EZw != this) {
            interfaceC2287771EZw.LIZ(f, i, i2, z, i3);
        }
    }
}
