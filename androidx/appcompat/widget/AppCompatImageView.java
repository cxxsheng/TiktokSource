package androidx.appcompat.widget;

import X.C0XNL;
import X.C14RO;
import X.C1CIK;
import X.C1CIO;
import X.C2232421CIz;
import X.C2233051CLk;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableImageSourceView;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes43.dex */
public class AppCompatImageView extends ImageView implements TintableBackgroundView, TintableImageSourceView {
    public final C2233051CLk mBackgroundTintHelper;
    public final C2232421CIz mImageHelper;

    public boolean androidx_appcompat_widget_AppCompatImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_appcompat_widget_AppCompatImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZIZ();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZJ();
        }
        return null;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public ColorStateList getSupportImageTintList() {
        C1CIO c1cio;
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz == null || (c1cio = c2232421CIz.LIZIZ) == null) {
            return null;
        }
        return c1cio.LIZ;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public PorterDuff.Mode getSupportImageTintMode() {
        C1CIO c1cio;
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz == null || (c1cio = c2232421CIz.LIZIZ) == null) {
            return null;
        }
        return c1cio.LIZIZ;
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LIZ();
        }
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            c2232421CIz.LIZ();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        if ((!(this.mImageHelper.LIZ.getBackground() instanceof RippleDrawable)) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            c2232421CIz.LIZJ(i);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJII(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJIIIIZZ(mode);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJFF(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            c2232421CIz.LIZ();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            c2232421CIz.LIZ();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            c2232421CIz.LIZ();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintList(ColorStateList colorStateList) {
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            if (c2232421CIz.LIZIZ == null) {
                c2232421CIz.LIZIZ = new C1CIO();
            }
            C1CIO c1cio = c2232421CIz.LIZIZ;
            c1cio.LIZ = colorStateList;
            c1cio.LIZLLL = true;
            c2232421CIz.LIZ();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C2232421CIz c2232421CIz = this.mImageHelper;
        if (c2232421CIz != null) {
            if (c2232421CIz.LIZIZ == null) {
                c2232421CIz.LIZIZ = new C1CIO();
            }
            C1CIO c1cio = c2232421CIz.LIZIZ;
            c1cio.LIZIZ = mode;
            c1cio.LIZJ = true;
            c2232421CIz.LIZ();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean androidx_appcompat_widget_AppCompatImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppCompatImageView appCompatImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appCompatImageView.androidx_appcompat_widget_AppCompatImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appCompatImageView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C14RO.LIZ(context);
        C1CIK.LIZ(getContext());
        C2233051CLk c2233051CLk = new C2233051CLk(this);
        this.mBackgroundTintHelper = c2233051CLk;
        c2233051CLk.LIZLLL(attributeSet, i);
        C2232421CIz c2232421CIz = new C2232421CIz(this);
        this.mImageHelper = c2232421CIz;
        c2232421CIz.LIZIZ(attributeSet, i);
    }
}
