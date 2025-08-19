package X;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059100dYf implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public String a = "other_type";
    public final /* synthetic */ CommentNestedLayout b;
    public final /* synthetic */ Context c;

    public final void LIZ() {
        Activity activity;
        CommentNestedLayout commentNestedLayout = this.b;
        commentNestedLayout.W = false;
        commentNestedLayout.setVisibility(8);
        this.b.LJIIZILJ();
        this.b.setMIsFocus(false);
        Function2<Integer, String, Integer> dismissAnimateStateChange = this.b.getDismissAnimateStateChange();
        if (dismissAnimateStateChange != null) {
            dismissAnimateStateChange.invoke(1, this.a);
        }
        CommentNestedLayout commentNestedLayout2 = this.b;
        if (commentNestedLayout2.D) {
            commentNestedLayout2.D = false;
        }
        C1046610dEW c1046610dEW = new C1046610dEW("dismiss tranAnimator end ", null);
        c1046610dEW.LIZ.put("currentValue", String.valueOf(this.b.getTranslationY()));
        C1064340dh7.LIZIZ.LIZ("commentlog_panel_hide", c1046610dEW);
        Context context = this.c;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
            CommentNestedLayout commentNestedLayout3 = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide onAnimationEnd ");
            sb.append(activity);
            sb.append(' ');
            sb.append(activity.getCurrentFocus());
            StringBuilderCache.release(sb);
            commentNestedLayout3.getClass();
        }
        this.b.getVisibility();
        if (!this.b.LJIIJ() && C1045880dDL.LIZ) {
            this.b.setTranslationX(0.0f);
            this.b.setX(0.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LIZ();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.b.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CommentNestedLayout commentNestedLayout = this.b;
        commentNestedLayout.W = false;
        commentNestedLayout.LJIIZILJ();
        this.b.setMIsFocus(false);
        this.b.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CommentNestedLayout commentNestedLayout = this.b;
        if (commentNestedLayout.H0 || (!commentNestedLayout.W && commentNestedLayout.getTranslationY() <= this.b.r)) {
            Function2<? super Boolean, ? super String, Unit> function2 = this.b.V0;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, this.a);
            }
            this.b.getClass();
        }
        this.b.W = true;
        C1046610dEW c1046610dEW = new C1046610dEW("dismiss tranAnimator start ", null);
        c1046610dEW.LIZ.put("currentValue", String.valueOf(this.b.getTranslationY()));
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_hide", c1046610dEW, ReportType.NORMAL);
        this.b.getClass();
    }

    public C1059100dYf(Context context, CommentNestedLayout commentNestedLayout) {
        this.b = commentNestedLayout;
        this.c = context;
    }
}
