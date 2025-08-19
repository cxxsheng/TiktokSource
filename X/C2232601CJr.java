package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;

/* renamed from: X.1CJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232601CJr extends C2232531CJk implements InterfaceC2233061CLl {
    public CharSequence C;
    public ListAdapter D;
    public final Rect E;
    public int F;
    public final /* synthetic */ AppCompatSpinner G;

    @Override // X.InterfaceC2233061CLl
    public final CharSequence getHintText() {
        return this.C;
    }

    public final void LJ() {
        int i;
        int i2;
        Drawable background = getBackground();
        if (background != null) {
            background.getPadding(this.G.h);
            if (ViewUtils.isLayoutRtl(this.G)) {
                i = this.G.h.right;
            } else {
                i = -this.G.h.left;
            }
        } else {
            Rect rect = this.G.h;
            rect.right = 0;
            rect.left = 0;
            i = 0;
        }
        int paddingLeft = this.G.getPaddingLeft();
        int paddingRight = this.G.getPaddingRight();
        int width = this.G.getWidth();
        AppCompatSpinner appCompatSpinner = this.G;
        int i3 = appCompatSpinner.g;
        if (i3 == -2) {
            int iLIZ = appCompatSpinner.LIZ((SpinnerAdapter) this.D, getBackground());
            int i4 = this.G.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.G.h;
            int i5 = (i4 - rect2.left) - rect2.right;
            if (iLIZ > i5) {
                iLIZ = i5;
            }
            LIZLLL(Math.max(iLIZ, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            LIZLLL((width - paddingLeft) - paddingRight);
        } else {
            LIZLLL(i3);
        }
        if (ViewUtils.isLayoutRtl(this.G)) {
            i2 = i + (((width - paddingRight) - this.e) - this.F);
        } else {
            i2 = i + paddingLeft + this.F;
        }
        this.f = i2;
    }

    @Override // X.InterfaceC2233061CLl
    public final void R8(CharSequence charSequence) {
        this.C = charSequence;
    }

    @Override // X.InterfaceC2233061CLl
    public final void S8(int i) {
        this.F = i;
    }

    @Override // X.C2232531CJk, X.InterfaceC2233061CLl
    public final void W8(ListAdapter listAdapter) {
        super.W8(listAdapter);
        this.D = listAdapter;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CJt, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    @Override // X.InterfaceC2233061CLl
    public final void U8(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        boolean zIsShowing = isShowing();
        LJ();
        this.y.setInputMethodMode(2);
        show();
        C1CJ0 c1cj0 = this.c;
        c1cj0.setChoiceMode(1);
        c1cj0.setTextDirection(i);
        c1cj0.setTextAlignment(i2);
        int selectedItemPosition = this.G.getSelectedItemPosition();
        C1CJ0 c1cj02 = this.c;
        if (isShowing() && c1cj02 != null) {
            c1cj02.setListSelectionHidden(false);
            c1cj02.setSelection(selectedItemPosition);
            if (c1cj02.getChoiceMode() != 0) {
                c1cj02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!zIsShowing && (viewTreeObserver = this.G.getViewTreeObserver()) != null) {
            final ?? r0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1CJt
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C2232601CJr c2232601CJr = this.a;
                    AppCompatSpinner appCompatSpinner = c2232601CJr.G;
                    c2232601CJr.getClass();
                    if (ViewCompat.isAttachedToWindow(appCompatSpinner) && appCompatSpinner.getGlobalVisibleRect(c2232601CJr.E)) {
                        this.a.LJ();
                        this.a.show();
                    } else {
                        this.a.dismiss();
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, r0);
            this.y.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1CJz
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    ViewTreeObserver viewTreeObserver2 = this.b.G.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(viewTreeObserver2, r0);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2232601CJr(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.G = appCompatSpinner;
        this.E = new Rect();
        this.o = appCompatSpinner;
        this.x = true;
        this.y.setFocusable(true);
        this.p = new AdapterView.OnItemClickListener() { // from class: X.1CJu
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                this.a.G.setSelection(i2);
                if (this.a.G.getOnItemClickListener() != null) {
                    C2232601CJr c2232601CJr = this.a;
                    c2232601CJr.G.performItemClick(view, i2, c2232601CJr.D.getItemId(i2));
                }
                this.a.dismiss();
            }
        };
    }
}
