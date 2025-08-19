package X;

import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Lfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552970Lfg {
    public static Message LIZ;

    public static void LIZIZ(Message message, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Message message2 = LIZ;
        if (message2 == null || !message2.equals(message)) {
            new C1854550yFe();
            HashMap map = new HashMap();
            map.put("conversation_id", conversationId);
            C1866710yZG.LJFF("chat_video_emoji_show", map);
            LIZ = message;
        }
    }

    public static void LIZ(final View view, final Message message, final Function0 function0) {
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 8) {
            view.setVisibility(8);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) UIUtils.dip2Px(view.getContext(), 58.0f), 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(view, 20));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.083d
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Map<String, String> localExt;
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
                Message message2 = message;
                if (message2 != null && (localExt = message2.getLocalExt()) != null) {
                    localExt.put("l:aweme_reply_and_comment_emoji_list_is_show", "0");
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.start();
    }
}
