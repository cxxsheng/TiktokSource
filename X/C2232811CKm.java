package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;

/* renamed from: X.1CKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232811CKm extends ActionBar implements InterfaceC2232901CKv {
    public static final Interpolator LJJII = new AccelerateInterpolator();
    public static final Interpolator LJJIII = new DecelerateInterpolator();
    public Context LIZ;
    public Context LIZIZ;
    public ActionBarOverlayLayout LIZJ;
    public ActionBarContainer LIZLLL;
    public InterfaceC2232831CKo LJ;
    public ActionBarContextView LJFF;
    public final View LJI;
    public boolean LJII;
    public C2232751CKg LJIIIIZZ;
    public C2232751CKg LJIIIZ;
    public InterfaceC2232761CKh LJIIJ;
    public boolean LJIIJJI;
    public final ArrayList<InterfaceC2232711CKc> LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public C2232841CKp LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public final C2232821CKn LJJ;
    public final C2232851CKq LJJI;
    public final C2232871CKs LJJIFFI;

    @Override // androidx.appcompat.app.ActionBar
    public final int LIZLLL() {
        return this.LJ.LLLF();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJI() {
        LJIJI(this.LIZ.getResources().getBoolean(R.bool.__res_0x7f050000));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void hide() {
        if (!this.LJIILLIIL) {
            this.LJIILLIIL = true;
            LJIJJ(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LIZIZ() {
        InterfaceC2232831CKo interfaceC2232831CKo = this.LJ;
        if (interfaceC2232831CKo != null && interfaceC2232831CKo.LLLFFI()) {
            this.LJ.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final Context LJ() {
        if (this.LIZIZ == null) {
            TypedValue typedValue = new TypedValue();
            this.LIZ.getTheme().resolveAttribute(R.attr.__res_0x7f0400ef, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.LIZIZ = new ContextThemeWrapper(this.LIZ, i);
            } else {
                this.LIZIZ = this.LIZ;
            }
        }
        return this.LIZIZ;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIIJJI(boolean z) {
        if (!this.LJII) {
            setDisplayHomeAsUpEnabled(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIIL(int i) {
        this.LJ.LLLII(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIILIIL(Drawable drawable) {
        this.LJ.LLLFF(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIILL(CharSequence charSequence) {
        this.LJ.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setSubtitle(CharSequence charSequence) {
        this.LJ.LLLIIII(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setTitle(CharSequence charSequence) {
        this.LJ.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIILJJIL(boolean z) {
        C2232841CKp c2232841CKp;
        this.LJIJJLI = z;
        if (!z && (c2232841CKp = this.LJIJJ) != null) {
            c2232841CKp.LIZ();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LIZJ(boolean z) {
        if (z == this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = z;
        int size = this.LJIIL.size();
        for (int i = 0; i < size; i++) {
            this.LJIIL.get(i).LIZ();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayHomeAsUpEnabled(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        int iLLLF = this.LJ.LLLF();
        this.LJII = true;
        this.LJ.LLLI((i & 4) | ((-5) & iLLLF));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayShowTitleEnabled(boolean z) {
        int i;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.LJ.LLLI((i & 8) | ((-9) & this.LJ.LLLF()));
    }

    public C2232811CKm(Dialog dialog) {
        new ArrayList();
        this.LJIIL = new ArrayList<>();
        this.LJIILJJIL = 0;
        this.LJIILL = true;
        this.LJIJI = true;
        this.LJJ = new C2232821CKn(this);
        this.LJJI = new C2232851CKq(this);
        this.LJJIFFI = new C2232871CKs(this);
        LJIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow()));
    }

    public final void LJIJI(boolean z) {
        this.LJIILIIL = z;
        if (!z) {
            this.LJ.LLL();
            this.LIZLLL.setTabContainer(null);
        } else {
            this.LIZLLL.setTabContainer(null);
            this.LJ.LLL();
        }
        this.LJ.LLJZIJLIL();
        this.LJ.LLJLLIL(false);
        this.LIZJ.setHasNonEmbeddedTabs(false);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final AbstractC2232801CKl LJIILLIIL(C1CL1 c1cl1) {
        C2232751CKg c2232751CKg = this.LJIIIIZZ;
        if (c2232751CKg != null) {
            c2232751CKg.LIZ();
        }
        this.LIZJ.setHideOnContentScrollEnabled(false);
        this.LJFF.LJII();
        C2232751CKg c2232751CKg2 = new C2232751CKg(this, this.LJFF.getContext(), c1cl1);
        c2232751CKg2.d.stopDispatchingItemsChanged();
        try {
            if (c2232751CKg2.e.LIZLLL(c2232751CKg2, c2232751CKg2.d)) {
                this.LJIIIIZZ = c2232751CKg2;
                c2232751CKg2.LJI();
                this.LJFF.LJFF(c2232751CKg2);
                LJIIZILJ(true);
                this.LJFF.sendAccessibilityEvent(32);
                return c2232751CKg2;
            }
            return null;
        } finally {
            c2232751CKg2.d.startDispatchingItemsChanged();
        }
    }

    public final void LJIIZILJ(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatLLJZ;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatLJ;
        if (z) {
            if (!this.LJIJ) {
                this.LJIJ = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.LIZJ;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                LJIJJ(false);
            }
        } else if (this.LJIJ) {
            this.LJIJ = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.LIZJ;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            LJIJJ(false);
        }
        if (ViewCompat.isLaidOut(this.LIZLLL)) {
            if (z) {
                viewPropertyAnimatorCompatLJ = this.LJ.LLJZ(4, 100L);
                viewPropertyAnimatorCompatLLJZ = this.LJFF.LJ(0, 200L);
            } else {
                viewPropertyAnimatorCompatLLJZ = this.LJ.LLJZ(0, 200L);
                viewPropertyAnimatorCompatLJ = this.LJFF.LJ(8, 100L);
            }
            C2232841CKp c2232841CKp = new C2232841CKp();
            c2232841CKp.LIZ.add(viewPropertyAnimatorCompatLJ);
            viewPropertyAnimatorCompatLLJZ.setStartDelay(viewPropertyAnimatorCompatLJ.getDuration());
            c2232841CKp.LIZ.add(viewPropertyAnimatorCompatLLJZ);
            c2232841CKp.LIZIZ();
            return;
        }
        if (z) {
            this.LJ.setVisibility(4);
            this.LJFF.setVisibility(0);
        } else {
            this.LJ.setVisibility(0);
            this.LJFF.setVisibility(8);
        }
    }

    public final void LJIJ(View view) {
        String simpleName;
        InterfaceC2232831CKo wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fs0);
        this.LIZJ = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action_bar);
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC2232831CKo) {
            wrapper = (InterfaceC2232831CKo) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof Toolbar) {
            wrapper = ((Toolbar) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getWrapper();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't make a decor toolbar out of ");
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                simpleName = callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getClass().getSimpleName();
            } else {
                simpleName = "null";
            }
            sb.append(simpleName);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.LJ = wrapper;
        this.LJFF = (ActionBarContextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ti);
        ActionBarContainer actionBarContainer = (ActionBarContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action_bar_container);
        this.LIZLLL = actionBarContainer;
        InterfaceC2232831CKo interfaceC2232831CKo = this.LJ;
        if (interfaceC2232831CKo != null && this.LJFF != null && actionBarContainer != null) {
            this.LIZ = interfaceC2232831CKo.getContext();
            if ((this.LJ.LLLF() & 4) != 0) {
                this.LJII = true;
            }
            Context context = this.LIZ;
            int i = context.getApplicationInfo().targetSdkVersion;
            this.LJ.LLLIIIL();
            LJIJI(context.getResources().getBoolean(R.bool.__res_0x7f050000));
            TypedArray typedArrayObtainStyledAttributes = this.LIZ.obtainStyledAttributes(null, new int[]{R.attr.__res_0x7f0400c8, R.attr.__res_0x7f04017b, R.attr.__res_0x7f04017c, R.attr.__res_0x7f0403f8, R.attr.contentInsetEnd, R.attr.__res_0x7f04042b, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.__res_0x7f04042f, R.attr.__res_0x7f0404a3, R.attr.elevation, R.attr.__res_0x7f0404fc, R.attr.__res_0x7f040637, R.attr.__res_0x7f040645, R.attr.__res_0x7f040660, R.attr.__res_0x7f040661, R.attr.__res_0x7f04068a, R.attr.__res_0x7f0406fe, R.attr.__res_0x7f040786, R.attr.__res_0x7f040890, R.attr.__res_0x7f04092d, R.attr.__res_0x7f040a05, R.attr.__res_0x7f040a3a, R.attr.__res_0x7f040a3b, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d24, R.attr.__res_0x7f040d27, R.attr.__res_0x7f040dde}, R.attr.__res_0x7f0400ea, 0);
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.LIZJ;
                if (actionBarOverlayLayout2.h) {
                    this.LJIL = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                }
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
            if (dimensionPixelSize != 0) {
                ViewCompat.setElevation(this.LIZLLL, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalStateException(C2232811CKm.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void LJIJJ(boolean z) {
        boolean z2;
        View view;
        View view2;
        View view3;
        boolean z3 = this.LJIILLIIL;
        boolean z4 = this.LJIIZILJ;
        if (!this.LJIJ && (z3 || z4)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (!this.LJIJI) {
                this.LJIJI = true;
                C2232841CKp c2232841CKp = this.LJIJJ;
                if (c2232841CKp != null) {
                    c2232841CKp.LIZ();
                }
                this.LIZLLL.setVisibility(0);
                if (this.LJIILJJIL == 0 && (this.LJIJJLI || z)) {
                    this.LIZLLL.setTranslationY(0.0f);
                    float f = -this.LIZLLL.getHeight();
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZLLL, new int[]{0, 0});
                        f -= r1[1];
                    }
                    this.LIZLLL.setTranslationY(f);
                    C2232841CKp c2232841CKp2 = new C2232841CKp();
                    ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(this.LIZLLL);
                    viewPropertyAnimatorCompatAnimate.translationY(0.0f);
                    viewPropertyAnimatorCompatAnimate.setUpdateListener(this.LJJIFFI);
                    if (!c2232841CKp2.LJ) {
                        c2232841CKp2.LIZ.add(viewPropertyAnimatorCompatAnimate);
                    }
                    if (this.LJIILL && (view3 = this.LJI) != null) {
                        view3.setTranslationY(f);
                        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate2 = ViewCompat.animate(this.LJI);
                        viewPropertyAnimatorCompatAnimate2.translationY(0.0f);
                        if (!c2232841CKp2.LJ) {
                            c2232841CKp2.LIZ.add(viewPropertyAnimatorCompatAnimate2);
                        }
                    }
                    Interpolator interpolator = LJJIII;
                    boolean z5 = c2232841CKp2.LJ;
                    if (!z5) {
                        c2232841CKp2.LIZJ = interpolator;
                        c2232841CKp2.LIZIZ = 250L;
                    }
                    C2232851CKq c2232851CKq = this.LJJI;
                    if (!z5) {
                        c2232841CKp2.LIZLLL = c2232851CKq;
                    }
                    this.LJIJJ = c2232841CKp2;
                    c2232841CKp2.LIZIZ();
                } else {
                    this.LIZLLL.setAlpha(1.0f);
                    this.LIZLLL.setTranslationY(0.0f);
                    if (this.LJIILL && (view2 = this.LJI) != null) {
                        view2.setTranslationY(0.0f);
                    }
                    this.LJJI.LIZ(null);
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.LIZJ;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.requestApplyInsets(actionBarOverlayLayout);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.LJIJI) {
            return;
        }
        this.LJIJI = false;
        C2232841CKp c2232841CKp3 = this.LJIJJ;
        if (c2232841CKp3 != null) {
            c2232841CKp3.LIZ();
        }
        if (this.LJIILJJIL == 0 && (this.LJIJJLI || z)) {
            this.LIZLLL.setAlpha(1.0f);
            this.LIZLLL.setTransitioning(true);
            C2232841CKp c2232841CKp4 = new C2232841CKp();
            float f2 = -this.LIZLLL.getHeight();
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZLLL, new int[]{0, 0});
                f2 -= r1[1];
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate3 = ViewCompat.animate(this.LIZLLL);
            viewPropertyAnimatorCompatAnimate3.translationY(f2);
            viewPropertyAnimatorCompatAnimate3.setUpdateListener(this.LJJIFFI);
            if (!c2232841CKp4.LJ) {
                c2232841CKp4.LIZ.add(viewPropertyAnimatorCompatAnimate3);
            }
            if (this.LJIILL && (view = this.LJI) != null) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate4 = ViewCompat.animate(view);
                viewPropertyAnimatorCompatAnimate4.translationY(f2);
                if (!c2232841CKp4.LJ) {
                    c2232841CKp4.LIZ.add(viewPropertyAnimatorCompatAnimate4);
                }
            }
            Interpolator interpolator2 = LJJII;
            boolean z6 = c2232841CKp4.LJ;
            if (!z6) {
                c2232841CKp4.LIZJ = interpolator2;
                c2232841CKp4.LIZIZ = 250L;
            }
            C2232821CKn c2232821CKn = this.LJJ;
            if (!z6) {
                c2232841CKp4.LIZLLL = c2232821CKn;
            }
            this.LJIJJ = c2232841CKp4;
            c2232841CKp4.LIZIZ();
            return;
        }
        this.LJJ.LIZ(null);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LJIIIIZZ(int i, KeyEvent keyEvent) {
        C1CJJ c1cjj;
        int deviceId;
        C2232751CKg c2232751CKg = this.LJIIIIZZ;
        if (c2232751CKg == null || (c1cjj = c2232751CKg.d) == null) {
            return false;
        }
        if (keyEvent != null) {
            deviceId = keyEvent.getDeviceId();
        } else {
            deviceId = -1;
        }
        int keyboardType = KeyCharacterMap.load(deviceId).getKeyboardType();
        boolean z = true;
        if (keyboardType == 1) {
            z = false;
        }
        c1cjj.setQwertyMode(z);
        return c1cjj.performShortcut(i, keyEvent, 0);
    }

    public C2232811CKm(Activity activity, boolean z) {
        new ArrayList();
        this.LJIIL = new ArrayList<>();
        this.LJIILJJIL = 0;
        this.LJIILL = true;
        this.LJIJI = true;
        this.LJJ = new C2232821CKn(this);
        this.LJJI = new C2232851CKq(this);
        this.LJJIFFI = new C2232871CKs(this);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        LJIJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if (!z) {
            this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content);
        }
    }
}
