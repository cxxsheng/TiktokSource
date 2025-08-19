package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.matchroom.IPlayerPosition;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter.SendDanmuMsgPresenter;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessViewHolder;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.LiveThumbProcessViewHolder;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AUListenerS37S0110000_3 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final void onAnimationUpdate$0(AUListenerS37S0110000_3 aUListenerS37S0110000_3, ValueAnimator animator) {
        IPlayerPosition iPlayerPosition;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (!Float.isNaN(fFloatValue) && !Float.isInfinite(fFloatValue)) {
            WeakReference<IPlayerPosition> weakReference = MatchRoomLandScapeAnimUtil.LJIIL;
            if (weakReference != null && (iPlayerPosition = weakReference.get()) != null && aUListenerS37S0110000_3.z1) {
                iPlayerPosition.updateScale(fFloatValue, fFloatValue);
                return;
            }
            View view = (View) aUListenerS37S0110000_3.l0;
            view.setScaleX(fFloatValue);
            view.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS37S0110000_3 aUListenerS37S0110000_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedFraction() == 1.0f) {
            View view = ((SendDanmuMsgPresenter) aUListenerS37S0110000_3.l0).l;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSend");
                view = null;
            }
            UtilityKotlinExtentionsKt.LJIIJ(view, aUListenerS37S0110000_3.z1);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS37S0110000_3 aUListenerS37S0110000_3, ValueAnimator it) {
        View viewLJFF;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textViewLJI = ((ThumbProcessViewHolder) aUListenerS37S0110000_3.l0).LJI();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textViewLJI.setAlpha(((Float) animatedValue).floatValue());
        if (aUListenerS37S0110000_3.z1 && (viewLJFF = ((ThumbProcessViewHolder) aUListenerS37S0110000_3.l0).LJFF()) != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            viewLJFF.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS37S0110000_3 aUListenerS37S0110000_3, ValueAnimator it) {
        View view;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textViewLIZLLL = ((LiveThumbProcessViewHolder) aUListenerS37S0110000_3.l0).LIZLLL();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textViewLIZLLL.setAlpha(((Float) animatedValue).floatValue());
        if (aUListenerS37S0110000_3.z1 && (view = (View) ((LiveThumbProcessViewHolder) aUListenerS37S0110000_3.l0).LJIIIIZZ.getValue()) != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public AUListenerS37S0110000_3(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
