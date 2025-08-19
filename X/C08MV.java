package X;

import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.08MV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08MV {
    public View LIZ;
    public final ViewStub LIZIZ;
    public TransmitHandler LIZJ;
    public final C08MZ LIZLLL = new Runnable() { // from class: X.08MZ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZ();
        }
    };

    public final void LIZ() {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZ, "scaleY", 1.0f, 0.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.08MW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ViewStub viewStub = this.a.LIZIZ;
                if (viewStub != null) {
                    viewStub.setVisibility(8);
                }
                View view2 = this.a.LIZ;
                if (view2 != null) {
                    view2.clearAnimation();
                    this.a.LIZ.setVisibility(8);
                }
            }
        });
        animatorSet.start();
        EventBusWrapper.unregister(this);
        TransmitHandler transmitHandler = this.LIZJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    public final void LIZIZ() {
        if (this.LIZ == null) {
            this.LIZ = this.LIZIZ.inflate();
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BubbleGuideHelper_show_handler");
        this.LIZJ = transmitHandler;
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("photo_notice");
        mobClickObtain.setLabelName("shoot_bottom_tab");
        MobClickHelper.onEvent(mobClickObtain);
        EventBusWrapper.register(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS42S0100000_4(this, 606));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "scaleX", 0.0f, 1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZ, "scaleY", 0.0f, 1.0f, 1.0f);
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(800L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.08MX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                this.a.LIZ.setVisibility(0);
            }
        });
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        this.LIZJ.post(new Runnable() { // from class: X.08MY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                animatorSet.start();
            }
        });
        this.LIZJ.postDelayed(this.LIZLLL, 6000L);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(C946460acz c946460acz) {
        LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.08MZ] */
    public C08MV(ViewStub viewStub) {
        this.LIZIZ = viewStub;
    }
}
