package X;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$autoNext$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0WvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC842890WvE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FullScreenPlayerUserGuidePresenter a;
    public final /* synthetic */ FullScreenPlayerUserGuidePresenter.GuideType b;

    public RunnableC842890WvE(FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter, FullScreenPlayerUserGuidePresenter.GuideType guideType) {
        this.a = fullScreenPlayerUserGuidePresenter;
        this.b = guideType;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter = this.a;
        fullScreenPlayerUserGuidePresenter.s = this.b;
        fullScreenPlayerUserGuidePresenter.z0(true);
        FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter2 = this.a;
        FullScreenPlayerUserGuidePresenter.Alignment alignment = this.b.getAlignment();
        fullScreenPlayerUserGuidePresenter2.getClass();
        try {
            View view = fullScreenPlayerUserGuidePresenter2.getView();
            if (view instanceof ConstraintLayout) {
                objCreateFailure = (ConstraintLayout) view;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.ful17", "app1ali6tmas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) objCreateFailure;
        if (constraintLayout != null) {
            int iLIZJ = (int) (DuxUnitExtensionKt.LIZJ(QPresenterKt.getActivity(fullScreenPlayerUserGuidePresenter2)) / 3.0f);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.clear(fullScreenPlayerUserGuidePresenter2.w0().getId(), 6);
            constraintSet.clear(fullScreenPlayerUserGuidePresenter2.w0().getId(), 7);
            int i = C842910WvG.LIZ[alignment.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        constraintSet.connect(fullScreenPlayerUserGuidePresenter2.w0().getId(), 7, 0, 7);
                        constraintSet.constrainWidth(fullScreenPlayerUserGuidePresenter2.w0().getId(), iLIZJ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    constraintSet.connect(fullScreenPlayerUserGuidePresenter2.w0().getId(), 6, 0, 6);
                    constraintSet.constrainWidth(fullScreenPlayerUserGuidePresenter2.w0().getId(), iLIZJ);
                }
            } else {
                constraintSet.connect(fullScreenPlayerUserGuidePresenter2.w0().getId(), 6, 0, 6);
                constraintSet.connect(fullScreenPlayerUserGuidePresenter2.w0().getId(), 7, 0, 7);
                constraintSet.constrainWidth(fullScreenPlayerUserGuidePresenter2.w0().getId(), 0);
            }
            constraintSet.applyTo(constraintLayout);
        }
        FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter3 = this.a;
        FullScreenPlayerUserGuidePresenter.GuideType guideType = this.b;
        fullScreenPlayerUserGuidePresenter3.getClass();
        if (guideType == FullScreenPlayerUserGuidePresenter.GuideType.LONG_PRESS) {
            fullScreenPlayerUserGuidePresenter3.w0().setImageResource(0);
        } else {
            fullScreenPlayerUserGuidePresenter3.w0().setImageDrawable(fullScreenPlayerUserGuidePresenter3.x0());
        }
        fullScreenPlayerUserGuidePresenter3.w0().setPivotX(fullScreenPlayerUserGuidePresenter3.w0().getWidth() / 2.0f);
        fullScreenPlayerUserGuidePresenter3.w0().setPivotY(fullScreenPlayerUserGuidePresenter3.w0().getHeight() / 2.0f);
        if (guideType == FullScreenPlayerUserGuidePresenter.GuideType.VOLUME) {
            fullScreenPlayerUserGuidePresenter3.w0().setRotation(180.0f);
        } else {
            fullScreenPlayerUserGuidePresenter3.w0().setRotation(0.0f);
        }
        ((TextView) fullScreenPlayerUserGuidePresenter3.q.getValue()).setText(guideType.getHintRes());
        fullScreenPlayerUserGuidePresenter3.y0().cancelAnimation();
        fullScreenPlayerUserGuidePresenter3.y0().setAnimation(guideType.getLottieAnimName());
        this.a.z0(false);
        FullScreenPlayerUserGuidePresenter.GuideType guideTypeNextType = this.b.nextType();
        FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter4 = this.a;
        Fragment fragment = fullScreenPlayerUserGuidePresenter4.getQContext().getUiManager().getFragment();
        if (fragment == null ? QPresenterKt.getActivity(fullScreenPlayerUserGuidePresenter4).getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED : !(!fragment.isRemoving() && !fragment.isDetached() && fragment.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED)) {
            Job job = fullScreenPlayerUserGuidePresenter4.r;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            fullScreenPlayerUserGuidePresenter4.r = null;
            return;
        }
        Job job2 = fullScreenPlayerUserGuidePresenter4.r;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        fullScreenPlayerUserGuidePresenter4.r = null;
        fullScreenPlayerUserGuidePresenter4.r = LifecycleOwnerKt.getLifecycleScope(fullScreenPlayerUserGuidePresenter4.c0()).launchWhenResumed(new FullScreenPlayerUserGuidePresenter$autoNext$1(guideTypeNextType, fullScreenPlayerUserGuidePresenter4, null));
    }
}
