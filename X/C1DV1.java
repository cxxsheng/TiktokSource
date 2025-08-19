package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.IMuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1DV1, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1DV1 extends AbstractC925730a5Y {
    public final IMuteModeService o;
    public final IMuteRemindManager p;
    public final C1DV8 q;
    public final int r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f4701t;
    public SmartImageView u;
    public View v;
    public TextView w;
    public volatile int x;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewMuteCoverWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract boolean wi();

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o83;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void ti() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C920130ZwW.LIZ) {
            return R.layout.__res_0x7f0d2268;
        }
        return R.layout.__res_0x7f0d2267;
    }

    public C1DV1() {
        IMuteRemindManager muteRemindManager;
        IMuteModeService iMuteModeService;
        IMuteModeService iMuteModeServiceLJJ = MuteModeServiceImpl.LJJ();
        this.o = iMuteModeServiceLJJ;
        C1DV8 c1dv8LJIIIIZZ = null;
        if (iMuteModeServiceLJJ != null) {
            muteRemindManager = iMuteModeServiceLJJ.getMuteRemindManager();
        } else {
            muteRemindManager = null;
        }
        this.p = muteRemindManager;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iMuteModeService = (IMuteModeService) serviceManager.getService(IMuteModeService.class)) != null) {
            c1dv8LJIIIIZZ = iMuteModeService.LJIIIIZZ();
        }
        this.q = c1dv8LJIIIIZZ;
        if (c1dv8LJIIIIZZ != null) {
            c1dv8LJIIIIZZ.LIZ();
        }
        this.r = 8000;
    }

    public final float vi() {
        Float fValueOf;
        TextPaint paint;
        TextView textView = this.w;
        if (textView != null && (paint = textView.getPaint()) != null) {
            fValueOf = Float.valueOf(paint.measureText(textView.getText().toString()));
        } else {
            fValueOf = null;
        }
        View view = this.v;
        if (view != null) {
            view.getPaddingEnd();
        }
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            frameLayout.getWidth();
        } else {
            SmartImageView smartImageView = this.u;
            if (smartImageView != null) {
                smartImageView.getWidth();
            }
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 0.0f;
    }

    public final void Ci() {
        float fDip2Px;
        float fDip2Px2;
        if (this.x == 2) {
            this.x = 1;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.v, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.u, "scaleX", 0.8f, 1.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.u, "scaleY", 0.8f, 1.0f);
            objectAnimatorOfFloat3.setDuration(300L);
            Context context = this.context;
            if (context != null) {
                C1DV8 c1dv8 = this.q;
                if (c1dv8 != null && c1dv8.LIZIZ()) {
                    fDip2Px2 = vi();
                } else {
                    fDip2Px2 = UIUtils.dip2Px(context, 49.5f);
                }
                fDip2Px = fDip2Px2 + UIUtils.dip2Px(context, 0.0f);
            } else {
                fDip2Px = 0.0f;
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.s, "translationX", -fDip2Px, 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
            Di(this.f4701t);
            ui(0.0f, this.f4701t);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f4701t, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat5.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat5);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1DV5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1DV1.xi(this.a.v);
                    this.a.yi(1);
                }
            });
            animatorSet.start();
        }
    }

    public static void Di(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static void xi(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void yi(int i) {
        Eh().fl1().setValue(Integer.valueOf(i));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Qh(Room room) {
        FrameLayout frameLayout;
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        TextView textView = null;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvr);
        } else {
            frameLayout = null;
        }
        this.s = frameLayout;
        View view2 = this.contentView;
        if (view2 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rvp);
        } else {
            smartImageView = null;
        }
        this.f4701t = smartImageView;
        View view3 = this.contentView;
        if (view3 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.rvo);
        } else {
            smartImageView2 = null;
        }
        this.u = smartImageView2;
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.rvx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view5 = this.contentView;
        if (view5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.rvu);
        }
        this.w = textView;
        EventBusWrapper.register(this);
    }

    public void Ai(final boolean z) {
        boolean z2;
        float fDip2Px;
        float fDip2Px2;
        if (this.x == 1) {
            this.x = 2;
            View view = this.v;
            if (view != null && view.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                ui(0.0f, this.v);
                ui(0.0f, this.w);
                Di(this.v);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.v, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.w, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setStartDelay(50L);
            objectAnimatorOfFloat2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.u, "scaleX", 1.0f, 0.8f);
            objectAnimatorOfFloat3.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.u, "scaleY", 1.0f, 0.8f);
            objectAnimatorOfFloat4.setDuration(300L);
            Context context = this.context;
            if (context != null) {
                C1DV8 c1dv8 = this.q;
                if (c1dv8 != null && c1dv8.LIZIZ()) {
                    fDip2Px2 = vi();
                } else {
                    fDip2Px2 = UIUtils.dip2Px(context, 49.5f);
                }
                fDip2Px = fDip2Px2 + UIUtils.dip2Px(context, 0.0f);
            } else {
                fDip2Px = 0.0f;
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.s, "translationX", 0.0f, -fDip2Px);
            objectAnimatorOfFloat5.setDuration(300L);
            objectAnimatorOfFloat5.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f4701t, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat6.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1DV2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (z) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "AbsPreviewMuteBaseWidget$spreadOut$2$1_onAnimationEnd");
                        final C1DV1 c1dv1 = this;
                        Runnable runnable = new Runnable() { // from class: X.1DV7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1dv1.Ci();
                            }
                        };
                        int i = c1dv1.r;
                        if (i <= 0) {
                            i = 8000;
                        }
                        transmitHandler.postDelayed(runnable, i);
                    }
                    C1DV1.xi(this.f4701t);
                    C1DV1.ui(1.0f, this.f4701t);
                }
            });
            animatorSet.start();
        }
    }

    public static void ui(float f, View view) {
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        IMuteModeService iMuteModeService = this.o;
        if (iMuteModeService == null || !iMuteModeService.isMuteExperimentOpen()) {
            return false;
        }
        boolean z = C172300ec.LIZ;
        if (!C172300ec.LIZ) {
            return false;
        }
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "xtab_homepage_allpage_single") && vHPreviewContext.H0 == 1) {
            return false;
        }
        return true;
    }

    public static void zi(final C1DV1 c1dv1, final boolean z) {
        long j;
        if (c1dv1.wi()) {
            final boolean z2 = true;
            if (z) {
                c1dv1.yi(2);
            } else {
                c1dv1.yi(1);
            }
            c1dv1.x = 1;
            Di(c1dv1.s);
            ui(0.0f, c1dv1.u);
            Di(c1dv1.u);
            ui(0.0f, c1dv1.f4701t);
            Di(c1dv1.f4701t);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1dv1.u, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1dv1.f4701t, "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            if (z) {
                j = 250;
            } else {
                j = 0;
            }
            animatorSet.setDuration(j);
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1DV6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (z) {
                        c1dv1.Ai(z2);
                        IMuteRemindManager iMuteRemindManager = c1dv1.p;
                        if (iMuteRemindManager != null) {
                            iMuteRemindManager.LIZLLL();
                        }
                    }
                }
            });
            animatorSet.start();
        }
    }
}
