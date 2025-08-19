package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XVK, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XVK extends ConstraintLayout implements View.OnTouchListener {
    public LinearLayout a;
    public ImageView b;
    public AnimationImageView c;
    public TextView d;
    public DuxBadgeView e;
    public ImageView f;
    public String g;
    public String h;
    public boolean i;
    public Drawable j;
    public String k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2441m;
    public boolean n;
    public boolean o;
    public final float p;
    public final float q;

    public final void setCustomView(View view) {
    }

    public final AnimationImageView getAnimationImageView() {
        return this.c;
    }

    private final ImageView getIconViewInNormal() {
        if (Intrinsics.areEqual(this.g, "animation_icon_text")) {
            return this.c;
        }
        return this.b;
    }

    public final int getDotMode() {
        DuxBadgeView duxBadgeView = this.e;
        if (duxBadgeView != null) {
            return duxBadgeView.getMode();
        }
        return 0;
    }

    public final int getDotVisibility() {
        DuxBadgeView duxBadgeView = this.e;
        if (duxBadgeView != null) {
            return duxBadgeView.getVisibility();
        }
        return 8;
    }

    private final ImageView getIconView() {
        if (Intrinsics.areEqual(this.g, "full_icon")) {
            return this.f;
        }
        return getIconViewInNormal();
    }

    public final String getDotContent() {
        CharSequence text;
        DuxBadgeView duxBadgeView = this.e;
        if (duxBadgeView != null && (text = duxBadgeView.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    public final void setIconVisibility(boolean z) {
        D1(this, z, false, 2);
    }

    public final void setDotVisibility(boolean z) {
        if (z) {
            DuxBadgeView duxBadgeView = this.e;
            if (duxBadgeView != null) {
                duxBadgeView.setVisibility(0);
                return;
            }
            return;
        }
        DuxBadgeView duxBadgeView2 = this.e;
        if (duxBadgeView2 == null) {
            return;
        }
        duxBadgeView2.hide();
    }

    public final void setText(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(str);
            }
            z = true;
        } else {
            z = false;
        }
        D1(this, false, z, 1);
    }

    public final void setTextColor(Integer num) {
        if (num != null) {
            num.intValue();
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(num.intValue());
            }
        }
    }

    public final void E1(boolean z) {
        DuxBadgeView duxBadgeView;
        if (z) {
            DuxBadgeView duxBadgeView2 = this.e;
            if (duxBadgeView2 != null) {
                duxBadgeView2.setMode(1);
            }
            DuxBadgeView duxBadgeView3 = this.e;
            if (duxBadgeView3 != null) {
                duxBadgeView3.setVisibility(0);
                return;
            }
            return;
        }
        DuxBadgeView duxBadgeView4 = this.e;
        if (duxBadgeView4 == null || duxBadgeView4.getMode() != 1 || (duxBadgeView = this.e) == null) {
            return;
        }
        duxBadgeView.hide();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.MoleCommonView", "com_ss_android_ugc_aweme_profile_panda_titlebar_MoleCommonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIconAnimationAndStart(String animAssetName) {
        Intrinsics.checkNotNullParameter(animAssetName, "animAssetName");
        ImageView imageView = this.b;
        if (imageView != null) {
            ViewExtensionsKt.makeGone(imageView);
        }
        AnimationImageView animationImageView = this.c;
        if (animationImageView != null) {
            ViewExtensionsKt.LJIIIIZZ(animationImageView);
        }
        AnimationImageView animationImageView2 = this.c;
        if (animationImageView2 != null) {
            animationImageView2.setAnimation(animAssetName);
        }
        AnimationImageView animationImageView3 = this.c;
        if (animationImageView3 != null) {
            animationImageView3.loop(true);
        }
        AnimationImageView animationImageView4 = this.c;
        if (animationImageView4 != null) {
            animationImageView4.playAnimation();
        }
    }

    public final void setIconByAnimatedDrawable(C1CI9 c1ci9) {
        boolean z;
        Drawable drawable;
        if (c1ci9 != null) {
            ImageView iconView = getIconView();
            if (iconView != null) {
                drawable = iconView.getDrawable();
            } else {
                drawable = null;
            }
            if (!Intrinsics.areEqual(drawable, c1ci9)) {
                if (drawable instanceof C1CI9) {
                    C1CI9 c1ci92 = (C1CI9) drawable;
                    if (c1ci92.isRunning()) {
                        c1ci92.stop();
                    }
                }
                ImageView iconView2 = getIconView();
                if (iconView2 != null) {
                    iconView2.setImageDrawable(c1ci9);
                }
                c1ci9.start();
            }
            z = true;
        } else {
            z = false;
        }
        D1(this, z, false, 2);
    }

    public final void setIconDrawable(Drawable drawable) {
        boolean z;
        Drawable drawable2;
        ImageView iconView;
        if (drawable != null) {
            ImageView iconView2 = getIconView();
            if (iconView2 != null) {
                drawable2 = iconView2.getDrawable();
            } else {
                drawable2 = null;
            }
            if (!Intrinsics.areEqual(drawable2, drawable) && (iconView = getIconView()) != null) {
                iconView.setImageDrawable(drawable);
            }
            z = true;
        } else {
            z = false;
        }
        D1(this, z, false, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XVK(FragmentActivity context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = "";
        this.h = "";
        this.p = 0.5f;
        this.q = 1.0f;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        Float fValueOf;
        ImageView imageView;
        LinearLayout linearLayout;
        Float fValueOf2 = null;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                LinearLayout linearLayout2 = this.a;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(this.p);
                }
                ImageView imageView2 = this.f;
                if (imageView2 != null) {
                    imageView2.setAlpha(this.p);
                    return false;
                }
                return false;
            }
            if (numValueOf.intValue() != 3 && numValueOf.intValue() != 1) {
                return false;
            }
            LinearLayout linearLayout3 = this.a;
            if (linearLayout3 != null) {
                fValueOf = Float.valueOf(linearLayout3.getAlpha());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, this.p) && (linearLayout = this.a) != null) {
                linearLayout.setAlpha(this.q);
            }
            ImageView imageView3 = this.f;
            if (imageView3 != null) {
                fValueOf2 = Float.valueOf(imageView3.getAlpha());
            }
            if (!Intrinsics.areEqual(fValueOf2, this.p) || (imageView = this.f) == null) {
                return false;
            }
            imageView.setAlpha(this.q);
            return false;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void D1(X.C0XVK r10, boolean r11, boolean r12, int r13) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XVK.D1(X.0XVK, boolean, boolean, int):void");
    }
}
