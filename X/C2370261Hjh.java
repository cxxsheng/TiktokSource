package X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;

/* renamed from: X.1Hjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370261Hjh extends Drawable implements Drawable.Callback {
    public Runnable mAnimationRunnable;
    public C2368661Hh7 mBlockInvalidateCallback;
    public Drawable mCurrDrawable;
    public AbstractC2370281Hjj mDrawableContainerState;
    public long mEnterAnimationEnd;
    public long mExitAnimationEnd;
    public boolean mHasAlpha;
    public Rect mHotspotBounds;
    public Drawable mLastDrawable;
    public boolean mMutated;
    public int mAlpha = 255;
    public int mCurIndex = -1;

    public AbstractC2370281Hjj cloneConstantState() {
        return this.mDrawableContainerState;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.mCurrDrawable;
    }

    public int getCurrentIndex() {
        return this.mCurIndex;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.mDrawableContainerState.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.mDrawableContainerState.LJJIII;
    }

    private boolean needsMirroring() {
        if (isAutoMirrored() && DrawableCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public void clearMutated() {
        this.mDrawableContainerState.getClass();
        this.mMutated = false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        return changingConfigurations | abstractC2370281Hjj.LJ | abstractC2370281Hjj.LIZLLL;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIIJJI) {
            if (!abstractC2370281Hjj.LJIIL) {
                abstractC2370281Hjj.LIZIZ();
            }
            return abstractC2370281Hjj.LJIILJJIL;
        }
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIIJJI) {
            if (!abstractC2370281Hjj.LJIIL) {
                abstractC2370281Hjj.LIZIZ();
            }
            return abstractC2370281Hjj.LJIILIIL;
        }
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIIJJI) {
            if (!abstractC2370281Hjj.LJIIL) {
                abstractC2370281Hjj.LIZIZ();
            }
            return abstractC2370281Hjj.LJIILLIIL;
        }
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIIJJI) {
            if (!abstractC2370281Hjj.LJIIL) {
                abstractC2370281Hjj.LIZIZ();
            }
            return abstractC2370281Hjj.LJIILL;
        }
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.mMutated && super.mutate() == this) {
            AbstractC2370281Hjj abstractC2370281HjjCloneConstantState = cloneConstantState();
            abstractC2370281HjjCloneConstantState.LJ();
            setConstantState(abstractC2370281HjjCloneConstantState);
            this.mMutated = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIJJLI) {
            if (!abstractC2370281Hjj.LJIL) {
                return null;
            }
        } else {
            abstractC2370281Hjj.LIZJ();
            abstractC2370281Hjj.LJIJJLI = true;
            int i = abstractC2370281Hjj.LJII;
            Drawable[] drawableArr = abstractC2370281Hjj.LJI;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    abstractC2370281Hjj.LJIL = false;
                    return null;
                }
            }
            abstractC2370281Hjj.LJIL = true;
        }
        this.mDrawableContainerState.LIZLLL = getChangingConfigurations();
        return this.mDrawableContainerState;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.mCurrDrawable;
        int iResolveOpacity = -2;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIIZILJ) {
            return abstractC2370281Hjj.LJIJ;
        }
        abstractC2370281Hjj.LIZJ();
        int i = abstractC2370281Hjj.LJII;
        Drawable[] drawableArr = abstractC2370281Hjj.LJI;
        if (i > 0) {
            iResolveOpacity = drawableArr[0].getOpacity();
        }
        for (int i2 = 1; i2 < i; i2++) {
            iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawableArr[i2].getOpacity());
        }
        abstractC2370281Hjj.LJIJ = iResolveOpacity;
        abstractC2370281Hjj.LJIIZILJ = true;
        return iResolveOpacity;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJIJI) {
            return abstractC2370281Hjj.LJIJJ;
        }
        abstractC2370281Hjj.LIZJ();
        int i = abstractC2370281Hjj.LJII;
        Drawable[] drawableArr = abstractC2370281Hjj.LJI;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            if (drawableArr[i2].isStateful()) {
                z = true;
                break;
            }
            i2++;
        }
        abstractC2370281Hjj.LJIJJ = z;
        abstractC2370281Hjj.LJIJI = true;
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.mLastDrawable;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.mLastDrawable = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.mCurrDrawable;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.mHasAlpha) {
                this.mCurrDrawable.setAlpha(this.mAlpha);
            }
        }
        if (this.mExitAnimationEnd != 0) {
            this.mExitAnimationEnd = 0L;
            z = true;
        }
        if (this.mEnterAnimationEnd != 0) {
            this.mEnterAnimationEnd = 0L;
        } else if (!z) {
            return;
        }
        invalidateSelf();
    }

    public void setCurrentIndex(int i) {
        selectDrawable(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    public void setEnterFadeDuration(int i) {
        this.mDrawableContainerState.LJJIFFI = i;
    }

    public void setExitFadeDuration(int i) {
        this.mDrawableContainerState.LJJII = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.mLastDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.mHotspotBounds;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.mLastDrawable;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.mCurrDrawable;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJJIII != z) {
            abstractC2370281Hjj.LJJIII = z;
            Drawable drawable = this.mCurrDrawable;
            if (drawable != null) {
                DrawableCompat.setAutoMirrored(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj.LJJ != z) {
            abstractC2370281Hjj.LJJ = z;
            Drawable drawable = this.mCurrDrawable;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (abstractC2370281Hjj != null) {
            abstractC2370281Hjj.LJIIZILJ = false;
            abstractC2370281Hjj.LJIJI = false;
        }
        if (drawable == this.mCurrDrawable && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        int currentIndex = getCurrentIndex();
        int i2 = abstractC2370281Hjj.LJII;
        Drawable[] drawableArr = abstractC2370281Hjj.LJI;
        boolean z = false;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                boolean layoutDirection = DrawableCompat.setLayoutDirection(drawable, i);
                if (i3 == currentIndex) {
                    z = layoutDirection;
                }
            }
        }
        abstractC2370281Hjj.LJJI = i;
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.mLastDrawable;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.mCurrDrawable;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.mLastDrawable;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.mCurrDrawable;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        abstractC2370281Hjj.LJJIIJZLJL = true;
        if (abstractC2370281Hjj.LJJIIJ != colorFilter) {
            abstractC2370281Hjj.LJJIIJ = colorFilter;
            Drawable drawable = this.mCurrDrawable;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public void setConstantState(AbstractC2370281Hjj abstractC2370281Hjj) {
        this.mDrawableContainerState = abstractC2370281Hjj;
        int i = this.mCurIndex;
        if (i >= 0) {
            Drawable drawableLIZLLL = abstractC2370281Hjj.LIZLLL(i);
            this.mCurrDrawable = drawableLIZLLL;
            if (drawableLIZLLL != null) {
                initializeDrawableForDisplay(drawableLIZLLL);
            }
        }
        this.mLastDrawable = null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        abstractC2370281Hjj.LJJIJ = true;
        if (abstractC2370281Hjj.LJJIIZ != colorStateList) {
            abstractC2370281Hjj.LJJIIZ = colorStateList;
            DrawableCompat.setTintList(this.mCurrDrawable, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        abstractC2370281Hjj.LJJIJIIJI = true;
        if (abstractC2370281Hjj.LJJIIZI != mode) {
            abstractC2370281Hjj.LJJIIZI = mode;
            DrawableCompat.setTintMode(this.mCurrDrawable, mode);
        }
    }

    public final void updateDensity(Resources resources) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (resources != null) {
            abstractC2370281Hjj.LIZIZ = resources;
            int iResolveDensity = resolveDensity(resources, abstractC2370281Hjj.LIZJ);
            int i = abstractC2370281Hjj.LIZJ;
            abstractC2370281Hjj.LIZJ = iResolveDensity;
            if (i != iResolveDensity) {
                abstractC2370281Hjj.LJIIL = false;
                abstractC2370281Hjj.LJIIIZ = false;
                return;
            }
            return;
        }
        abstractC2370281Hjj.getClass();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.mHasAlpha || this.mAlpha != i) {
            this.mHasAlpha = true;
            this.mAlpha = i;
            Drawable drawable = this.mCurrDrawable;
            if (drawable != null) {
                if (this.mEnterAnimationEnd == 0) {
                    drawable.setAlpha(i);
                } else {
                    animate(false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void animate(boolean r14) {
        /*
            r13 = this;
            r8 = 1
            r13.mHasAlpha = r8
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r9 = r13.mCurrDrawable
            r11 = 255(0xff, double:1.26E-321)
            r3 = 0
            r7 = 0
            if (r9 == 0) goto L6e
            long r5 = r13.mEnterAnimationEnd
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 == 0) goto L21
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L5a
            int r0 = r13.mAlpha
            r9.setAlpha(r0)
            r13.mEnterAnimationEnd = r3
        L21:
            r10 = 0
        L22:
            android.graphics.drawable.Drawable r9 = r13.mLastDrawable
            if (r9 == 0) goto L57
            long r5 = r13.mExitAnimationEnd
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 == 0) goto L38
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L46
            r9.setVisible(r7, r7)
            r0 = 0
            r13.mLastDrawable = r0
            r13.mExitAnimationEnd = r3
        L38:
            r8 = r10
        L39:
            if (r14 == 0) goto L45
            if (r8 == 0) goto L45
            java.lang.Runnable r0 = r13.mAnimationRunnable
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r0, r1)
        L45:
            return
        L46:
            long r5 = r5 - r1
            long r5 = r5 * r11
            int r3 = (int) r5
            X.1Hjj r0 = r13.mDrawableContainerState
            int r0 = r0.LJJII
            int r3 = r3 / r0
            int r0 = r13.mAlpha
            int r3 = r3 * r0
            int r0 = r3 / 255
            r9.setAlpha(r0)
            goto L39
        L57:
            r13.mExitAnimationEnd = r3
            goto L38
        L5a:
            long r5 = r5 - r1
            long r5 = r5 * r11
            int r10 = (int) r5
            X.1Hjj r0 = r13.mDrawableContainerState
            int r0 = r0.LJJIFFI
            int r10 = r10 / r0
            int r5 = 255 - r10
            int r0 = r13.mAlpha
            int r5 = r5 * r0
            int r0 = r5 / 255
            r9.setAlpha(r0)
            r10 = 1
            goto L22
        L6e:
            r13.mEnterAnimationEnd = r3
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2370261Hjh.animate(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
        if (theme != null) {
            abstractC2370281Hjj.LIZJ();
            int i = abstractC2370281Hjj.LJII;
            Drawable[] drawableArr = abstractC2370281Hjj.LJI;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null && DrawableCompat.canApplyTheme(drawable)) {
                    DrawableCompat.applyTheme(drawableArr[i2], theme);
                    abstractC2370281Hjj.LJ |= drawableArr[i2].getChangingConfigurations();
                }
            }
            Resources resources = theme.getResources();
            if (resources != null) {
                abstractC2370281Hjj.LIZIZ = resources;
                int iResolveDensity = resolveDensity(resources, abstractC2370281Hjj.LIZJ);
                int i3 = abstractC2370281Hjj.LIZJ;
                abstractC2370281Hjj.LIZJ = iResolveDensity;
                if (i3 != iResolveDensity) {
                    abstractC2370281Hjj.LJIIL = false;
                    abstractC2370281Hjj.LJIIIZ = false;
                    return;
                }
                return;
            }
            return;
        }
        abstractC2370281Hjj.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean selectDrawable(int r9) {
        /*
            r8 = this;
            int r0 = r8.mCurIndex
            r3 = 0
            if (r9 != r0) goto L6
            return r3
        L6:
            long r5 = android.os.SystemClock.uptimeMillis()
            X.1Hjj r0 = r8.mDrawableContainerState
            int r0 = r0.LJJII
            r7 = 0
            r1 = 0
            if (r0 <= 0) goto L75
            android.graphics.drawable.Drawable r0 = r8.mLastDrawable
            if (r0 == 0) goto L1a
            r0.setVisible(r3, r3)
        L1a:
            android.graphics.drawable.Drawable r0 = r8.mCurrDrawable
            if (r0 == 0) goto L70
            r8.mLastDrawable = r0
            X.1Hjj r0 = r8.mDrawableContainerState
            int r0 = r0.LJJII
            long r3 = (long) r0
            long r3 = r3 + r5
            r8.mExitAnimationEnd = r3
        L28:
            if (r9 < 0) goto L6a
            X.1Hjj r3 = r8.mDrawableContainerState
            int r0 = r3.LJII
            if (r9 >= r0) goto L6a
            android.graphics.drawable.Drawable r7 = r3.LIZLLL(r9)
            r8.mCurrDrawable = r7
            r8.mCurIndex = r9
            if (r7 == 0) goto L47
            X.1Hjj r0 = r8.mDrawableContainerState
            int r0 = r0.LJJIFFI
            if (r0 <= 0) goto L44
            long r3 = (long) r0
            long r5 = r5 + r3
            r8.mEnterAnimationEnd = r5
        L44:
            r8.initializeDrawableForDisplay(r7)
        L47:
            long r3 = r8.mEnterAnimationEnd
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 1
            if (r0 != 0) goto L54
            long r3 = r8.mExitAnimationEnd
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L62
        L54:
            java.lang.Runnable r0 = r8.mAnimationRunnable
            if (r0 != 0) goto L66
            X.1Hj8 r0 = new X.1Hj8
            r0.<init>()
            r8.mAnimationRunnable = r0
        L5f:
            r8.animate(r5)
        L62:
            r8.invalidateSelf()
            return r5
        L66:
            r8.unscheduleSelf(r0)
            goto L5f
        L6a:
            r8.mCurrDrawable = r7
            r0 = -1
            r8.mCurIndex = r0
            goto L47
        L70:
            r8.mLastDrawable = r7
            r8.mExitAnimationEnd = r1
            goto L28
        L75:
            android.graphics.drawable.Drawable r0 = r8.mCurrDrawable
            if (r0 == 0) goto L28
            r0.setVisible(r3, r3)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2370261Hjh.selectDrawable(int):boolean");
    }

    private void initializeDrawableForDisplay(Drawable drawable) {
        if (this.mBlockInvalidateCallback == null) {
            this.mBlockInvalidateCallback = new C2368661Hh7();
        }
        C2368661Hh7 c2368661Hh7 = this.mBlockInvalidateCallback;
        c2368661Hh7.a = drawable.getCallback();
        drawable.setCallback(c2368661Hh7);
        try {
            if (this.mDrawableContainerState.LJJIFFI <= 0 && this.mHasAlpha) {
                drawable.setAlpha(this.mAlpha);
            }
            AbstractC2370281Hjj abstractC2370281Hjj = this.mDrawableContainerState;
            if (abstractC2370281Hjj.LJJIIJZLJL) {
                drawable.setColorFilter(abstractC2370281Hjj.LJJIIJ);
            } else {
                if (abstractC2370281Hjj.LJJIJ) {
                    DrawableCompat.setTintList(drawable, abstractC2370281Hjj.LJJIIZ);
                }
                AbstractC2370281Hjj abstractC2370281Hjj2 = this.mDrawableContainerState;
                if (abstractC2370281Hjj2.LJJIJIIJI) {
                    DrawableCompat.setTintMode(drawable, abstractC2370281Hjj2.LJJIIZI);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.mDrawableContainerState.LJJ);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            DrawableCompat.setLayoutDirection(drawable, DrawableCompat.getLayoutDirection(this));
            DrawableCompat.setAutoMirrored(drawable, this.mDrawableContainerState.LJJIII);
            Rect rect = this.mHotspotBounds;
            if (rect != null) {
                DrawableCompat.setHotspotBounds(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            C2368661Hh7 c2368661Hh72 = this.mBlockInvalidateCallback;
            Drawable.Callback callback = c2368661Hh72.a;
            c2368661Hh72.a = null;
            drawable.setCallback(callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getPadding(android.graphics.Rect r11) {
        /*
            r10 = this;
            X.1Hjj r9 = r10.mDrawableContainerState
            boolean r0 = r9.LJIIIIZZ
            r5 = 0
            r8 = 1
            r6 = 0
            if (r0 != 0) goto L54
            android.graphics.Rect r0 = r9.LJIIJ
            if (r0 != 0) goto L52
            boolean r0 = r9.LJIIIZ
            if (r0 != 0) goto L54
            r9.LIZJ()
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            int r4 = r9.LJII
            android.graphics.drawable.Drawable[] r3 = r9.LJI
            r2 = 0
        L1e:
            if (r2 >= r4) goto L62
            r0 = r3[r2]
            boolean r0 = r0.getPadding(r7)
            if (r0 == 0) goto L4f
            if (r6 != 0) goto L2f
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r5, r5, r5, r5)
        L2f:
            int r1 = r7.left
            int r0 = r6.left
            if (r1 <= r0) goto L37
            r6.left = r1
        L37:
            int r1 = r7.top
            int r0 = r6.top
            if (r1 <= r0) goto L3f
            r6.top = r1
        L3f:
            int r1 = r7.right
            int r0 = r6.right
            if (r1 <= r0) goto L47
            r6.right = r1
        L47:
            int r1 = r7.bottom
            int r0 = r6.bottom
            if (r1 <= r0) goto L4f
            r6.bottom = r1
        L4f:
            int r2 = r2 + 1
            goto L1e
        L52:
            r6 = r0
            goto L66
        L54:
            android.graphics.drawable.Drawable r0 = r10.mCurrDrawable
            if (r0 == 0) goto L5d
            boolean r5 = r0.getPadding(r11)
            goto L79
        L5d:
            boolean r5 = super.getPadding(r11)
            goto L79
        L62:
            r9.LJIIIZ = r8
            r9.LJIIJ = r6
        L66:
            if (r6 == 0) goto L54
            r11.set(r6)
            int r1 = r6.left
            int r0 = r6.top
            r1 = r1 | r0
            int r0 = r6.bottom
            r1 = r1 | r0
            int r0 = r6.right
            r1 = r1 | r0
            if (r1 == 0) goto L79
            r5 = 1
        L79:
            boolean r0 = r10.needsMirroring()
            if (r0 == 0) goto L87
            int r1 = r11.left
            int r0 = r11.right
            r11.left = r0
            r11.right = r1
        L87:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2370261Hjh.getPadding(android.graphics.Rect):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            DrawableCompat.setHotspot(drawable, f, f2);
        }
    }

    public static int resolveDensity(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return BalanceExecutionNormalLow.ID;
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.mLastDrawable;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.mCurrDrawable;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.mCurrDrawable && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable == this.mCurrDrawable && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.mHotspotBounds;
        if (rect == null) {
            this.mHotspotBounds = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.mCurrDrawable;
        if (drawable != null) {
            DrawableCompat.setHotspotBounds(drawable, i, i2, i3, i4);
        }
    }
}
