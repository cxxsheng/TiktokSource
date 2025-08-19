package X;

import Y.AObjectS144S0100000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoTipsViewModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0855, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0855 extends AbsLVFeedPresenter {
    public boolean b;
    public final RunnableC21011084w c = new Runnable() { // from class: X.084w
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            DuxTextView duxTextView;
            View view = this.a.getView();
            if ((view instanceof DuxTextView) && (duxTextView = (DuxTextView) view) != null) {
                this.a.W(duxTextView, false);
            }
        }
    };
    public final AObjectS144S0100000_4 d = new AObjectS144S0100000_4(this, 192);
    public final LinkedList<C2066407wR> e = new LinkedList<>();
    public final AObjectS144S0100000_4 f = new AObjectS144S0100000_4(this, 191);

    public final LongVideoTipsViewModel X() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        return C2066307wQ.LIZ(c1025120cfr);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((QLiveData) X().e.getValue()).removeObserver(this.d);
        ((QLiveData) X().f.getValue()).removeObserver(this.f);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (hasBind()) {
            return;
        }
        ((TextView) getQuery().view()).setMovementMethod(LinkMovementMethod.getInstance());
        ((QLiveData) X().e.getValue()).observe(getQContext().lifecycleOwner(), this.d);
        ((QLiveData) X().f.getValue()).observe(getQContext().lifecycleOwner(), this.f);
        ViewExtensionsKt.makeGone(getQuery().view());
    }

    public static float V(DuxTextView duxTextView, CharSequence charSequence) {
        TextPaint paint = duxTextView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), paint, UserPublishActiveness.INVALID_VALUE).build();
        Intrinsics.checkNotNull(staticLayoutBuild);
        return staticLayoutBuild.getLineWidth(0) + duxTextView.getPaddingStart() + duxTextView.getPaddingEnd();
    }

    public final void W(final DuxTextView duxTextView, boolean z) {
        float fV = V(duxTextView, duxTextView.getText().toString());
        if (z) {
            getView().setVisibility(8);
            this.b = false;
            duxTextView.setText("");
            getView().getLayoutParams().width = 0;
            getView().requestLayout();
            this.d.onChanged(this.e.poll());
        } else if (!this.b && getView().getVisibility() != 8) {
            this.b = true;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) fV, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, NitaOptAB.OPEN_ALL));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.084v
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    duxTextView.setText("");
                    this.getView().setVisibility(8);
                    AnonymousClass0855 anonymousClass0855 = this;
                    anonymousClass0855.b = false;
                    C2066407wR c2066407wRPoll = anonymousClass0855.e.poll();
                    if (c2066407wRPoll != null) {
                        this.d.onChanged(c2066407wRPoll);
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
        X().Yk1(false);
        X().d = -1;
    }
}
