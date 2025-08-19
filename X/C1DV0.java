package X;

import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.IMuteRemindManager;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.1DV0, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DV0 extends C1DV1 {
    public boolean y;

    @Override // X.C1DV1, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        this.y = false;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LIZJ;
    }

    @Override // X.C1DV1
    public final boolean wi() {
        IMuteRemindManager iMuteRemindManager;
        IMuteModeService iMuteModeService = this.o;
        if (iMuteModeService != null && iMuteModeService.LIZLLL()) {
            if (this.x == 0 || ((iMuteRemindManager = this.p) != null && iMuteRemindManager.LJFF())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        View view;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IMuteModeService iMuteModeService;
        super.Yh();
        this.y = true;
        ServiceManager serviceManager = ServiceManager.get();
        if ((serviceManager == null || (iMuteModeService = (IMuteModeService) serviceManager.getService(IMuteModeService.class)) == null || iMuteModeService.LJIIJ()) && C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()) && (view = this.contentView) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvr)) != null) {
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0i4S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (PopViewManager.LJI(EnterHomeTrigger.LIZ).isEmpty() && PopViewManager.LJI(AppForegroundTrigger.LIZ).isEmpty()) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.sendAccessibilityEvent(128);
                    }
                }
            }, 1500L);
        }
    }

    @Override // X.C1DV1, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        EventBusWrapper.unregister(this);
        if (MuteModeService.LIZIZ.LIZIZ()) {
            if (this.x == 2) {
                Ci();
            }
            C1DV1.xi(this.u);
            C1DV1.xi(this.f4701t);
            C1DV1.xi(this.s);
            this.x = 0;
            this.containerView.setVisibility(8);
        }
    }

    @Override // X.C1DV1
    public final void Ai(boolean z) {
        super.Ai(z);
        View view = this.v;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 612));
        }
    }

    @Override // X.C1DV1, com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        IMuteRemindManager iMuteRemindManager;
        super.Qh(room);
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0100000_4(this, 611));
        }
        this.containerView.setVisibility(0);
        IMuteModeService iMuteModeService = this.o;
        if (iMuteModeService != null && iMuteModeService.LIZIZ() && !this.o.LJIL() && (iMuteRemindManager = this.p) != null && !iMuteRemindManager.LIZIZ()) {
            if (this.x == 0) {
                C1DV1.Di(this.s);
                C1DV1.Di(this.u);
                C1DV1.Di(this.f4701t);
                C1DV1.ui(1.0f, this.u);
                C1DV1.ui(1.0f, this.f4701t);
                this.x = 1;
                yi(1);
            }
            if (this.x == 2) {
                Ci();
                yi(2);
                return;
            }
            return;
        }
        IMuteModeService iMuteModeService2 = this.o;
        if (iMuteModeService2 == null || iMuteModeService2.LIZIZ()) {
            return;
        }
        this.containerView.setVisibility(8);
        C1DV1.xi(this.s);
        C1DV1.xi(this.u);
        C1DV1.xi(this.f4701t);
        yi(0);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMuteRemindEvent(C1862190yRy event) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            if (event.LIZIZ) {
                if (this.y) {
                    C1DV1.zi(this, true);
                    return;
                } else {
                    C1DV1.zi(this, false);
                    return;
                }
            }
            C1DV1.zi(this, false);
            return;
        }
        yi(0);
        int i = this.x;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.v, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(250L);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.w, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat2.setDuration(100L);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.u, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat3.setDuration(250L);
                    Context context = this.context;
                    if (context != null) {
                        C1DV8 c1dv8 = this.q;
                        if (c1dv8 != null && c1dv8.LIZIZ()) {
                            fDip2Px = vi();
                        } else {
                            fDip2Px = UIUtils.dip2Px(context, 49.5f);
                        }
                    } else {
                        fDip2Px = 0.0f;
                    }
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.s, "translationX", -fDip2Px, 0.0f);
                    objectAnimatorOfFloat4.setDuration(250L);
                    objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1DV3
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1DV1.xi(this.v);
                            C1DV1.xi(this.u);
                            C1DV1.xi(this.f4701t);
                            C1DV1.xi(this.s);
                            this.containerView.setVisibility(8);
                        }
                    });
                    animatorSet.start();
                }
            } else {
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.u, "alpha", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.u, "alpha", 1.0f, 0.0f);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(250L);
                animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1DV4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1DV1.xi(this.u);
                        C1DV1.xi(this.f4701t);
                        C1DV1.xi(this.s);
                        this.containerView.setVisibility(8);
                    }
                });
                animatorSet2.start();
            }
        } else {
            this.containerView.setVisibility(8);
            C1DV1.xi(this.s);
        }
        this.x = 0;
    }
}
