package X;

import X.C1EM1;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.core.widget.PopupWindowCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EM1, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EM1<T extends C1EM1> implements PopupWindow.OnDismissListener {
    public PopupWindow a;
    public Context b;
    public View c;
    public int g;
    public View i;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4780m;
    public boolean n;
    public boolean d = true;
    public int e = -2;
    public int f = -2;
    public boolean h = true;
    public int j = 2;
    public int k = 1;

    public final View LIZLLL() {
        PopupWindow popupWindow = this.a;
        if (popupWindow != null) {
            return popupWindow.getContentView();
        }
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        PopupWindow popupWindow = this.a;
        if (popupWindow != null && popupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.a);
        }
    }

    public final void LIZ() {
        if (this.a == null) {
            this.a = new PopupWindow();
        }
        View view = this.c;
        if (view != null) {
            this.a.setContentView(view);
            int i = this.e;
            if (i <= 0 && i != -2 && i != -1) {
                this.a.setWidth(-2);
            } else {
                this.a.setWidth(i);
            }
            int i2 = this.f;
            if (i2 <= 0 && i2 != -2 && i2 != -1) {
                this.a.setHeight(-2);
            } else {
                this.a.setHeight(i2);
            }
            View viewLIZLLL = LIZLLL();
            if (this.e <= 0 || this.f <= 0) {
                viewLIZLLL.measure(0, 0);
                if (this.e <= 0) {
                    this.e = viewLIZLLL.getMeasuredWidth();
                }
                if (this.f <= 0) {
                    this.f = viewLIZLLL.getMeasuredHeight();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(LIZLLL().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1EM2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.LIZLLL().getViewTreeObserver(), this);
                    C1EM1 c1em1 = this.a;
                    c1em1.e = c1em1.LIZLLL().getWidth();
                    C1EM1 c1em12 = this.a;
                    c1em12.f = c1em12.LIZLLL().getHeight();
                    this.a.getClass();
                    this.a.getClass();
                    PopupWindow popupWindow = this.a.a;
                    if (popupWindow != null && popupWindow.isShowing()) {
                        C1EM1 c1em13 = this.a;
                        if (c1em13.n) {
                            int i3 = c1em13.e;
                            int i4 = c1em13.f;
                            View view2 = c1em13.i;
                            int i5 = c1em13.j;
                            int i6 = c1em13.k;
                            int i7 = c1em13.l;
                            int i8 = c1em13.f4780m;
                            if (c1em13.a != null) {
                                c1em13.a.update(view2, C1EM1.LIZIZ(i6, i3, i7, view2), C1EM1.LIZJ(i5, i4, i8, view2), i3, i4);
                            }
                        }
                    }
                }
            });
            this.a.setInputMethodMode(0);
            this.a.setSoftInputMode(1);
            int i3 = this.g;
            if (i3 != 0) {
                this.a.setAnimationStyle(i3);
            }
            if (!this.h) {
                this.a.setTouchable(true);
                this.a.setFocusable(true);
                this.a.setOutsideTouchable(false);
                this.a.setBackgroundDrawable(null);
                this.a.getContentView().setFocusable(true);
                this.a.getContentView().setFocusableInTouchMode(true);
                this.a.getContentView().setOnKeyListener(new View.OnKeyListener() { // from class: X.1EM3
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view2, int i4, KeyEvent keyEvent) {
                        if (i4 == 4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.a.a);
                            return true;
                        }
                        return false;
                    }
                });
                this.a.setTouchInterceptor(new ATListenerS653S0100000_49(this, 22));
            } else {
                this.a.setTouchable(true);
                this.a.setFocusable(this.d);
                this.a.setOutsideTouchable(true);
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

    public final void LJ(View view, int i, int i2, int i3, int i4) {
        if (!this.n) {
            this.n = true;
        }
        if (this.a == null) {
            LIZ();
        }
        this.i = view;
        this.l = i3;
        this.f4780m = i4;
        this.j = i;
        this.k = i2;
        PopupWindowCompat.showAsDropDown(this.a, view, LIZIZ(i2, this.e, i3, view), LIZJ(i, this.f, this.f4780m, view), 0);
    }
}
