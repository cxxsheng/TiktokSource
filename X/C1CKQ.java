package X;

import Y.ACListenerS49S0200000_37;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CKQ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CKQ implements InterfaceC2232831CKo {
    public final Toolbar LIZ;
    public int LIZIZ;
    public C834900WiL LIZJ;
    public View LIZLLL;
    public Drawable LJ;
    public Drawable LJFF;
    public Drawable LJI;
    public boolean LJII;
    public CharSequence LJIIIIZZ;
    public CharSequence LJIIIZ;
    public CharSequence LJIIJ;
    public Window.Callback LJIIJJI;
    public boolean LJIIL;
    public ActionMenuPresenter LJIILIIL;
    public int LJIILJJIL;
    public Drawable LJIILL;

    @Override // X.InterfaceC2232831CKo
    public final void LIZJ() {
        this.LJIIL = true;
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLJLL() {
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLJZIJLIL() {
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLIIIL() {
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC2232831CKo
    public final Toolbar LLJLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2232831CKo
    public final int LLLF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2232831CKo
    public final boolean LIZ() {
        return this.LIZ.hideOverflowMenu();
    }

    @Override // X.InterfaceC2232831CKo
    public final boolean LIZIZ() {
        return this.LIZ.showOverflowMenu();
    }

    @Override // X.InterfaceC2232831CKo
    public final boolean LIZLLL() {
        return this.LIZ.isOverflowMenuShowing();
    }

    @Override // X.InterfaceC2232831CKo
    public final boolean LJ() {
        return this.LIZ.isOverflowMenuShowPending();
    }

    @Override // X.InterfaceC2232831CKo
    public final boolean LJFF() {
        return this.LIZ.canShowOverflowMenu();
    }

    @Override // X.InterfaceC2232831CKo
    public final boolean LLLFFI() {
        return this.LIZ.hasExpandedActionView();
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLIIIIL() {
        this.LIZ.dismissPopupMenus();
    }

    @Override // X.InterfaceC2232831CKo
    public final void collapseActionView() {
        this.LIZ.collapseActionView();
    }

    @Override // X.InterfaceC2232831CKo
    public final Context getContext() {
        return this.LIZ.getContext();
    }

    @Override // X.InterfaceC2232831CKo
    public final CharSequence getTitle() {
        return this.LIZ.getTitle();
    }

    public final void LJII() {
        if ((this.LIZIZ & 4) != 0) {
            if (TextUtils.isEmpty(this.LJIIJ)) {
                this.LIZ.setNavigationContentDescription(this.LJIILJJIL);
            } else {
                this.LIZ.setNavigationContentDescription(this.LJIIJ);
            }
        }
    }

    public final void LJIIIIZZ() {
        Drawable drawable;
        int i = this.LIZIZ;
        if ((i & 2) != 0) {
            if ((i & 1) == 0 || (drawable = this.LJFF) == null) {
                drawable = this.LJ;
            }
        } else {
            drawable = null;
        }
        this.LIZ.setLogo(drawable);
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLL() {
        C834900WiL c834900WiL = this.LIZJ;
        if (c834900WiL != null) {
            ViewParent parent = c834900WiL.getParent();
            Toolbar toolbar = this.LIZ;
            if (parent == toolbar) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(toolbar, this.LIZJ);
            }
        }
        this.LIZJ = null;
    }

    @Override // X.InterfaceC2232831CKo
    public final void setWindowCallback(Window.Callback callback) {
        this.LJIIJJI = callback;
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLJLLIL(boolean z) {
        this.LIZ.setCollapsible(z);
    }

    @Override // X.InterfaceC2232831CKo
    public final void setIcon(Drawable drawable) {
        this.LJ = drawable;
        LJIIIIZZ();
    }

    @Override // X.InterfaceC2232831CKo
    public final void setVisibility(int i) {
        this.LIZ.setVisibility(i);
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLIIII(CharSequence charSequence) {
        this.LJIIIZ = charSequence;
        if ((this.LIZIZ & 8) != 0) {
            this.LIZ.setSubtitle(charSequence);
        }
    }

    @Override // X.InterfaceC2232831CKo
    public final void setIcon(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = AppCompatResources.getDrawable(getContext(), i);
        } else {
            drawable = null;
        }
        setIcon(drawable);
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLFF(Drawable drawable) {
        this.LJI = drawable;
        if ((this.LIZIZ & 4) != 0) {
            Toolbar toolbar = this.LIZ;
            if (drawable == null) {
                drawable = this.LJIILL;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.LIZ.setNavigationIcon((Drawable) null);
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLFZ(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = AppCompatResources.getDrawable(getContext(), i);
        } else {
            drawable = null;
        }
        this.LJFF = drawable;
        LJIIIIZZ();
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLII(int i) {
        String string;
        if (i == 0) {
            string = null;
        } else {
            string = getContext().getString(i);
        }
        this.LJIIJ = string;
        LJII();
    }

    @Override // X.InterfaceC2232831CKo
    public final void setTitle(CharSequence charSequence) {
        this.LJII = true;
        this.LJIIIIZZ = charSequence;
        if ((this.LIZIZ & 8) != 0) {
            this.LIZ.setTitle(charSequence);
        }
    }

    @Override // X.InterfaceC2232831CKo
    public final void setWindowTitle(CharSequence charSequence) {
        if (!this.LJII) {
            this.LJIIIIZZ = charSequence;
            if ((this.LIZIZ & 8) != 0) {
                this.LIZ.setTitle(charSequence);
            }
        }
    }

    @Override // X.InterfaceC2232831CKo
    public final void LLLI(int i) {
        View view;
        int i2 = this.LIZIZ ^ i;
        this.LIZIZ = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    LJII();
                }
                if ((this.LIZIZ & 4) != 0) {
                    Toolbar toolbar = this.LIZ;
                    Drawable drawable = this.LJI;
                    if (drawable == null) {
                        drawable = this.LJIILL;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    this.LIZ.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                LJIIIIZZ();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.LIZ.setTitle(this.LJIIIIZZ);
                    this.LIZ.setSubtitle(this.LJIIIZ);
                } else {
                    this.LIZ.setTitle((CharSequence) null);
                    this.LIZ.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.LIZLLL) != null) {
                if ((i & 16) != 0) {
                    this.LIZ.addView(view);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, view);
                }
            }
        }
    }

    @Override // X.InterfaceC2232831CKo
    public final ViewPropertyAnimatorCompat LLJZ(final int i, long j) {
        float f;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(this.LIZ);
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        viewPropertyAnimatorCompatAnimate.alpha(f);
        viewPropertyAnimatorCompatAnimate.setDuration(j);
        viewPropertyAnimatorCompatAnimate.setListener(new C2232731CKe() { // from class: X.1CKb
            public boolean LIZ;

            @Override // X.C2232731CKe, X.InterfaceC2232881CKt
            public final void onAnimationStart() {
                this.LIZJ.LIZ.setVisibility(0);
            }

            @Override // X.C2232731CKe, X.InterfaceC2232881CKt
            public final void LIZIZ(View view) {
                this.LIZ = true;
            }

            @Override // X.InterfaceC2232881CKt
            public final void LIZ(View view) {
                if (!this.LIZ) {
                    this.LIZJ.LIZ.setVisibility(i);
                }
            }
        });
        return viewPropertyAnimatorCompatAnimate;
    }

    @Override // X.InterfaceC2232831CKo
    public final void LJI(C1CJJ c1cjj, C1CLD c1cld) {
        if (this.LJIILIIL == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.LIZ.getContext());
            this.LJIILIIL = actionMenuPresenter;
            actionMenuPresenter.i = R.id.ud;
        }
        this.LJIILIIL.e = c1cld;
        this.LIZ.setMenu(c1cjj, this.LJIILIIL);
    }

    public C1CKQ(Toolbar toolbar, boolean z) throws Throwable {
        boolean z2;
        Drawable drawable;
        this.LIZ = toolbar;
        this.LJIIIIZZ = toolbar.getTitle();
        this.LJIIIZ = toolbar.getSubtitle();
        if (this.LJIIIIZZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJII = z2;
        this.LJI = toolbar.getNavigationIcon();
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(toolbar.getContext(), null, new int[]{R.attr.__res_0x7f0400c8, R.attr.__res_0x7f04017b, R.attr.__res_0x7f04017c, R.attr.__res_0x7f0403f8, R.attr.contentInsetEnd, R.attr.__res_0x7f04042b, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.__res_0x7f04042f, R.attr.__res_0x7f0404a3, R.attr.elevation, R.attr.__res_0x7f0404fc, R.attr.__res_0x7f040637, R.attr.__res_0x7f040645, R.attr.__res_0x7f040660, R.attr.__res_0x7f040661, R.attr.__res_0x7f04068a, R.attr.__res_0x7f0406fe, R.attr.__res_0x7f040786, R.attr.__res_0x7f040890, R.attr.__res_0x7f04092d, R.attr.__res_0x7f040a05, R.attr.__res_0x7f040a3a, R.attr.__res_0x7f040a3b, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d24, R.attr.__res_0x7f040d27, R.attr.__res_0x7f040dde}, R.attr.__res_0x7f0400ea, 0);
        int i = 15;
        this.LJIILL = tintTypedArrayObtainStyledAttributes.getDrawable(15);
        if (z) {
            CharSequence text = tintTypedArrayObtainStyledAttributes.getText(25);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = tintTypedArrayObtainStyledAttributes.getText(26);
            if (!TextUtils.isEmpty(text2)) {
                LLLIIII(text2);
            }
            Drawable drawable2 = tintTypedArrayObtainStyledAttributes.getDrawable(20);
            if (drawable2 != null) {
                this.LJFF = drawable2;
                LJIIIIZZ();
            }
            Drawable drawable3 = tintTypedArrayObtainStyledAttributes.getDrawable(17);
            if (drawable3 != null) {
                setIcon(drawable3);
            }
            if (this.LJI == null && (drawable = this.LJIILL) != null) {
                LLLFF(drawable);
            }
            LLLI(tintTypedArrayObtainStyledAttributes.getInt(12, 0));
            int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(10, 0);
            if (resourceId != 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(toolbar.getContext()), resourceId, toolbar, false);
                View view = this.LIZLLL;
                if (view != null && (this.LIZIZ & 16) != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(toolbar, view);
                }
                this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (this.LIZIZ & 16) != 0) {
                    toolbar.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                LLLI(this.LIZIZ | 16);
            }
            int layoutDimension = tintTypedArrayObtainStyledAttributes.LIZIZ.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(toolbar, layoutParams);
            }
            int iLIZ = tintTypedArrayObtainStyledAttributes.LIZ(8, -1);
            int iLIZ2 = tintTypedArrayObtainStyledAttributes.LIZ(4, -1);
            if (iLIZ >= 0 || iLIZ2 >= 0) {
                toolbar.setContentInsetsRelative(Math.max(iLIZ, 0), Math.max(iLIZ2, 0));
            }
            int resourceId2 = tintTypedArrayObtainStyledAttributes.getResourceId(28, 0);
            if (resourceId2 != 0) {
                toolbar.setTitleTextAppearance(toolbar.getContext(), resourceId2);
            }
            int resourceId3 = tintTypedArrayObtainStyledAttributes.getResourceId(27, 0);
            if (resourceId3 != 0) {
                toolbar.setSubtitleTextAppearance(toolbar.getContext(), resourceId3);
            }
            int resourceId4 = tintTypedArrayObtainStyledAttributes.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.LJIILL = toolbar.getNavigationIcon();
            } else {
                i = 11;
            }
            this.LIZIZ = i;
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        if (R.string.__res_0x7f110143 != this.LJIILJJIL) {
            this.LJIILJJIL = R.string.__res_0x7f110143;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                LLLII(this.LJIILJJIL);
            }
        }
        this.LJIIJ = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new ACListenerS49S0200000_37(this, 0));
    }
}
