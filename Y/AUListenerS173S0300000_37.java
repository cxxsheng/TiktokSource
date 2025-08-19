package Y;

import X.InterfaceC1902450zUu;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboHeatHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboView;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.view.carouseview.CarouselView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AUListenerS173S0300000_37 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS173S0300000_37 aUListenerS173S0300000_37, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            CarouselView carouselView = (CarouselView) aUListenerS173S0300000_37.l0;
            InterfaceC1902450zUu interfaceC1902450zUu = (InterfaceC1902450zUu) aUListenerS173S0300000_37.l1;
            InterfaceC1902450zUu interfaceC1902450zUu2 = (InterfaceC1902450zUu) aUListenerS173S0300000_37.l2;
            float fFloatValue = f.floatValue();
            if (carouselView.h % 2 == 0) {
                carouselView.LIZJ(interfaceC1902450zUu.getView(), interfaceC1902450zUu2.getView(), fFloatValue);
            } else {
                carouselView.LIZJ(interfaceC1902450zUu2.getView(), interfaceC1902450zUu.getView(), fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS173S0300000_37 aUListenerS173S0300000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.FloatRef floatRef = (Ref.FloatRef) aUListenerS173S0300000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        floatRef.element = ((Float) animatedValue).floatValue();
        if (((GiftRareShopComboHeatHelper) aUListenerS173S0300000_37.l1).LIZ > 4000) {
            float duration = ((ValueAnimator) aUListenerS173S0300000_37.l2).getDuration() * ((Ref.FloatRef) aUListenerS173S0300000_37.l0).element;
            GiftRareShopComboHeatHelper giftRareShopComboHeatHelper = (GiftRareShopComboHeatHelper) aUListenerS173S0300000_37.l1;
            if (duration >= giftRareShopComboHeatHelper.LIZ - 4000 && Intrinsics.areEqual(giftRareShopComboHeatHelper.LJ.getValue(), Boolean.FALSE)) {
                ((GiftRareShopComboHeatHelper) aUListenerS173S0300000_37.l1).LJ.setValue(Boolean.TRUE);
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS173S0300000_37 aUListenerS173S0300000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftRareShopComboView giftRareShopComboView = (GiftRareShopComboView) aUListenerS173S0300000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftRareShopComboView.G = ((Float) animatedValue).floatValue();
        Drawable drawable = (Drawable) aUListenerS173S0300000_37.l1;
        if (drawable != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            drawable.setAlpha((int) (((Float) animatedValue2).floatValue() * 255));
        }
        Drawable[] drawableArr = {(Drawable) aUListenerS173S0300000_37.l2, (Drawable) aUListenerS173S0300000_37.l1};
        View view = ((GiftRareShopComboView) aUListenerS173S0300000_37.l0).a;
        if (view != null) {
            view.setBackground(new LayerDrawable(drawableArr));
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS173S0300000_37 aUListenerS173S0300000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftComboView giftComboView = (GiftComboView) aUListenerS173S0300000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftComboView.y = ((Float) animatedValue).floatValue();
        Drawable drawable = (Drawable) aUListenerS173S0300000_37.l1;
        if (drawable != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            drawable.setAlpha((int) (((Float) animatedValue2).floatValue() * 255));
        }
        Drawable[] drawableArr = {(Drawable) aUListenerS173S0300000_37.l2, (Drawable) aUListenerS173S0300000_37.l1};
        View view = ((GiftComboView) aUListenerS173S0300000_37.l0).b;
        if (view != null) {
            view.setBackground(new LayerDrawable(drawableArr));
        }
    }

    public AUListenerS173S0300000_37(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
