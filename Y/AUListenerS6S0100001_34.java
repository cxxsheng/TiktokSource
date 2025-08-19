package Y;

import X.C20556115Oy;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AUListenerS6S0100001_34 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS6S0100001_34 aUListenerS6S0100001_34, ValueAnimator animation) {
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            RecyclerView recyclerView = ((GroupAtUI) aUListenerS6S0100001_34.l0).mMemberListView;
            if (recyclerView != null) {
                recyclerView.setTranslationY(aUListenerS6S0100001_34.f1 * fFloatValue);
            }
            View view = ((GroupAtUI) aUListenerS6S0100001_34.l0).blackBgView;
            if (view != null) {
                view.setAlpha(1 - fFloatValue);
            }
            ((GroupAtUI) aUListenerS6S0100001_34.l0).changeForegroundAlpha((int) ((1 - fFloatValue) * 255));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS6S0100001_34 aUListenerS6S0100001_34, ValueAnimator animation) {
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            RecyclerView recyclerView = ((SingleChatAtUI) aUListenerS6S0100001_34.l0).mMemberListView;
            if (recyclerView != null) {
                recyclerView.setTranslationY(aUListenerS6S0100001_34.f1 * fFloatValue);
            }
            View view = ((SingleChatAtUI) aUListenerS6S0100001_34.l0).blackBgView;
            if (view != null) {
                view.setAlpha(1 - fFloatValue);
            }
            ((SingleChatAtUI) aUListenerS6S0100001_34.l0).changeForegroundAlpha((int) ((1 - fFloatValue) * 255));
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS6S0100001_34 aUListenerS6S0100001_34, ValueAnimator it) {
        View parentView;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        VoiceAndTextContentCellUI voiceAndTextContentCellUI = (VoiceAndTextContentCellUI) aUListenerS6S0100001_34.l0;
        voiceAndTextContentCellUI.changeContentLayout((int) aUListenerS6S0100001_34.f1, (int) (voiceAndTextContentCellUI.withOutTextHeight + (voiceAndTextContentCellUI.loadingHeight * fFloatValue)));
        C20556115Oy c20556115Oy = ((VoiceAndTextContentCellUI) aUListenerS6S0100001_34.l0).voiceTextContentViewStub;
        if (c20556115Oy != null && (parentView = c20556115Oy.getParentView()) != null) {
            parentView.setAlpha(fFloatValue);
        }
    }

    public AUListenerS6S0100001_34(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
