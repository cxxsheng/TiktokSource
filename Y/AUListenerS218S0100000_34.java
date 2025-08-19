package Y;

import X.C1708710uSQ;
import X.C1725810uu0;
import X.C1751250vZ2;
import X.C1751290vZ6;
import X.C1751420vZJ;
import X.C1833610xhs;
import X.C1899550zQE;
import X.C20556115Oy;
import X.InterfaceC1725800utz;
import X.InterfaceC1751530vZU;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.BottomPanleAnimatorManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageChatMaskUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.PlogStreamDotSpanProvider;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.view.ShowImFeedShareAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ExTextView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AUListenerS218S0100000_34 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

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
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ(((BottomPanleAnimatorManager) aUListenerS218S0100000_34.l0).LIZIZ, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$11(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ShowImFeedShareAnimHelper showImFeedShareAnimHelper = (ShowImFeedShareAnimHelper) aUListenerS218S0100000_34.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        showImFeedShareAnimHelper.LJII(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$12(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleDraweeView simpleDraweeViewLJJIJIIJI = ((IMChangeStoryImageAnimFeedViewHolder) aUListenerS218S0100000_34.l0).LJJIJIIJI();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        simpleDraweeViewLJJIJIIJI.setAlpha(((Float) animatedValue).floatValue());
    }

    public AUListenerS218S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        IMViewExtKt.LIZIZ(((ReplyKeyboardDialogFragment) aUListenerS218S0100000_34.l0).getMContainer(), (int) ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$10(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        View parentView;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        GeneralNewVoiceViewHolder generalNewVoiceViewHolder = (GeneralNewVoiceViewHolder) aUListenerS218S0100000_34.l0;
        generalNewVoiceViewHolder.s4((int) generalNewVoiceViewHolder.c5, (int) (generalNewVoiceViewHolder.d5 + (generalNewVoiceViewHolder.e5 * fFloatValue)));
        C20556115Oy c20556115Oy = ((GeneralNewVoiceViewHolder) aUListenerS218S0100000_34.l0).X4;
        if (c20556115Oy != null && (parentView = c20556115Oy.getParentView()) != null) {
            parentView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ((View) aUListenerS218S0100000_34.l0, ((Integer) animatedValue).intValue());
        EventBusWrapper.post(new C1708710uSQ(true));
    }

    public static final void onAnimationUpdate$14(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        C1751420vZJ c1751420vZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C1751290vZ6 c1751290vZ6 = ((C1833610xhs) aUListenerS218S0100000_34.l0).c;
        if (c1751290vZ6 != null && (c1751420vZJ = c1751290vZ6.LJ) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            c1751420vZJ.LIZLLL = ((Float) animatedValue).floatValue();
        }
        C1833610xhs c1833610xhs = (C1833610xhs) aUListenerS218S0100000_34.l0;
        InterfaceC1751530vZU interfaceC1751530vZU = c1833610xhs.a;
        C1751290vZ6 c1751290vZ62 = c1833610xhs.c;
        if (c1751290vZ62 != null) {
            c1751290vZ62.LIZ(AudioPlayStatus.PLAY_PROGRESS);
        } else {
            c1751290vZ62 = null;
        }
        interfaceC1751530vZU.LIZ(c1751290vZ62);
    }

    public static final void onAnimationUpdate$2(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((BottomCardUI) aUListenerS218S0100000_34.l0).getMyView().getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((BottomCardUI) aUListenerS218S0100000_34.l0).getMyView(), layoutParams);
            ((BottomCardUI) aUListenerS218S0100000_34.l0).getLogic().updateInputPanelHeight();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        FrameLayout frameLayout = null;
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 0 && num.intValue() <= 97) {
            FrameLayout frameLayout2 = ((TopMessageChatMaskUI) aUListenerS218S0100000_34.l0).topMessageChatMaskFl;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageChatMaskFl");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.getBackground().mutate().setAlpha(num.intValue());
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        FrameLayout frameLayout = null;
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 0 && num.intValue() <= 97) {
            FrameLayout frameLayout2 = ((TopMessageInputMaskUI) aUListenerS218S0100000_34.l0).topMessageInputMaskFl;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.getBackground().mutate().setAlpha(num.intValue());
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((TopMsgViewHolder) aUListenerS218S0100000_34.l0).LIZLLL().setTextColor(num.intValue());
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 16 && num.intValue() <= 54) {
            float fIntValue = (num.intValue() - 16) / 38.0f;
            Iterator<T> it2 = ((TopMessageUI) aUListenerS218S0100000_34.l0).childViewHolders.iterator();
            while (it2.hasNext()) {
                ((TopMsgViewHolder) it2.next()).LJI(fIntValue, num.intValue());
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        float fFloatValue;
        View parentView;
        View parentView2;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue).floatValue();
        C20556115Oy c20556115Oy = ((VoiceAndTextContentCellUI) aUListenerS218S0100000_34.l0).voiceTextContentViewStub;
        if (c20556115Oy != null && (parentView2 = c20556115Oy.getParentView()) != null && (fValueOf = Float.valueOf(parentView2.getAlpha())) != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float fMax = Math.max(fFloatValue2, fFloatValue);
        C20556115Oy c20556115Oy2 = ((VoiceAndTextContentCellUI) aUListenerS218S0100000_34.l0).voiceTextContentViewStub;
        if (c20556115Oy2 != null && (parentView = c20556115Oy2.getParentView()) != null) {
            parentView.setAlpha(fMax);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1899550zQE) ((PlogStreamDotSpanProvider) aUListenerS218S0100000_34.l0).LIZIZ.getValue()).LIZ(new C1725810uu0(Integer.valueOf((int) (((Float) animatedValue).floatValue() * 255)), 3));
        Iterator<InterfaceC1725800utz> it2 = ((PlogStreamDotSpanProvider) aUListenerS218S0100000_34.l0).LIZLLL.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS218S0100000_34 aUListenerS218S0100000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ExTextView exTextView = ((C1751250vZ2) aUListenerS218S0100000_34.l0).b;
        if (exTextView != null) {
            exTextView.setScaleX(1.0f - (fFloatValue * 0.4f));
        }
        ExTextView exTextView2 = ((C1751250vZ2) aUListenerS218S0100000_34.l0).b;
        if (exTextView2 != null) {
            exTextView2.setScaleY(1.0f - (0.4f * fFloatValue));
        }
        ExTextView exTextView3 = ((C1751250vZ2) aUListenerS218S0100000_34.l0).b;
        if (exTextView3 != null) {
            exTextView3.setAlpha(1 - fFloatValue);
        }
    }

    public AUListenerS218S0100000_34(View view, int i, int i2) {
        this.$t = i2;
        this.l0 = view;
    }

    public AUListenerS218S0100000_34(ShowImFeedShareAnimHelper showImFeedShareAnimHelper, int i, int i2) {
        this.$t = i2;
        this.l0 = showImFeedShareAnimHelper;
    }
}
