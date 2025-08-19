package X;

import Y.ACListenerS60S0100000_23;
import Y.AObjectS161S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightAnimTimeAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0cGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009400cGV implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public final LinearLayout LIZIZ;
    public boolean LIZJ;
    public final AnimatorSet LIZLLL;
    public final AObjectS161S0100000_23 LJ;

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
        Fragment fragment;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        EventBusWrapper.unregister(this);
        if (HotspotMemoryLeakFixAb.LIZ()) {
            ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
            WeakReference<C1009330cGO> weakReference = this.LIZ;
            String eventType = null;
            if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
                fragment = c1009330cGO2.getFragment();
            } else {
                fragment = null;
            }
            WeakReference<C1009330cGO> weakReference2 = this.LIZ;
            if (weakReference2 != null && (c1009330cGO = weakReference2.get()) != null) {
                eventType = c1009330cGO.getEventType();
            }
            iCleanModeExecutorLJJIIJ.removeHolderCleanObserver(fragment, eventType, this.LJ);
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        ViewGroup.LayoutParams layoutParams;
        Fragment fragment;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout = this.LIZIZ;
        String eventType = null;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin += UnitUtils.dp2px(59.0d) + ScreenUtils.getStatusBarHeight();
            LinearLayout linearLayout2 = this.LIZIZ;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
            }
        }
        LinearLayout linearLayout3 = this.LIZIZ;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS60S0100000_23(this, 6));
        }
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            fragment = c1009330cGO2.getFragment();
        } else {
            fragment = null;
        }
        WeakReference<C1009330cGO> weakReference2 = this.LIZ;
        if (weakReference2 != null && (c1009330cGO = weakReference2.get()) != null) {
            eventType = c1009330cGO.getEventType();
        }
        iCleanModeExecutorLJJIIJ.observeHolderClean(fragment, eventType, this.LJ);
        EventBusWrapper.register(this);
    }

    public C1009400cGV(WeakReference<C1009330cGO> weakReference) {
        String strCR;
        View viewLLLZLZ;
        TextView textView;
        KeyEvent.Callback callbackLLLZLZ;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        C1009330cGO c1009330cGO3;
        FullFeedExtensionsFactory fullFeedExtensionsFactory;
        SkyViewProvider skyViewProviderLJIJ;
        this.LIZ = weakReference;
        if (weakReference != null && (c1009330cGO3 = weakReference.get()) != null && (fullFeedExtensionsFactory = c1009330cGO3.b2) != null && (skyViewProviderLJIJ = fullFeedExtensionsFactory.LJIJ()) != null) {
            strCR = skyViewProviderLJIJ.CR();
        } else {
            strCR = null;
        }
        this.LIZLLL = new AnimatorSet();
        this.LJ = new AObjectS161S0100000_23(this, 86);
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            viewLLLZLZ = c1009330cGO2.LLLZLZ(R.id._2tl_res_0x7f0abb22);
        } else {
            viewLLLZLZ = null;
        }
        if (viewLLLZLZ instanceof TextView) {
            textView = (TextView) viewLLLZLZ;
        } else {
            textView = null;
        }
        if (strCR != null && textView != null) {
            textView.setText(strCR);
        }
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            callbackLLLZLZ = c1009330cGO.LLLZLZ(R.id.cln);
        } else {
            callbackLLLZLZ = null;
        }
        this.LIZIZ = callbackLLLZLZ instanceof LinearLayout ? (LinearLayout) callbackLLLZLZ : null;
    }

    @Subscribe
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        C1009330cGO c1009330cGO;
        Fragment fragment;
        FragmentActivity activity;
        String eventType;
        C1009330cGO c1009330cGO2;
        Intrinsics.checkNotNullParameter(event, "event");
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null && (activity = fragment.getActivity()) != null && event.LJ == activity.hashCode() && this.LIZJ) {
            if (event.LIZ) {
                LJ(false, true);
                return;
            }
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            WeakReference<C1009330cGO> weakReference2 = this.LIZ;
            if (weakReference2 != null && (c1009330cGO2 = weakReference2.get()) != null) {
                eventType = c1009330cGO2.getEventType();
            } else {
                eventType = null;
            }
            if (!feedPinchService.isPinchStableView(activity, eventType)) {
                LJFF(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r7) {
        /*
            r6 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightEnterShow.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 1
            r4 = 0
            if (r0 != 0) goto L15
            boolean r0 = X.C1B1Y.LIZJ
            if (r0 != 0) goto L15
            return
        L15:
            android.widget.LinearLayout r0 = r6.LIZIZ
            if (r0 == 0) goto L20
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L20
            return
        L20:
            android.animation.AnimatorSet r0 = r6.LIZLLL
            r0.cancel()
            android.animation.AnimatorSet r0 = r6.LIZLLL
            r0.removeAllListeners()
            if (r7 == 0) goto L84
            android.widget.LinearLayout r2 = r6.LIZIZ
            r0 = 2
            float[] r1 = new float[r0]
            r1 = {x0098: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r2, r0, r1)
            android.animation.AnimatorSet r2 = r6.LIZLLL
            long r0 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightAnimTimeAB.LIZ()
            r2.setDuration(r0)
            android.animation.AnimatorSet r1 = r6.LIZLLL
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            r1.setInterpolator(r0)
            android.animation.AnimatorSet r1 = r6.LIZLLL
            X.0cGX r0 = new X.0cGX
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r1, r0)
            android.animation.AnimatorSet r1 = r6.LIZLLL
            android.animation.Animator[] r0 = new android.animation.Animator[r5]
            r0[r4] = r3
            r1.playTogether(r0)
            android.animation.AnimatorSet r0 = r6.LIZLLL
            r0.start()
        L65:
            java.lang.ref.WeakReference<X.0cGO> r0 = r6.LIZ
            if (r0 == 0) goto L82
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r0 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r0
            if (r0 == 0) goto L82
            r0.getFeedContext()
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolderP()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L7e:
            X.C1009390cGU.LIZIZ(r0)
            return
        L82:
            r0 = 0
            goto L7e
        L84:
            android.widget.LinearLayout r1 = r6.LIZIZ
            if (r1 == 0) goto L65
            r1.setVisibility(r4)
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            r1.setScaleX(r0)
            r1.setScaleY(r0)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1009400cGV.LJFF(boolean):void");
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) {
        LJFF(z);
        this.LIZJ = true;
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) {
        LJ(z, false);
        this.LIZJ = false;
    }

    public final void LJ(boolean z, boolean z2) {
        LinearLayout linearLayout = this.LIZIZ;
        if (linearLayout != null && linearLayout.getVisibility() == 8) {
            return;
        }
        this.LIZLLL.cancel();
        this.LIZLLL.removeAllListeners();
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 1.0f, 0.0f);
            this.LIZLLL.setDuration(HotSpotSkyLightAnimTimeAB.LIZ());
            this.LIZLLL.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LIZLLL, new AnimatorListenerAdapter() { // from class: X.0cGW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LinearLayout linearLayout2 = this.a.LIZIZ;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                }
            });
            this.LIZLLL.playTogether(objectAnimatorOfFloat);
            this.LIZLLL.start();
        } else {
            LinearLayout linearLayout2 = this.LIZIZ;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        if (!z2) {
            C1B1Y.LIZJ = false;
        }
    }
}
