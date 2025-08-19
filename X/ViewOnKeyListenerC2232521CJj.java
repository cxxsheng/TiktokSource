package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class ViewOnKeyListenerC2232521CJj extends AbstractC2232491CJg implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context b;
    public final C1CJJ c;
    public final C1CJA d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final C1CJ6 i;
    public PopupWindow.OnDismissListener l;

    /* renamed from: m, reason: collision with root package name */
    public View f4630m;
    public View n;
    public C1CJG o;
    public ViewTreeObserver p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean u;
    public final ViewTreeObserverOnGlobalLayoutListenerC2232671CJy j = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1CJy
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (this.a.isShowing()) {
                ViewOnKeyListenerC2232521CJj viewOnKeyListenerC2232521CJj = this.a;
                if (!viewOnKeyListenerC2232521CJj.i.x) {
                    View view = viewOnKeyListenerC2232521CJj.n;
                    if (view != null && view.isShown()) {
                        this.a.i.show();
                    } else {
                        this.a.dismiss();
                    }
                }
            }
        }
    };
    public final ViewOnAttachStateChangeListenerC2232661CJx k = new View.OnAttachStateChangeListener() { // from class: X.1CJx
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = this.a.p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    this.a.p = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC2232521CJj viewOnKeyListenerC2232521CJj = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(viewOnKeyListenerC2232521CJj.p, viewOnKeyListenerC2232521CJj.j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public int f4631t = 0;

    @Override // X.AbstractC2232491CJg
    public final void LIZ(C1CJJ c1cjj) {
    }

    @Override // X.C1CJN
    public final boolean flagActionItems() {
        return false;
    }

    @Override // X.C1CJN
    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // X.C1CJN
    public final Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // X.C1CK5
    public final C1CJ0 LJIJI() {
        return this.i.c;
    }

    @Override // X.C1CK5
    public final void dismiss() {
        if (isShowing()) {
            this.i.dismiss();
        }
    }

    @Override // X.C1CK5
    public final boolean isShowing() {
        if (!this.q && this.i.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.q = true;
        this.c.close();
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.p = this.n.getViewTreeObserver();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(this.p, this.j);
            this.p = null;
        }
        this.n.removeOnAttachStateChangeListener(this.k);
        PopupWindow.OnDismissListener onDismissListener = this.l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // X.C1CK5
    public final void show() throws Throwable {
        View view;
        boolean z;
        Rect rect;
        if (!isShowing()) {
            if (!this.q && (view = this.f4630m) != null) {
                this.n = view;
                this.i.y.setOnDismissListener(this);
                C1CJ6 c1cj6 = this.i;
                c1cj6.p = this;
                c1cj6.x = true;
                c1cj6.y.setFocusable(true);
                View view2 = this.n;
                if (this.p == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.p = view2.getViewTreeObserver();
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.p, this.j);
                }
                view2.addOnAttachStateChangeListener(this.k);
                C1CJ6 c1cj62 = this.i;
                c1cj62.o = view2;
                c1cj62.l = this.f4631t;
                if (!this.r) {
                    this.s = AbstractC2232491CJg.LIZIZ(this.d, this.b, this.f);
                    this.r = true;
                }
                this.i.LIZLLL(this.s);
                this.i.y.setInputMethodMode(2);
                C1CJ6 c1cj63 = this.i;
                Rect rect2 = this.a;
                if (rect2 != null) {
                    c1cj63.getClass();
                    rect = new Rect(rect2);
                } else {
                    rect = null;
                }
                c1cj63.w = rect;
                this.i.show();
                C1CJ0 c1cj0 = this.i.c;
                c1cj0.setOnKeyListener(this);
                if (this.u && this.c.getHeaderTitle() != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), R.layout.__res_0x7f0d00b3, c1cj0, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, android.R.id.title);
                    if (textView != null) {
                        textView.setText(this.c.getHeaderTitle());
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setEnabled(false);
                    c1cj0.addHeaderView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null, false);
                }
                this.i.W8(this.d);
                this.i.show();
                return;
            }
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // X.AbstractC2232491CJg
    public final void LIZJ(View view) {
        this.f4630m = view;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJ(int i) {
        this.f4631t = i;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJI(PopupWindow.OnDismissListener onDismissListener) {
        this.l = onDismissListener;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJII(boolean z) {
        this.u = z;
    }

    @Override // X.C1CJN
    public final void setCallback(C1CJG c1cjg) {
        this.o = c1cjg;
    }

    @Override // X.AbstractC2232491CJg
    public final void LIZLLL(boolean z) {
        this.d.c = z;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJFF(int i) {
        this.i.f = i;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJIIIIZZ(int i) {
        this.i.Q8(i);
    }

    @Override // X.C1CJN
    public final void updateMenuView(boolean z) {
        this.r = false;
        C1CJA c1cja = this.d;
        if (c1cja != null) {
            c1cja.notifyDataSetChanged();
        }
    }

    @Override // X.C1CJN
    public final boolean onSubMenuSelected(C1CJL c1cjl) {
        if (c1cjl.hasVisibleItems()) {
            C2232541CJl c2232541CJl = new C2232541CJl(this.g, this.h, this.b, this.n, c1cjl, this.e);
            C1CJG c1cjg = this.o;
            c2232541CJl.LJIIIIZZ = c1cjg;
            AbstractC2232491CJg abstractC2232491CJg = c2232541CJl.LJIIIZ;
            if (abstractC2232491CJg != null) {
                abstractC2232491CJg.setCallback(c1cjg);
            }
            boolean zLJIIIZ = AbstractC2232491CJg.LJIIIZ(c1cjl);
            c2232541CJl.LJII = zLJIIIZ;
            AbstractC2232491CJg abstractC2232491CJg2 = c2232541CJl.LJIIIZ;
            if (abstractC2232491CJg2 != null) {
                abstractC2232491CJg2.LIZLLL(zLJIIIZ);
            }
            c2232541CJl.LJIIJ = this.l;
            this.l = null;
            this.c.close(false);
            C1CJ6 c1cj6 = this.i;
            int width = c1cj6.f;
            int iP8 = c1cj6.P8();
            if ((Gravity.getAbsoluteGravity(this.f4631t, ViewCompat.getLayoutDirection(this.f4630m)) & 7) == 5) {
                width += this.f4630m.getWidth();
            }
            if (!c2232541CJl.LIZIZ()) {
                if (c2232541CJl.LJFF != null) {
                    c2232541CJl.LIZLLL(width, iP8, true, true);
                }
            }
            C1CJG c1cjg2 = this.o;
            if (c1cjg2 != null) {
                c1cjg2.LIZ(c1cjl);
            }
            return true;
        }
        return false;
    }

    @Override // X.C1CJN
    public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
        if (c1cjj != this.c) {
            return;
        }
        dismiss();
        C1CJG c1cjg = this.o;
        if (c1cjg != null) {
            c1cjg.onCloseMenu(c1cjj, z);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CJy] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CJx] */
    public ViewOnKeyListenerC2232521CJj(int i, int i2, Context context, View view, C1CJJ c1cjj, boolean z) {
        this.b = context;
        this.c = c1cjj;
        this.e = z;
        this.d = new C1CJA(c1cjj, LayoutInflater.from(context), z, R.layout.__res_0x7f0d00b4);
        this.g = i;
        this.h = i2;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.__res_0x7f0700b0));
        this.f4630m = view;
        this.i = new C1CJ6(context, i, i2);
        c1cjj.addMenuPresenter(this, context);
    }
}
