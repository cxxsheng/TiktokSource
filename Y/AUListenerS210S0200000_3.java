package Y;

import X.C07HR;
import X.C07JR;
import X.C1725806ib;
import X.C1958807f5;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.admin.prompt.PromptDisplayWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class AUListenerS210S0200000_3 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        if (!((PromptDisplayWidget) aUListenerS210S0200000_3.l0).isViewValid) {
            anim.cancel();
            return;
        }
        View view = (View) aUListenerS210S0200000_3.l1;
        Intrinsics.checkNotNull(view);
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.LJIIJ(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS210S0200000_3.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((LiveProfileManageViewPager) aUListenerS210S0200000_3.l1, (ViewGroup.LayoutParams) aUListenerS210S0200000_3.l0);
    }

    public static final void onAnimationUpdate$4(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual((Bitmap) aUListenerS210S0200000_3.l0, ((C1958807f5) aUListenerS210S0200000_3.l1).e)) {
            return;
        }
        View view = ((C1958807f5) aUListenerS210S0200000_3.l1).contentView;
        if (view != null) {
            view.setAlpha(1 - it.getAnimatedFraction());
        }
        if (it.getAnimatedFraction() == 1.0f) {
            ((C1958807f5) aUListenerS210S0200000_3.l1).Jg();
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual((Bitmap) aUListenerS210S0200000_3.l0, ((LandscapeQuickShotLayerWidget) aUListenerS210S0200000_3.l1).e)) {
            return;
        }
        View view = ((LandscapeQuickShotLayerWidget) aUListenerS210S0200000_3.l1).contentView;
        if (view != null) {
            view.setAlpha(1 - it.getAnimatedFraction());
        }
        if (it.getAnimatedFraction() == 1.0f) {
            ((LandscapeQuickShotLayerWidget) aUListenerS210S0200000_3.l1).Jg();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator anim) {
        Drawable background;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (((C1725806ib) ReplayRoomFragmentScopeUtil.LIZ(C1725806ib.class)).LJIILLIIL()) {
            View view = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l0).a;
            if (view != null && (background = view.getBackground()) != null) {
                background.setAlpha((int) ((iIntValue / 255) * ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l0).g));
            }
            View view2 = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l0).c;
            if (view2 != null) {
                view2.setAlpha(iIntValue / 255);
            }
        } else {
            C07HR c07hr = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l0).l;
            if (c07hr != null) {
                c07hr.setAlpha((int) (iIntValue * 0.3f));
            }
        }
        float f = iIntValue / 255;
        ((TextView) aUListenerS210S0200000_3.l1).setAlpha(f);
        ImageView imageView = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l0).e;
        if (imageView != null) {
            imageView.setAlpha(f);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator anim) {
        Drawable background;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float fIntValue = ((Integer) animatedValue).intValue();
        float f = fIntValue / 255;
        ((TextView) aUListenerS210S0200000_3.l0).setAlpha(f);
        ImageView imageView = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l1).e;
        if (imageView != null) {
            imageView.setAlpha(f);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (((C1725806ib) ReplayRoomFragmentScopeUtil.LIZ(C1725806ib.class)).LJIILLIIL()) {
            View view = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l1).a;
            if (view != null && (background = view.getBackground()) != null) {
                background.setAlpha((int) (((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l1).g * f));
            }
            View view2 = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l1).c;
            if (view2 != null) {
                view2.setAlpha(f);
                return;
            }
            return;
        }
        C07HR c07hr = ((ReplayDanmakuInputWidget) aUListenerS210S0200000_3.l1).l;
        if (c07hr == null) {
            return;
        }
        c07hr.setAlpha((int) (fIntValue * 0.3f));
    }

    public static final void onAnimationUpdate$6(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator it) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07JR.LIZ;
        if (C07JR.LIZ((Window) aUListenerS210S0200000_3.l0)) {
            Window window = (Window) aUListenerS210S0200000_3.l0;
            if (window != null && (attributes2 = window.getAttributes()) != null) {
                attributes2.x = C07JR.LIZJ + ((int) (((Ref.IntRef) aUListenerS210S0200000_3.l1).element * it.getAnimatedFraction()));
            }
            if (it.getAnimatedFraction() == 1.0f) {
                C07JR.LIZJ = C07JR.LIZIZ;
                Window window2 = (Window) aUListenerS210S0200000_3.l0;
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.x = C07JR.LIZJ;
                }
                Window window3 = (Window) aUListenerS210S0200000_3.l0;
                if (window3 != null) {
                    window3.setAttributes(window3.getAttributes());
                }
                C07JR.LJ.cancel();
            }
            Window window4 = (Window) aUListenerS210S0200000_3.l0;
            if (window4 != null) {
                window4.setAttributes(window4.getAttributes());
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator it) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07JR.LIZ;
        if (C07JR.LIZ((Window) aUListenerS210S0200000_3.l0)) {
            Window window = (Window) aUListenerS210S0200000_3.l0;
            if (window != null && (attributes2 = window.getAttributes()) != null) {
                attributes2.x = C07JR.LIZJ - ((int) (((Ref.IntRef) aUListenerS210S0200000_3.l1).element * it.getAnimatedFraction()));
            }
            if (it.getAnimatedFraction() == 1.0f) {
                C07JR.LIZJ = C07JR.LIZ;
                Window window2 = (Window) aUListenerS210S0200000_3.l0;
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.x = C07JR.LIZJ;
                }
                Window window3 = (Window) aUListenerS210S0200000_3.l0;
                if (window3 != null) {
                    window3.setAttributes(window3.getAttributes());
                }
                C07JR.LJ.cancel();
            }
            Window window4 = (Window) aUListenerS210S0200000_3.l0;
            if (window4 != null) {
                window4.setAttributes(window4.getAttributes());
            }
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator it) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07JR.LIZ;
        if (C07JR.LIZ((Window) aUListenerS210S0200000_3.l0)) {
            Window window = (Window) aUListenerS210S0200000_3.l0;
            if (window != null && (attributes2 = window.getAttributes()) != null) {
                attributes2.y = C07JR.LJII + ((int) (((Ref.IntRef) aUListenerS210S0200000_3.l1).element * it.getAnimatedFraction()));
            }
            if (it.getAnimatedFraction() == 1.0f) {
                C07JR.LJII = C07JR.LJI;
                Window window2 = (Window) aUListenerS210S0200000_3.l0;
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.y = C07JR.LJII;
                }
                Window window3 = (Window) aUListenerS210S0200000_3.l0;
                if (window3 != null) {
                    window3.setAttributes(window3.getAttributes());
                }
                C07JR.LJ.cancel();
            }
            Window window4 = (Window) aUListenerS210S0200000_3.l0;
            if (window4 != null) {
                window4.setAttributes(window4.getAttributes());
            }
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS210S0200000_3 aUListenerS210S0200000_3, ValueAnimator it) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07JR.LIZ;
        if (C07JR.LIZ((Window) aUListenerS210S0200000_3.l0)) {
            Window window = (Window) aUListenerS210S0200000_3.l0;
            if (window != null && (attributes2 = window.getAttributes()) != null) {
                attributes2.y = C07JR.LJII - ((int) (((Ref.IntRef) aUListenerS210S0200000_3.l1).element * it.getAnimatedFraction()));
            }
            if (it.getAnimatedFraction() == 1.0f) {
                C07JR.LJII = C07JR.LJFF;
                Window window2 = (Window) aUListenerS210S0200000_3.l0;
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.y = C07JR.LJII;
                }
                Window window3 = (Window) aUListenerS210S0200000_3.l0;
                if (window3 != null) {
                    window3.setAttributes(window3.getAttributes());
                }
                C07JR.LJ.cancel();
            }
            Window window4 = (Window) aUListenerS210S0200000_3.l0;
            if (window4 != null) {
                window4.setAttributes(window4.getAttributes());
            }
        }
    }

    public AUListenerS210S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS210S0200000_3(android.widget.TextView r2, com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 1 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS210S0200000_3.<init>(android.widget.TextView, com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget, int):void");
    }
}
