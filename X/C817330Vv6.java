package X;

import Y.AObserverS249S0100000_19;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Vv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817330Vv6 extends LandscapeFragmentBasePresenter {
    public TextView A;
    public TextView B;
    public TextView C;
    public boolean D;
    public String E;
    public boolean F;
    public Animator G;
    public Animator H;
    public LandscapeFeedItem u;
    public AnonymousClass1457 v;
    public AObserverS249S0100000_19 w;
    public C817310Vv4 x;
    public View y;
    public TextView z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        AnonymousClass1457 anonymousClass1457;
        super.LLJJL();
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null && (anonymousClass1457 = this.v) != null) {
            anonymousClass1457.g = "other";
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            AnonymousClass1457 anonymousClass1457 = this.v;
            if (anonymousClass1457 != null) {
                anonymousClass1457.g = "slide";
            }
            this.F = false;
            this.E = "";
        }
    }

    public final void LLLIL() {
        Aweme aweme;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && !this.F) {
            this.F = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_landscape", ProfileManager.VERSION);
            linkedHashMap.put("bar_text", this.E);
            linkedHashMap.put("bar_content_type", "button");
            C1697090u9g.LJIILJJIL(LLJZ().g1, "interstitial_ad_bar_show", linkedHashMap, aweme, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<C817310Vv4> mutableLiveData;
        super.onUnBind();
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            AObserverS249S0100000_19 aObserverS249S0100000_19 = this.w;
            if (aObserverS249S0100000_19 != null && (anonymousClass1457 = this.v) != null && (mutableLiveData = anonymousClass1457.b) != null) {
                mutableLiveData.removeObserver(aObserverS249S0100000_19);
            }
            this.w = null;
            this.v = null;
            LLLILZ("onUnBind");
            Animator animator = this.H;
            if (animator != null) {
                animator.cancel();
            }
            this.H = null;
            TextView textView = this.C;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            this.u = null;
            this.x = null;
            View view = this.y;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            this.y = null;
            this.z = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = false;
            this.E = "";
            this.F = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C817330Vv6(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.E = "";
    }

    public final void LLLILZ(String str) {
        Animator animator = this.G;
        if (animator != null) {
            animator.cancel();
        }
        this.G = null;
        View view = this.y;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        if (Intrinsics.areEqual(str, "onUnBind")) {
            View view2 = this.y;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
                return;
            }
            return;
        }
        View view3 = this.y;
        if (view3 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(view3);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<C817310Vv4> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            if (landscapeFeedItem.getAweme() == null) {
                return;
            }
            View viewViewNullable = getQuery().find(R.id.n80).viewNullable();
            this.y = viewViewNullable;
            if (viewViewNullable != null) {
                ViewExtensionsKt.makeGone(viewViewNullable);
            }
            View view2 = this.y;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04gv
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC1205804gv.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1205804gv viewOnClickListenerC1205804gv, View view3) {
                        String simpleName;
                        viewOnClickListenerC1205804gv.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1205804gv.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsTipPresenter$initView$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_opresenter_LandscapeMLVideoMidAdsTipPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            this.z = (TextView) getQuery().find(R.id.n8w).viewNullable();
            this.A = (TextView) getQuery().find(R.id.n8z).viewNullable();
            this.B = (TextView) getQuery().find(R.id.n8u).viewNullable();
            this.C = (TextView) getQuery().find(R.id.n8x).viewNullable();
            AnonymousClass1457 anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(getFragment()).get(AnonymousClass1457.class);
            this.v = anonymousClass1457;
            if (this.w == null) {
                this.w = new AObserverS249S0100000_19(this, 37);
            }
            AObserverS249S0100000_19 aObserverS249S0100000_19 = this.w;
            if (aObserverS249S0100000_19 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.b) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS249S0100000_19);
            }
        }
    }

    public final void LLLIILIL(final boolean z, long j, InterpolatorC1218690hi4 interpolatorC1218690hi4) {
        float f;
        final View view = this.y;
        if (view == null) {
            return;
        }
        LLLILZ("doAnimation");
        float[] fArr = new float[2];
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03e3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (!z) {
                    ViewExtensionsKt.makeGone(view);
                }
            }
        });
        this.G = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }
}
