package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* renamed from: X.1El8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewOnTouchListenerC2294711El8 extends PopupWindow implements View.OnTouchListener {
    public int a;
    public InterfaceC2294721El9 b;
    public final DouIMTextView c;
    public float d;
    public float e;
    public float f;
    public float g;
    public ShapeDrawable h;
    public final ImageView i;
    public final int[] j;
    public InterfaceC2294701El7 k;
    public C2294691El6 l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC2294731ElA f4847m;
    public float n;
    public float o;

    public final void LIZ() {
        int[] iArrLIZIZ = LIZIZ();
        LIZJ(iArrLIZIZ[0], iArrLIZIZ[1]);
        update(iArrLIZIZ[0], iArrLIZIZ[1], getWidth(), getHeight(), true);
    }

    public final int[] LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.c, this.j);
        int[] iArr = this.j;
        return new int[]{(int) (iArr[0] + this.d), (int) (iArr[1] + this.e)};
    }

    public final void LJ() {
        setWidth(this.h.getIntrinsicWidth() + this.i.getPaddingLeft() + this.i.getPaddingRight());
        setHeight(this.h.getIntrinsicHeight() + this.i.getPaddingTop() + this.i.getPaddingBottom());
        this.i.setImageDrawable(this.h);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(this.c.getViewTreeObserver(), this.f4847m);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1ElA] */
    public ViewOnTouchListenerC2294711El8(Context context, DouIMTextView douIMTextView) {
        super(context);
        this.j = new int[2];
        this.f4847m = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1ElA
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LIZ();
            }
        };
        this.h = new ShapeDrawable(new RectShape());
        this.c = douIMTextView;
        setBackgroundDrawable(new ColorDrawable(0));
        ImageView imageView = new ImageView(context);
        this.i = imageView;
        setContentView(imageView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, this);
        setClippingEnabled(false);
        LJ();
    }

    public final void LIZJ(int i, int i2) {
        InterfaceC2294701El7 interfaceC2294701El7 = this.k;
        if (interfaceC2294701El7 == null) {
            this.i.setVisibility(0);
            return;
        }
        if (this.l == null) {
            this.l = interfaceC2294701El7.getPositionLimit();
        }
        C2294691El6 c2294691El6 = this.l;
        if (c2294691El6 == null || (i >= Integer.MIN_VALUE && i <= Integer.MAX_VALUE && i2 >= c2294691El6.LIZ && i2 <= c2294691El6.LIZIZ)) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
    }

    public final void LIZLLL(float f, float f2) {
        ViewTreeObserver viewTreeObserver = this.c.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, this.f4847m);
        }
        this.d = f;
        this.e = f2;
        this.f = f;
        this.g = f2;
        int[] iArrLIZIZ = LIZIZ();
        LIZJ(iArrLIZIZ[0], iArrLIZIZ[1]);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, this.c, 0, iArrLIZIZ[0], iArrLIZIZ[1]);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC2294721El9 interfaceC2294721El9;
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (interfaceC2294721El9 = this.b) != null) {
                    interfaceC2294721El9.LIZJ(this.f + (rawX - this.n), this.g + (rawY - this.o));
                }
            } else {
                this.f = this.d;
                this.g = this.e;
                InterfaceC2294721El9 interfaceC2294721El92 = this.b;
                if (interfaceC2294721El92 != null) {
                    interfaceC2294721El92.LIZIZ();
                    return true;
                }
            }
        } else {
            this.n = rawX;
            this.o = rawY;
            InterfaceC2294721El9 interfaceC2294721El93 = this.b;
            if (interfaceC2294721El93 != null) {
                interfaceC2294721El93.LIZ();
                return true;
            }
        }
        return true;
    }
}
