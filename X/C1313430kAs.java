package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.teen.protection.ui.TeenTimeLockActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313430kAs extends AbstractC1314910kDG {
    public Map<Integer, View> j = new LinkedHashMap();
    public CountDownTimerC1313460kAv k;
    public ObjectAnimator l;

    @Override // X.AbstractC1314910kDG
    public final EditText getEditText() {
        return null;
    }

    @Override // X.AbstractC1314910kDG
    public final String getEnterFrom() {
        return "";
    }

    @Override // X.AbstractC1314910kDG
    public final int getLayout() {
        return R.layout.__res_0x7f0d36d1;
    }

    @Override // X.AbstractC1314910kDG, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/protection/ui/TeenU14LockFragment";
    }

    @Override // X.AbstractC1314910kDG, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenU14LockFragment";
    }

    @Override // X.AbstractC1314910kDG
    public final DmtTextView zV() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void EV(long j) {
        if (j == 0) {
            ObjectAnimator objectAnimator = this.l;
            if (objectAnimator != null) {
                objectAnimator.reverse();
            }
            ObjectAnimator objectAnimator2 = this.l;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
            }
            ObjectAnimator objectAnimator3 = this.l;
            if (objectAnimator3 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new AnimatorListenerAdapter() { // from class: X.0kD5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        TeenTimeLockActivity teenTimeLockActivity;
                        String str;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        FragmentActivity activity = this.a.getActivity();
                        if ((activity instanceof TeenTimeLockActivity) && (teenTimeLockActivity = (TeenTimeLockActivity) activity) != null && !teenTimeLockActivity.isFinishing()) {
                            if (teenTimeLockActivity.Y3()) {
                                str = "time_lock";
                            } else {
                                str = "curfew";
                            }
                            C1314860kDB.LIZIZ(str, "reset");
                            teenTimeLockActivity.finish();
                        }
                    }
                });
                return;
            }
            return;
        }
        long j2 = j / 3600;
        long j3 = 60;
        long j4 = j - ((j2 * j3) * j3);
        long j5 = j4 / j3;
        String str = String.format("%02d: %02d: %02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j5), Long.valueOf(j4 - (j3 * j5))}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView = (TextView) _$_findCachedViewById(R.id.e_f_res_0x7f0a2624);
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0kAv, android.os.CountDownTimer, java.lang.Object] */
    @Override // X.AbstractC1314910kDG, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initViews(View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initViews(view);
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.statusBarDarkFont(false);
            immersionBarWith.init();
        }
        long jLIZJ = TeenTimeManager.LIZJ();
        Calendar calendar = Calendar.getInstance(TeenTimeManager.LJIIJJI());
        calendar.setTimeInMillis(jLIZJ);
        calendar.set(11, 6);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (timeInMillis < jLIZJ) {
            timeInMillis += 86400000;
        }
        final long j = timeInMillis - jLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start count down time ");
        sb.append(j);
        ALog.i("TeenU14LockFragment", StringBuilderCache.release(sb));
        EV(j / 1000);
        if (this.k == null) {
            ?? r0 = new CountDownTimer(j) { // from class: X.0kAv
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.EV(0L);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    this.EV(j2 / 1000);
                }
            };
            this.k = r0;
            CallbackContextCarrier.captureAndSet(r0);
            r0.start();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(_$_findCachedViewById(R.id.ao2), "alpha", 0.0f, 0.85f);
        this.l = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
        }
        ObjectAnimator objectAnimator = this.l;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        ObjectAnimator objectAnimator2 = this.l;
        if (objectAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator2, new AnimatorListenerAdapter() { // from class: X.0kAu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) this.a._$_findCachedViewById(R.id.lottie_view);
                    if (lottieAnimationView != null) {
                        lottieAnimationView.playAnimation();
                    }
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.a._$_findCachedViewById(R.id.lottie_view);
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setRepeatCount(0);
                    }
                }
            });
        }
    }
}
