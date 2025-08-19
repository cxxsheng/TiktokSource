package com.bytedance.android.format.live.rips.forground;

import X.C0UU1;
import X.C1708080uRP;
import X.C1E0T;
import X.C2277301Dy9;
import X.C2277311DyA;
import X.C777130UTs;
import X.InterfaceC1728110uxi;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleLogic;
import com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleUI;
import com.bytedance.android.format.live.rips.forground.videomask.FormatLiveVideoMaskLogic;
import com.bytedance.android.format.live.rips.forground.videomask.FormatLiveVideoMaskUI;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatLiveForegroundUI extends NestedRipsUI<FormatLiveForgroundLogic, C777130UTs> {
    public static final C2277301Dy9 Companion = new Object() { // from class: X.1Dy9
    };
    public View bottomMaskView;
    public View topMaskView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d123b;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final void showMask() {
        TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0lWC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(300L);
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation2.setDuration(300L);
                View view = this.a.topMaskView;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                View view2 = this.a.bottomMaskView;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
                View view3 = this.a.topMaskView;
                if (view3 != null) {
                    view3.startAnimation(alphaAnimation);
                }
                View view4 = this.a.bottomMaskView;
                if (view4 != null) {
                    view4.startAnimation(alphaAnimation2);
                }
            }
        }, 300L);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777130UTs initialState() {
        return new C777130UTs("");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS880S0100000_49(this, 37));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveForgroundLogic provideLogic() {
        return new FormatLiveForgroundLogic(getInjectionAware());
    }

    public final void bindChildUI() {
        FormatLiveVideoMaskUI formatLiveVideoMaskUI = new FormatLiveVideoMaskUI(getRipsContext());
        linkToParent(formatLiveVideoMaskUI);
        getRipsContext().bindInternal(formatLiveVideoMaskUI, R.id.jhm, FormatLiveVideoMaskUI.class, FormatLiveVideoMaskLogic.class, C0UU1.class);
        FormatLiveSubtitleUI formatLiveSubtitleUI = new FormatLiveSubtitleUI(getRipsContext());
        linkToParent(formatLiveSubtitleUI);
        getRipsContext().bindInternal(formatLiveSubtitleUI, R.id.jhk, FormatLiveSubtitleUI.class, FormatLiveSubtitleLogic.class, C1E0T.class);
        FormatLiveStatusTagUI formatLiveStatusTagUI = new FormatLiveStatusTagUI(getRipsContext());
        linkToParent(formatLiveStatusTagUI);
        getRipsContext().bindInternal(formatLiveStatusTagUI, R.id.jhh, FormatLiveStatusTagUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveFullscreenMaskUI formatLiveFullscreenMaskUI = new FormatLiveFullscreenMaskUI(getRipsContext());
        linkToParent(formatLiveFullscreenMaskUI);
        getRipsContext().bindInternal(formatLiveFullscreenMaskUI, R.id.jg__res_0x7f0a40f3, FormatLiveFullscreenMaskUI.class, NothingLogic.class, C1708080uRP.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveForegroundUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Subscribe
    public final void onFormatInputHeightChangeEvent(C2277311DyA event) {
        int iLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZIZ;
        View view = this.bottomMaskView;
        if (view != null) {
            iLJ = LayoutParamExtensionsKt.LJ(view);
        } else {
            iLJ = 0;
        }
        if (i <= 0) {
            i = 0;
        }
        if (iLJ == i) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iLJ, i);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 2));
        valueAnimatorOfInt.start();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.topMaskView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3_l_res_0x7f0ac449);
        this.bottomMaskView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._5gx_res_0x7f0ace3b);
        showMask();
        EventBusWrapper.register(this);
    }
}
