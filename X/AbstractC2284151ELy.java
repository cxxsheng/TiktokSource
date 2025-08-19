package X;

import X.AbstractC2284151ELy;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1ELy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2284151ELy<T extends AbstractC2284151ELy> implements PopupWindow.OnDismissListener {
    public C1FXM a;
    public Context b;
    public View c;
    public long i;
    public View k;
    public int n;
    public int o;
    public boolean p;
    public boolean d = true;
    public boolean e = true;
    public int f = -2;
    public int g = -2;
    public boolean h = true;
    public int j = 1;
    public int l = 2;

    /* renamed from: m, reason: collision with root package name */
    public int f4779m = 1;

    public final View LIZLLL() {
        C1FXM c1fxm = this.a;
        if (c1fxm != null) {
            return c1fxm.getContentView();
        }
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1FXM c1fxm = this.a;
        if (c1fxm != null && c1fxm.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
        }
    }

    public final void LIZ() {
        if (this.a == null) {
            this.a = new C1FXM();
        }
        View view = this.c;
        if (view != null) {
            this.a.setContentView(view);
            int i = this.f;
            if (i <= 0 && i != -2 && i != -1) {
                this.a.setWidth(-2);
            } else {
                this.a.setWidth(i);
            }
            int i2 = this.g;
            if (i2 <= 0 && i2 != -2 && i2 != -1) {
                this.a.setHeight(-2);
            } else {
                this.a.setHeight(i2);
            }
            View viewLIZLLL = LIZLLL();
            if (this.f <= 0 || this.g <= 0) {
                viewLIZLLL.measure(0, 0);
                if (this.f <= 0) {
                    this.f = viewLIZLLL.getMeasuredWidth();
                }
                if (this.g <= 0) {
                    this.g = viewLIZLLL.getMeasuredHeight();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(LIZLLL().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1ELz
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.LIZLLL().getViewTreeObserver(), this);
                    AbstractC2284151ELy abstractC2284151ELy = this.a;
                    abstractC2284151ELy.f = abstractC2284151ELy.LIZLLL().getWidth();
                    AbstractC2284151ELy abstractC2284151ELy2 = this.a;
                    abstractC2284151ELy2.g = abstractC2284151ELy2.LIZLLL().getHeight();
                    this.a.getClass();
                    this.a.getClass();
                    C1FXM c1fxm = this.a.a;
                    if (c1fxm != null && c1fxm.isShowing()) {
                        AbstractC2284151ELy abstractC2284151ELy3 = this.a;
                        if (abstractC2284151ELy3.p) {
                            int i3 = abstractC2284151ELy3.f;
                            int i4 = abstractC2284151ELy3.g;
                            View view2 = abstractC2284151ELy3.k;
                            int i5 = abstractC2284151ELy3.l;
                            int i6 = abstractC2284151ELy3.f4779m;
                            int i7 = abstractC2284151ELy3.n;
                            int i8 = abstractC2284151ELy3.o;
                            if (abstractC2284151ELy3.a != null) {
                                abstractC2284151ELy3.a.update(view2, AbstractC2284151ELy.LIZIZ(i6, i3, i7, view2), AbstractC2284151ELy.LIZJ(i5, i4, i8, view2), i3, i4);
                            }
                        }
                    }
                }
            });
            this.a.setInputMethodMode(0);
            this.a.setSoftInputMode(1);
            C1FXM c1fxm = this.a;
            c1fxm.LIZJ = this.i;
            c1fxm.LIZIZ = this.j;
            if (!this.h) {
                c1fxm.setFocusable(true);
                this.a.setOutsideTouchable(false);
                this.a.setBackgroundDrawable(null);
                this.a.getContentView().setFocusable(true);
                this.a.getContentView().setFocusableInTouchMode(true);
                this.a.getContentView().setOnKeyListener(new View.OnKeyListener() { // from class: X.12gy
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                        if (i3 == 4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a.a);
                            return true;
                        }
                        return false;
                    }
                });
                this.a.setTouchInterceptor(new ATListenerS653S0100000_49(this, 19));
            } else {
                c1fxm.setFocusable(this.d);
                this.a.setOutsideTouchable(this.e);
                this.a.setBackgroundDrawable(new ColorDrawable(0));
            }
            this.a.setOnDismissListener(this);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The content view is null,the layoutId=");
        sb.append(0);
        sb.append(",appContext=");
        sb.append(this.b);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void LJ(View view) {
        if (!this.p) {
            this.p = true;
        }
        if (this.a == null) {
            LIZ();
        }
        this.k = view;
        this.n = 0;
        this.o = 0;
        this.l = 2;
        this.f4779m = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this.a, view, LIZIZ(0, this.f, 0, view), LIZJ(2, this.g, this.o, view), 0);
    }

    public static int LIZIZ(int i, int i2, int i3, View view) {
        int width;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        i2 -= view.getWidth();
                    } else {
                        return i3;
                    }
                } else {
                    width = view.getWidth();
                }
            }
            return i3 - i2;
        }
        width = (view.getWidth() / 2) - (i2 / 2);
        return i3 + width;
    }

    public static int LIZJ(int i, int i2, int i3, View view) {
        int height;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        return i3;
                    }
                } else {
                    height = view.getHeight();
                }
            } else {
                i2 += view.getHeight();
            }
            return i3 - i2;
        }
        height = (view.getHeight() / 2) + (i2 / 2);
        return i3 - height;
    }
}
