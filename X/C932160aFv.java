package X;

import X.C933160aHX;
import Y.AObserverS252S0100000_22;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$2;
import com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$4;
import com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$6;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* renamed from: X.0aFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932160aFv extends AbstractC933230aHe {
    public final InterfaceC931920aFX c;
    public final String d;
    public boolean e;
    public final List<C0APH> f;
    public int g;
    public int h;
    public ViewStub i;
    public View j;
    public LiveChannelMultiTabView k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final ValueAnimator f2732m;
    public final RunnableC932170aFw n;

    public final void LJIJ() {
        MutableLiveData<Boolean> mutableLiveData;
        UIUtils.setViewVisibility(this.j, 8);
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null) {
            Boolean value = mutableLiveData.getValue();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(value, bool)) {
                mutableLiveData.setValue(bool);
            }
        }
    }

    public final void LJIJI() {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LJIJJ(false);
            this.b.postDelayed(this.n, this.l);
            C932530aGW.LIZIZ(this.d, "resetDismissTask");
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onResume() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (C932210aG0.LIZLLL() && (liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            this.b.postDelayed(this.n, this.l);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (C932210aG0.LIZLLL() && (liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LJIJJ(false);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LJIJJ(false);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            this.b.postDelayed(this.n, this.l);
            LiveChannelMultiTabView liveChannelMultiTabView = this.k;
            if (liveChannelMultiTabView != null) {
                liveChannelMultiTabView.LIZLLL();
            }
        }
    }

    public final void LJIJJ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            QmiHandler.removeCallbacks2(this.b, this.n);
            ValueAnimator valueAnimator = this.f2732m;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            if (z) {
                LJIJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0aFw] */
    public C932160aFv(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "FullScreenTopToolBarComponent";
        this.f = new ArrayList();
        this.g = Integer.MIN_VALUE;
        this.h = Integer.MIN_VALUE;
        this.l = LiveTabV2RevisitOperateFrequencySetting.LIZ().LJII() * 1000;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(320L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.65f, 0.0f, 0.35f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, BuildConfig.VERSION_CODE));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0aFx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIJ();
                C932530aGW.LIZIZ(this.a.d, "onAnimationEnd");
            }
        });
        this.f2732m = valueAnimatorOfFloat;
        this.n = new Runnable() { // from class: X.0aFw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C932530aGW.LIZIZ(this.a.d, "delayDismissTask execute");
                C932160aFv c932160aFv = this.a;
                if (!c932160aFv.f2732m.isRunning()) {
                    c932160aFv.f2732m.start();
                }
            }
        };
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<Long> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Long> mutableLiveData4;
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01s_res_0x7f0aafd8);
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LJIILJJIL);
                }
            }, new FullScreenTopToolBarComponent$observeData$2(this, null));
        }
        C933440aHz c933440aHzLIZJ2 = LIZJ();
        if (c933440aHzLIZJ2 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIIZ;
                }
            }, new FullScreenTopToolBarComponent$observeData$4(this, null));
        }
        C933440aHz c933440aHzLIZJ3 = LIZJ();
        if (c933440aHzLIZJ3 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ3, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FullScreenTopToolBarComponent$observeData$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJFF;
                }
            }, new FullScreenTopToolBarComponent$observeData$6(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL.g) != null) {
            mutableLiveData4.observe(LJ(), new AObserverS252S0100000_22(this, 22));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL2.e) != null) {
            mutableLiveData3.observe(LJ(), new AObserverS252S0100000_22(this, 23));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL3.p) != null) {
            mutableLiveData2.observe(LJ(), new AObserverS252S0100000_22(this, 24));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL4.i) != null) {
            mutableLiveData.observe(LJ(), new AObserverS252S0100000_22(this, 21));
        }
    }
}
