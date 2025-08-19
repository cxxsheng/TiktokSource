package Y;

import X.C02WG;
import X.C02WI;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AUListenerS0S0303002_34 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f6;
    public float f7;
    public int i3;
    public int i4;
    public int i5;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0303002_34 aUListenerS0S0303002_34, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f2 = aUListenerS0S0303002_34.f6 + (aUListenerS0S0303002_34.f7 * fFloatValue);
        FrameLayout frameLayout = ((ChatStickTopBarUI) aUListenerS0S0303002_34.l0).framelayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        C02WG c02wg = new C02WG(frameLayout);
        int i = aUListenerS0S0303002_34.i5;
        ChatStickTopBarUI chatStickTopBarUI = (ChatStickTopBarUI) aUListenerS0S0303002_34.l0;
        PriorityChatStickTopBarModel priorityChatStickTopBarModel = (PriorityChatStickTopBarModel) aUListenerS0S0303002_34.l1;
        int[] iArr = (int[]) aUListenerS0S0303002_34.l2;
        Iterator<View> it2 = c02wg.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            View next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = next;
            if (i2 != i) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
                ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) view;
                PriorityChatStickTopBarModel floatBarModule = chatStickTopBarItemView.getFloatBarModule();
                Intrinsics.checkNotNull(priorityChatStickTopBarModel);
                Intrinsics.checkNotNull(floatBarModule);
                float secondItemMarginOffset = chatStickTopBarUI.getSecondItemMarginOffset(priorityChatStickTopBarModel, floatBarModule) + ((iArr[i2] - r2) * fFloatValue);
                int itemHeight = chatStickTopBarUI.getItemHeight(floatBarModule);
                int fullShadowHeightForBottomItem = chatStickTopBarUI.getFullShadowHeightForBottomItem(floatBarModule);
                int i4 = (int) secondItemMarginOffset;
                Integer numValueOf = Integer.valueOf((int) f2);
                if (i2 != 0) {
                    fullShadowHeightForBottomItem = (int) (itemHeight + ((1 - fFloatValue) * (fullShadowHeightForBottomItem - itemHeight)));
                }
                chatStickTopBarUI.changeItemLp(view, i4, numValueOf, Integer.valueOf(fullShadowHeightForBottomItem));
                if (i2 != 0) {
                    f = 0.0f;
                } else {
                    f = chatStickTopBarUI.SECOND_ITEM_ALPHA;
                }
                chatStickTopBarItemView.setAlpha(f + ((1 - f) * fFloatValue));
            }
            i2 = i3;
        }
        ((ChatStickTopBarUI) aUListenerS0S0303002_34.l0).changeContainerLp((int) (aUListenerS0S0303002_34.i3 + (aUListenerS0S0303002_34.i4 * fFloatValue)));
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0303002_34 aUListenerS0S0303002_34, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f2 = aUListenerS0S0303002_34.f6 + (aUListenerS0S0303002_34.f7 * fFloatValue);
        FrameLayout frameLayout = ((ChatStickTopBarUI) aUListenerS0S0303002_34.l0).framelayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framelayout");
            frameLayout = null;
        }
        C02WI c02wi = new C02WI(frameLayout);
        int i = aUListenerS0S0303002_34.i5;
        ChatStickTopBarUI chatStickTopBarUI = (ChatStickTopBarUI) aUListenerS0S0303002_34.l0;
        PriorityChatStickTopBarModel priorityChatStickTopBarModel = (PriorityChatStickTopBarModel) aUListenerS0S0303002_34.l1;
        int[] iArr = (int[]) aUListenerS0S0303002_34.l2;
        Iterator<View> it2 = c02wi.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            View next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = next;
            if (i2 != i) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView");
                ChatStickTopBarItemView chatStickTopBarItemView = (ChatStickTopBarItemView) view;
                PriorityChatStickTopBarModel floatBarModule = chatStickTopBarItemView.getFloatBarModule();
                Intrinsics.checkNotNull(priorityChatStickTopBarModel);
                Intrinsics.checkNotNull(floatBarModule);
                float secondItemMarginOffset = chatStickTopBarUI.getSecondItemMarginOffset(priorityChatStickTopBarModel, floatBarModule) + ((iArr[i2] - r2) * fFloatValue);
                int fullShadowHeightForBottomItem = chatStickTopBarUI.getFullShadowHeightForBottomItem(floatBarModule);
                int i4 = (int) secondItemMarginOffset;
                Integer numValueOf = Integer.valueOf((int) f2);
                if (i2 != 0) {
                    fullShadowHeightForBottomItem = (int) (fullShadowHeightForBottomItem - ((fullShadowHeightForBottomItem - chatStickTopBarUI.getItemHeight(floatBarModule)) * fFloatValue));
                }
                chatStickTopBarUI.changeItemLp(view, i4, numValueOf, Integer.valueOf(fullShadowHeightForBottomItem));
                if (i2 != 0) {
                    f = 0.0f;
                } else {
                    f = chatStickTopBarUI.SECOND_ITEM_ALPHA;
                }
                chatStickTopBarItemView.setAlpha(f + ((1 - f) * fFloatValue));
            }
            i2 = i3;
        }
        ((ChatStickTopBarUI) aUListenerS0S0303002_34.l0).changeContainerLp((int) (aUListenerS0S0303002_34.i3 + (aUListenerS0S0303002_34.i4 * fFloatValue)));
    }

    public AUListenerS0S0303002_34(float f, float f2, ChatStickTopBarUI chatStickTopBarUI, int i, int i2, int i3, PriorityChatStickTopBarModel priorityChatStickTopBarModel, int[] iArr, int i4) {
        this.$t = i4;
        this.f6 = f;
        this.f7 = f2;
        this.l0 = chatStickTopBarUI;
        this.i3 = i;
        this.i4 = i2;
        this.i5 = i3;
        this.l1 = priorityChatStickTopBarModel;
        this.l2 = iArr;
    }
}
