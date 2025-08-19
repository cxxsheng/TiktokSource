package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C966903jU {
    public final Context LIZ;
    public final List<Animator> LIZIZ;

    public C966903jU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZ(View view, C967003jV params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (view == null) {
            return;
        }
        ((ArrayList) this.LIZIZ).clear();
        if (z) {
            if (params.LIZ == 2) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", UIUtils.dip2Px(this.LIZ, 17), 0.0f);
                objectAnimatorOfFloat.setDuration(params.LIZIZ);
                objectAnimatorOfFloat2.setDuration(params.LIZIZ);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                List<Animator> list = this.LIZIZ;
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                ((ArrayList) list).add(objectAnimatorOfFloat);
                List<Animator> list2 = this.LIZIZ;
                Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                ((ArrayList) list2).add(objectAnimatorOfFloat2);
            } else {
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), 0.0f);
                objectAnimatorOfFloat3.setDuration(params.LIZIZ);
                objectAnimatorOfFloat4.setDuration(params.LIZIZ);
                objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                List<Animator> list3 = this.LIZIZ;
                Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                ((ArrayList) list3).add(objectAnimatorOfFloat3);
                List<Animator> list4 = this.LIZIZ;
                Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                ((ArrayList) list4).add(objectAnimatorOfFloat4);
            }
        } else if (params.LIZ == 2) {
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f);
            objectAnimatorOfFloat5.setDuration(params.LIZIZ);
            objectAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
            List<Animator> list5 = this.LIZIZ;
            Intrinsics.checkNotNull(objectAnimatorOfFloat5);
            ((ArrayList) list5).add(objectAnimatorOfFloat5);
        } else {
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), -(r0[0] + view.getWidth()));
            objectAnimatorOfFloat6.setDuration(params.LIZIZ);
            objectAnimatorOfFloat7.setDuration(params.LIZIZ);
            objectAnimatorOfFloat6.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat7.setInterpolator(new LinearInterpolator());
            List<Animator> list6 = this.LIZIZ;
            Intrinsics.checkNotNull(objectAnimatorOfFloat6);
            ((ArrayList) list6).add(objectAnimatorOfFloat6);
            List<Animator> list7 = this.LIZIZ;
            Intrinsics.checkNotNull(objectAnimatorOfFloat7);
            ((ArrayList) list7).add(objectAnimatorOfFloat7);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.LIZIZ);
        animatorSet.start();
    }
}
