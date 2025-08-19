package Y;

import X.C726000STb;
import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class AUListenerS18S0500000_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS18S0500000_17 aUListenerS18S0500000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MultiTrackLayout multiTrackLayout = (MultiTrackLayout) aUListenerS18S0500000_17.l0;
        List<ItemTrackLayout> list = multiTrackLayout.a;
        int[] iArr = (int[]) aUListenerS18S0500000_17.l1;
        Ref.IntRef intRef = (Ref.IntRef) aUListenerS18S0500000_17.l2;
        int[] iArr2 = (int[]) aUListenerS18S0500000_17.l3;
        int[] iArr3 = (int[]) aUListenerS18S0500000_17.l4;
        int i = 0;
        for (ItemTrackLayout itemTrackLayout : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemTrackLayout itemTrackLayout2 = itemTrackLayout;
            int i3 = C726000STb.LIZ;
            float f = C726000STb.LIZIZ + (multiTrackLayout.w * 2);
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemTrackLayout2, new RelativeLayout.LayoutParams((int) (f + ((1.0f - ((Float) animatedValue).floatValue()) * iArr[i])), intRef.element));
            float f2 = iArr2[i];
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            itemTrackLayout2.setTranslationX(f2 + (((Float) animatedValue2).floatValue() * iArr3[i]));
            i = i2;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS18S0500000_17 aUListenerS18S0500000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MultiCustomTrackLayout multiCustomTrackLayout = (MultiCustomTrackLayout) aUListenerS18S0500000_17.l0;
        List<ItemTrackLayout> list = multiCustomTrackLayout.a;
        int[] iArr = (int[]) aUListenerS18S0500000_17.l1;
        Ref.IntRef intRef = (Ref.IntRef) aUListenerS18S0500000_17.l2;
        int[] iArr2 = (int[]) aUListenerS18S0500000_17.l3;
        int[] iArr3 = (int[]) aUListenerS18S0500000_17.l4;
        int i = 0;
        for (ItemTrackLayout itemTrackLayout : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemTrackLayout itemTrackLayout2 = itemTrackLayout;
            int i3 = C726000STb.LIZ;
            float f = C726000STb.LIZIZ + (multiCustomTrackLayout.v * 2);
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemTrackLayout2, new RelativeLayout.LayoutParams((int) (f + ((1.0f - ((Float) animatedValue).floatValue()) * iArr[i])), intRef.element));
            float f2 = iArr2[i];
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            itemTrackLayout2.setTranslationX(f2 + (((Float) animatedValue2).floatValue() * iArr3[i]));
            if (Intrinsics.areEqual(it.getAnimatedValue(), Float.valueOf(1.0f))) {
                itemTrackLayout2.LIZIZ();
            }
            i = i2;
        }
    }

    public AUListenerS18S0500000_17(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
