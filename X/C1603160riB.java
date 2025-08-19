package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.common.RevBitmapTranslateUtils;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0riB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603160riB {
    public final GiftIconMaskView LIZ;
    public final View LIZIZ;
    public AnimatorSet LIZJ;
    public AnimatorSet LIZLLL;

    public final void LIZIZ() {
        AnimatorSet animatorSet = this.LIZJ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LIZJ;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        this.LIZ.LIZJ();
        AnimatorSet animatorSet3 = this.LIZLLL;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.LIZLLL;
        if (animatorSet4 != null) {
            animatorSet4.removeAllListeners();
        }
    }

    public final void LIZ(Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        float fDip2Px = UIUtils.dip2Px(this.LIZ.getContext(), 52.0f);
        Bitmap bitmapLIZ = RevBitmapTranslateUtils.LIZ(bitmap);
        int i = (int) fDip2Px;
        if (bitmapLIZ != null) {
            try {
                int width = bitmapLIZ.getWidth();
                int height = bitmapLIZ.getHeight();
                float f = i;
                Matrix matrix = new Matrix();
                matrix.postScale(f / width, f / height);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZ, 0, 0, width, height, matrix, true);
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.h.gif28", "gnebit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            }
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        this.LIZ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
    }

    public final void LIZJ(final Function0<Unit> function0) {
        if (this.LIZJ == null) {
            this.LIZJ = new AnimatorSet();
        }
        AnimatorSet animatorSet = this.LIZJ;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "scaleX", 1.0f, 1.12f);
            animatorSet.play(objectAnimatorOfFloat).with(ObjectAnimator.ofFloat(this.LIZ, "scaleY", 1.0f, 1.12f));
            animatorSet.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0ri8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ.setVisibility(0);
                    this.a.LIZIZ.setVisibility(4);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final C1603160riB c1603160riB = this.a;
                    c1603160riB.LIZ.setRepeatCount(1);
                    c1603160riB.LIZ.setShaderMode(1);
                    c1603160riB.LIZ.LIZIZ();
                    c1603160riB.LIZ.setOnShaderAinmatorListener(new InterfaceC1603110ri6() { // from class: X.0riA
                        @Override // X.InterfaceC1603110ri6
                        public final void onAnimationStart(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                        }

                        @Override // X.InterfaceC1603110ri6
                        public final void onAnimationEnd(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                            final C1603160riB c1603160riB2 = c1603160riB;
                            if (c1603160riB2.LIZLLL == null) {
                                c1603160riB2.LIZLLL = new AnimatorSet();
                            }
                            AnimatorSet animatorSet2 = c1603160riB2.LIZLLL;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                animatorSet2.removeAllListeners();
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1603160riB2.LIZ, "scaleX", 1.12f, 1.0f);
                                animatorSet2.play(objectAnimatorOfFloat2).with(ObjectAnimator.ofFloat(c1603160riB2.LIZ, "scaleY", 1.12f, 1.0f));
                                animatorSet2.setDuration(200L);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0ri9
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation3) {
                                        Intrinsics.checkNotNullParameter(animation3, "animation");
                                        c1603160riB2.LIZ.setVisibility(8);
                                        c1603160riB2.LIZIZ.setVisibility(0);
                                    }
                                });
                                animatorSet2.start();
                            }
                        }
                    });
                }
            });
            animatorSet.start();
        }
    }

    public C1603160riB(GiftIconMaskView giftIconMaskView, HSImageView giftImageIcon) {
        Intrinsics.checkNotNullParameter(giftIconMaskView, "giftIconMaskView");
        Intrinsics.checkNotNullParameter(giftImageIcon, "giftImageIcon");
        this.LIZ = giftIconMaskView;
        this.LIZIZ = giftImageIcon;
    }
}
