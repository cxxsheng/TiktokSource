package X;

import Y.AObserverS243S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.MainTitleMeasureOnceOpt;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerFactory;
import com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl.TopTabContainerFactoryDefaultImpl;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BW8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BW8 extends MeasureOnceRelativeLayout2 {

    /* renamed from: t, reason: collision with root package name */
    public boolean f4609t;
    public C1BWA u;
    public final InterfaceC2210131BVg v;
    public final C1BNN w;

    public final InterfaceC2210131BVg getTopTabContainer() {
        return this.v;
    }

    @Override // X.C2234511CRa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.u != null) {
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            C1BWA c1bwa = this.u;
            Intrinsics.checkNotNull(c1bwa);
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.unregisterOnInnerPushStateChangeListener(c1bwa);
        }
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C0M1D.LIZ((FragmentActivity) context).Wh(this.w);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ITopTabAbility topTabAbility;
        super.onAttachedToWindow();
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.1BW9
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v3, types: [X.1BWA] */
            @Override // java.lang.Runnable
            public final void run() {
                C1BW8 c1bw8 = this.a;
                c1bw8.getClass();
                IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
                if (c1bw8.u == null) {
                    c1bw8.u = new OnInnerPushStateChangeListener() { // from class: X.1BWA
                        @Override // com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener
                        public final void onInnerPushDismiss() {
                        }

                        @Override // com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener
                        public final void onInnerPushShow() {
                            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                            if (topTabAbility2 != null) {
                                topTabAbility2.getBubbleManager().LIZ();
                            }
                        }
                    };
                }
                C1BWA c1bwa = c1bw8.u;
                Intrinsics.checkNotNull(c1bwa);
                iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerOnInnerPushStateChangeListener(c1bwa);
            }
        });
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            C0M1D.LIZ(fragmentActivity).x7(this.w);
            if (!this.f4609t && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity).ql1(fragmentActivity, new AObserverS243S0100000_13(topTabAbility, 5));
                this.f4609t = true;
            }
        }
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.MainTabStripNew", "com_ss_android_ugc_aweme_homepage_tab_ui_MainTabStripNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1BNN] */
    public C1BW8(Context context) throws Resources.NotFoundException {
        ITopTabContainerFactory iTopTabContainerFactoryLIZ;
        super(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = new InterfaceC2209471BSs() { // from class: X.1BNN
            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null) {
                    return;
                }
                if (Intrinsics.areEqual(str2, "HOME")) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        if (C1BTA.LIZIZ.LJJIIJ(topTabAbility2.currentShowTab())) {
                            topTabAbility2.onExitMob(topTabAbility2.currentShowTab(), new LinkedHashMap(), "click_bottom_tab");
                            return;
                        } else {
                            topTabAbility2.onLeave(topTabAbility2.currentShowTab(), new Bundle(), "click_bottom_tab");
                            return;
                        }
                    }
                    return;
                }
                if (bundle == null || !bundle.getBoolean("from_back")) {
                    return;
                }
                if (C1BTA.LIZIZ.LJJIIJ(topTabAbility.currentShowTab())) {
                    topTabAbility.onEnterMob(topTabAbility.currentShowTab(), new LinkedHashMap(), "back_press");
                } else {
                    topTabAbility.onEnter(topTabAbility.currentShowTab(), new Bundle(), "back_press");
                }
            }
        };
        setEnableOptimize(((Boolean) MainTitleMeasureOnceOpt.LIZ.getValue()).booleanValue());
        C2234501CQz.LIZJ(context, R.layout.__res_0x7f0d1573, this);
        if (C1FJ4.LIZ.W3()) {
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kv5).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            C20517715Ae.LIZ.getClass();
            marginLayoutParams.leftMargin = C20517715Ae.LIZ();
            marginLayoutParams.rightMargin = C20517715Ae.LIZIZ();
            marginLayoutParams.setMarginStart(C20517715Ae.LIZ());
            marginLayoutParams.setMarginEnd(C20517715Ae.LIZIZ());
        }
        setId(R.id.ko_);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.homepage.tab.ui.MainTabStripNew.<init>()");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id._4sc_res_0x7f0ac78d);
        if (viewStub != null) {
            viewStub.inflate();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4st_res_0x7f0ac79f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0htz
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (view != null && outline != null) {
                    HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LIZLLL();
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C085A.LIZ(0.5f));
                }
            }
        });
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITopTabContainerFactory.class, false);
        if (serviceFromMap != null) {
            iTopTabContainerFactoryLIZ = (ITopTabContainerFactory) serviceFromMap;
        } else {
            iTopTabContainerFactoryLIZ = TopTabContainerFactoryDefaultImpl.LIZ();
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        C2208461BOv.LIZIZ().LJIIIIZZ();
        C2210071BVa c2210071BVaCreate = iTopTabContainerFactoryLIZ.create();
        this.v = c2210071BVaCreate;
        Intrinsics.checkNotNull(c2210071BVaCreate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wd0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        c2210071BVaCreate.LJIILL(this, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }
}
