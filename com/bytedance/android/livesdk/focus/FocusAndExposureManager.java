package com.bytedance.android.livesdk.focus;

import X.C04C2;
import X.C2359291HGy;
import X.C289870BHq;
import X.C637690Ot2;
import X.InterfaceC639470Ovu;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class FocusAndExposureManager {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final ViewGroup LIZ;
    public final ImageView LIZIZ;
    public final C04C2 LIZJ;
    public final InterfaceC639470Ovu LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    public static void LIZJ(boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "preview";
        } else {
            str = "living";
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, str);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        if (num != null && num.intValue() == 1) {
            str2 = "front";
        } else {
            str2 = "back";
        }
        linkedHashMap.put("camera_type", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_manual_adjust_camera_exposure", linkedHashMap, new Object[0]);
    }

    public final boolean LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getX() >= this.LIZ.getX() + this.LJI && event.getX() <= (this.LIZ.getWidth() + this.LIZ.getX()) - this.LJII && event.getY() >= this.LIZ.getY() + this.LJ && event.getY() <= (this.LIZ.getHeight() + this.LIZ.getY()) - this.LJFF) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(float f) {
        if (this.LJIIJ) {
            ((AnimatorSet) this.LJIIJJI.getValue()).end();
        } else {
            ((AnimatorSet) this.LJIIL.getValue()).end();
            ((AnimatorSet) this.LJIILIIL.getValue()).end();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZJ);
        this.LIZ.addView(this.LIZJ);
        this.LIZ.addView(this.LIZIZ);
        this.LJIIIZ = true;
        this.LJIIIIZZ = true;
        this.LIZJ.setProgress(f);
        float progress = this.LIZJ.getProgress();
        C637690Ot2 cameraECInfo = this.LIZLLL.getCameraECInfo();
        if (cameraECInfo != null) {
            int i = cameraECInfo.LIZJ;
            int i2 = cameraECInfo.LIZ;
            if (Math.abs(i) < Math.abs(i2)) {
                i2 = -i;
            } else if (Math.abs(i2) < Math.abs(i)) {
                i = -i2;
            }
            this.LIZLLL.x2((int) ((progress * (i2 - i)) + i));
        }
        ((AnimatorSet) this.LJIILIIL.getValue()).start();
        ((AnimatorSet) this.LJIIL.getValue()).start();
    }

    public final AnimatorSet LIZ(final View view, final Function0<Unit> function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.5f);
        objectAnimatorOfFloat2.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.5f, 0.5f);
        objectAnimatorOfFloat3.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.5f, 0.0f);
        objectAnimatorOfFloat4.setDuration(500L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.focus.FocusAndExposureManager$getAlphaDisappearAnimation$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS289S0300000_15(this.a, (FocusAndExposureManager) view, (View) function0, (Function0<Unit>) 11));
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        return animatorSet;
    }

    public final void LJFF(float f, float f2) {
        if (this.LJIIIIZZ) {
            if (this.LJIIJ) {
                ((AnimatorSet) this.LJIIJJI.getValue()).end();
            } else {
                ((AnimatorSet) this.LJIIL.getValue()).end();
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZIZ);
        ImageView imageView = this.LIZIZ;
        imageView.setImageResource(R.drawable.__res_0x7f086c72);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(62), UtilityKotlinExtentionsKt.LJIIJ(62));
        layoutParams.leftMargin = ((int) f) - (UtilityKotlinExtentionsKt.LJIIJ(62) / 2);
        layoutParams.topMargin = ((int) f2) - (UtilityKotlinExtentionsKt.LJIIJ(62) / 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setAlpha(1.0f);
        this.LIZ.addView(this.LIZIZ);
        ((AnimatorSet) this.LJIIJJI.getValue()).start();
        this.LJIIIIZZ = true;
    }

    public final void LJ(float f, float f2) {
        float fLJIIIZ;
        if (this.LJIIIZ) {
            ((AnimatorSet) this.LJIILIIL.getValue()).end();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZJ);
        if (f > this.LIZ.getWidth() - ((int) UtilityKotlinExtentionsKt.LJIIIZ(64.0f))) {
            fLJIIIZ = f - UtilityKotlinExtentionsKt.LJIIIZ(51.5f);
        } else {
            fLJIIIZ = f + UtilityKotlinExtentionsKt.LJIIIZ(51.5f);
        }
        double height = this.LIZ.getHeight() - (this.LIZJ.getSeekBarTotalLength() * 0.5d);
        double d = f2;
        if (this.LIZJ.getSeekBarTotalLength() * 0.5d <= d && d <= height) {
            float[] fArr = {fLJIIIZ, f2};
            C04C2 c04c2 = this.LIZJ;
            float f3 = fArr[0];
            float f4 = fArr[1];
            c04c2.f = f3;
            c04c2.g = f4;
            c04c2.k = false;
            c04c2.h = 0.5f;
            c04c2.invalidate();
            c04c2.setAlpha(1.0f);
            this.LIZLLL.x2(0);
            this.LIZ.addView(this.LIZJ);
            this.LJIIIZ = true;
        }
    }

    public FocusAndExposureManager(ViewGroup containerView, ImageView focusIcon, C04C2 exposureSeekBar, InterfaceC639470Ovu cameraListener) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(focusIcon, "focusIcon");
        Intrinsics.checkNotNullParameter(exposureSeekBar, "exposureSeekBar");
        Intrinsics.checkNotNullParameter(cameraListener, "cameraListener");
        this.LIZ = containerView;
        this.LIZIZ = focusIcon;
        this.LIZJ = exposureSeekBar;
        this.LIZLLL = cameraListener;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 256));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 260));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 258));
    }
}
