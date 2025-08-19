package X;

import Y.ACListenerS262S0000000_23;
import Y.ARunnableS359S0100000_23;
import Y.ARunnableS8S0100100_23;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui.MainPageNearByFragment_ViewBinding;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.Lazy;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0cFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1008660cFJ extends C1B2O {
    public static final /* synthetic */ int s = 0;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f2791m;
    public RelativeLayout n;
    public FrameLayout o;
    public C1012870cM6 p;
    public AnimatorSet q;
    public final C1008680cFL r = new DebounceOnClickListener() { // from class: X.0cFL
        {
            super(500L);
        }

        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
        public final void doClick(View view) {
            C1012870cM6 c1012870cM6 = this.a.p;
            if (c1012870cM6 != null) {
                C0XH9 c0xh9 = c1012870cM6.p;
                if ((c0xh9 instanceof InterfaceC1008690cFM) && !((InterfaceC1008690cFM) c0xh9).isRefreshing()) {
                    Context context = c1012870cM6.getContext();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) SelectNearbyActivity.class));
                    C994330bsC.LJIIIIZZ(c1012870cM6.s);
                }
            }
        }
    };

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/notmaintenance/staggered/feed/ui/MainPageNearByFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MainPageNearByFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        SharkMobHelper.LIZJ("unexpected_reach", "MainPageNearByFragment#onResume", "", null);
    }

    @Override // X.C1B2O
    public final void zV() {
        if (!getUserVisibleHint()) {
            return;
        }
        this.c = System.currentTimeMillis();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.q.cancel();
        }
    }

    @Override // X.C1B2O
    public final void AV() {
        if (this.c != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                if ("nearby".equals(this.d)) {
                    this.d = "homepage_fresh";
                }
                Worker.postWorker(new ARunnableS8S0100100_23(this, jCurrentTimeMillis, 1));
            }
            this.c = -1L;
        }
    }

    public final void BV() {
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        RelativeLayout relativeLayout = this.n;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationY", relativeLayout.getTranslationY(), 0.0f);
        DmtTextView dmtTextView = this.l;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dmtTextView, "alpha", dmtTextView.getAlpha(), 1.0f);
        ImageView imageView = this.f2791m;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", imageView.getAlpha(), 1.0f);
        FrameLayout frameLayout = this.o;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getTranslationY(), 0.0f);
        if (this.q == null) {
            this.q = new AnimatorSet();
        }
        this.q.setDuration(200L);
        this.q.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        this.q.start();
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Subscribe
    public void onNearbyRefreshEndEvent(C1004240c8B c1004240c8B) {
        if (isViewValid()) {
            BV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void setArguments(Bundle bundle) {
        C1012870cM6 c1012870cM6;
        super.setArguments(bundle);
        if (bundle != null && (c1012870cM6 = this.p) != null) {
            c1012870cM6.setArguments(bundle);
        }
    }

    @Subscribe
    public void onTabChanged(C1008700cFN c1008700cFN) {
        C1012870cM6 c1012870cM6;
        if (TextUtils.equals(c1008700cFN.LIZIZ, "NEARBY") && c1008700cFN.LIZJ && (c1012870cM6 = this.p) != null) {
            c1012870cM6.nf(false);
        }
    }

    @Subscribe
    public void onSetCityNameEvent(C1006070cB8 c1006070cB8) {
        NearbyCities.CityBean cityBean;
        if (C01V9.LIZ) {
            this.l.setText(getString(R.string.__res_0x7f11300c));
            return;
        }
        if (!SimpleLocationHelper.isLocationEnabled() && C1006140cBF.LJIIIZ() == null) {
            this.l.setText(getString(R.string.__res_0x7f11300c));
        } else if (c1006070cB8 != null && (cityBean = c1006070cB8.LIZ) != null && !TextUtils.isEmpty(cityBean.nearbyLabelName)) {
            this.l.setText(c1006070cB8.LIZ.nearbyLabelName);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r4 != false) goto L8;
     */
    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r4) {
        /*
            r3 = this;
            super.setUserVisibleHint(r4)
            X.0cM6 r0 = r3.p
            r2 = 0
            if (r0 == 0) goto L1f
            r0.setUserVisibleHint(r4)
            X.0cM6 r1 = r3.p
            boolean r0 = r1 instanceof X.C1012870cM6
            if (r0 == 0) goto L1f
            if (r4 == 0) goto L22
            r1.handlePageResume(r2)
        L16:
            com.ss.android.ugc.aweme.feed.PAGE r0 = com.ss.android.ugc.aweme.feed.PAGE.NEARBY
            com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.LIZLLL(r0)
            super.handlePageResume(r2)
            return
        L1f:
            if (r4 == 0) goto L25
            goto L16
        L22:
            r1.handlePageStop(r2)
        L25:
            super.handlePageStop(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008660cFJ.setUserVisibleHint(boolean):void");
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        NearbyCities.CityBean cityBeanLIZ;
        this.mUnBinder = new MainPageNearByFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        DmtTextView dmtTextView = this.l;
        Lazy lazy = NearbyUtils.LIZ;
        if (SimpleLocationHelper.Companion.isLocationEnabled() && !C01V9.LIZ && (cityBeanLIZ = C1006140cBF.LIZ()) != null && !TextUtils.isEmpty(cityBeanLIZ.nearbyLabelName)) {
            string = cityBeanLIZ.nearbyLabelName;
        } else {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
        }
        dmtTextView.setText(string);
        TimonTransmit.android_view_View_post(this.o, new ARunnableS359S0100000_23(this, 6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS262S0000000_23(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this.r);
        TimonTransmit.android_view_View_post(this.l, new ARunnableS359S0100000_23(this, 7));
        this.f2791m.setVisibility(0);
        C1012870cM6 c1012870cM6 = this.p;
        if (c1012870cM6 != null) {
            c1012870cM6.p.LLFZ(new RecyclerView.OnScrollListener() { // from class: X.0cFK
                public int a = -1;
                public boolean b;
                public int c;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    super.onScrollStateChanged(recyclerView, i);
                    this.a = i;
                    if (!this.d.isViewValid()) {
                        return;
                    }
                    if (i == 1) {
                        this.b = true;
                        return;
                    }
                    int height = this.d.n.getHeight();
                    if (!this.b || this.a != 0 || this.d.n.getTranslationY() >= 0.0f) {
                        return;
                    }
                    int i2 = -height;
                    if (this.d.n.getTranslationY() <= i2) {
                        return;
                    }
                    if (this.d.n.getTranslationY() > (i2 * 1.0d) / 2.0d) {
                        this.d.BV();
                    } else {
                        C1008660cFJ c1008660cFJ = this.d;
                        AnimatorSet animatorSet = c1008660cFJ.q;
                        if (animatorSet != null && animatorSet.isRunning()) {
                            c1008660cFJ.q.cancel();
                            c1008660cFJ.q.removeAllListeners();
                        }
                        int height2 = c1008660cFJ.n.getHeight();
                        RelativeLayout relativeLayout = c1008660cFJ.n;
                        float f = -height2;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationY", relativeLayout.getTranslationY(), f);
                        DmtTextView dmtTextView2 = c1008660cFJ.l;
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dmtTextView2, "alpha", dmtTextView2.getAlpha(), 0.0f);
                        ImageView imageView = c1008660cFJ.f2791m;
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", imageView.getAlpha(), 0.0f);
                        FrameLayout frameLayout = c1008660cFJ.o;
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getTranslationY(), f);
                        if (c1008660cFJ.q == null) {
                            c1008660cFJ.q = new AnimatorSet();
                        }
                        c1008660cFJ.q.setDuration(200L);
                        c1008660cFJ.q.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                        c1008660cFJ.q.start();
                    }
                    this.b = false;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    int i3;
                    AnimatorSet animatorSet;
                    super.onScrolled(recyclerView, i, i2);
                    if (!this.d.isViewValid()) {
                        return;
                    }
                    int height = this.d.n.getHeight();
                    if (i2 != 0 && this.c * i2 > 0 && (((i3 = this.a) == 1 || i3 == 2) && ((animatorSet = this.d.q) == null || !animatorSet.isRunning()))) {
                        float translationY = this.d.n.getTranslationY() - i2;
                        if (translationY > 0.0f) {
                            translationY = 0.0f;
                        }
                        float f = -height;
                        if (translationY < f) {
                            translationY = f;
                        }
                        if (this.d.n.getTranslationY() != translationY) {
                            this.d.o.setTranslationY(translationY);
                            this.d.n.setTranslationY(translationY);
                            float f2 = translationY / height;
                            this.d.l.setAlpha(1.0f - Math.abs(f2));
                            this.d.f2791m.setAlpha(1.0f - Math.abs(f2));
                            if (this.d.n.getTranslationY() == f) {
                                this.d.l.setAlpha(0.0f);
                                this.d.f2791m.setAlpha(0.0f);
                            } else if (this.d.n.getTranslationY() == 0.0f) {
                                this.d.l.setAlpha(1.0f);
                                this.d.f2791m.setAlpha(1.0f);
                            }
                        }
                    }
                    this.c = i2;
                }
            });
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        C1006620cC1.LIZ("dual");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1294, viewGroup, false);
        SharkMobHelper.LIZJ("unexpected_reach", "MainPageNearByFragment#onCreateView", "", null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y0l), new RelativeLayout.LayoutParams(-1, ScreenUtils.getStatusBarHeight()));
        this.d = "homepage_fresh";
        FragmentManager childFragmentManager = getChildFragmentManager();
        Bundle bundle2 = new Bundle(2);
        bundle2.putInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", 7);
        bundle2.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "nearby");
        C1012870cM6 c1012870cM6 = new C1012870cM6();
        c1012870cM6.setArguments(bundle2);
        this.p = c1012870cM6;
        if (getArguments() != null) {
            Bundle arguments = this.p.getArguments();
            if (arguments != null) {
                arguments.putAll(getArguments());
            } else {
                arguments = getArguments();
            }
            this.p.setArguments(arguments);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.i53, this.p);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C1012870cM6 c1012870cM62 = this.p;
        if (c1012870cM62 != null) {
            c1012870cM62.setUserVisibleHint(true);
            C1012870cM6 c1012870cM63 = this.p;
            if (c1012870cM63 instanceof C1012870cM6) {
                c1012870cM63.handlePageResume(false);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
