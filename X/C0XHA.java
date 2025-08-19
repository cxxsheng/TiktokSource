package X;

import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarBannerAutoPlayInternal;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarBannerRestartAutoPlayInternal;
import com.ss.android.ugc.aweme.sidebar.templateui.banner.SideBarInfiniteBanner;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0XHA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XHA extends FrameLayout implements InterfaceC850780XIz {
    public static String g = "";
    public final int a;
    public float b;
    public float c;
    public final SideBarInfiniteBanner d;
    public final List<String> e;
    public C0XHC f;

    @Override // X.InterfaceC850780XIz
    public final void LIZJ() {
        this.d.LIZJ();
    }

    @Override // X.InterfaceC850780XIz
    public final void LJ() {
        this.d.LJ();
    }

    @Override // X.InterfaceC850780XIz
    public int getCount() {
        return this.d.getCount();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC829820Wa9 homeSideBarAbility;
        super.onDetachedFromWindow();
        C0XHC c0xhc = this.f;
        if (c0xhc != null && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
            homeSideBarAbility.LJJJJZ(c0xhc);
        }
        this.f = null;
    }

    @Override // X.InterfaceC850780XIz
    public final void setCurrentItem(int i) {
        this.d.setCurrentItem(i);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.ban.sid8", "com_ss_android_ugc_aweme_sidebar_templateui_banner_SideBarLynxBannerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XHA(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SideBarInfiniteBanner sideBarInfiniteBanner = new SideBarInfiniteBanner(context2, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(sideBarInfiniteBanner, new FrameLayout.LayoutParams(-1, -1));
        sideBarInfiniteBanner.setRadius(DuxUnitExtensionKt.dp2px(12.0f));
        this.d = sideBarInfiniteBanner;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getAction() == 0) {
            this.b = e.getX();
            this.c = e.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (e.getAction() == 2) {
            float x = e.getX() - this.b;
            float y = e.getY() - this.c;
            float fAbs = Math.abs(x) * 0.5f;
            float fAbs2 = Math.abs(y) * 1.0f;
            float f = this.a;
            if (fAbs > f || fAbs2 > f) {
                if (fAbs2 > fAbs) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(e));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.si.tem2.ban.sid8", "com_ss_android_ugc_aweme_sidebar_templateui_banner_SideBarLynxBannerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC850780XIz
    public final void LJFF(C0XHH removeComponent, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(removeComponent, "removeComponent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.d.getCount() > 1) {
            this.d.LJFF(removeComponent, callback);
            int iLJIJI = removeComponent.LJIJI();
            if (iLJIJI < ((ArrayList) this.e).size() && iLJIJI >= 0) {
                ((ArrayList) this.e).remove(iLJIJI);
            }
            if (this.d.r) {
                ViewExtensionsKt.LJIIIZ(this);
            }
            callback.invoke();
            return;
        }
        int height = getHeight();
        final ALambdaS545S0200000_20 aLambdaS545S0200000_20 = new ALambdaS545S0200000_20((Function0) callback, (Function0<Unit>) this, (C0XHA) 98);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        if (valueAnimatorOfFloat == null) {
            return;
        }
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC849690XEu(0.65f, 0.0f, 0.35f, 1.0f));
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(height, this, 26));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04YR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                aLambdaS545S0200000_20.invoke();
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0LzN, X.0XHC] */
    public final void LIZ(int i, C849850XFk module, LiteComponentManager<BaseSideBarCellComponent> componentManager, C0XGF c0xgf) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        ArrayList arrayList = new ArrayList();
        final Ref.IntRef intRef = new Ref.IntRef();
        boolean zLJFF = module.LJFF();
        List<C0XHP> listLIZJ = module.LIZJ();
        if (listLIZJ != null) {
            int i2 = 0;
            for (C0XHP c0xhp : listLIZJ) {
                String strLIZIZ = c0xhp.LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) componentManager.LIZIZ(strLIZIZ);
                Bundle bundle = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle, "container_width", Integer.valueOf(i));
                FragmentBundleDataDelegateKt.put(bundle, "container_corner", 12);
                FragmentBundleDataDelegateKt.put(bundle, "module_ui_type", module.LJIIIZ());
                if (baseSideBarCellComponent != 0 && (baseSideBarCellComponent instanceof C0XHH)) {
                    FragmentBundleDataDelegateKt.put(bundle, "card_position", Integer.valueOf(i2));
                    try {
                        View viewLJJIJIIJI = baseSideBarCellComponent.LJJIJIIJI(bundle, this);
                        if (viewLJJIJIIJI != null) {
                            if (Intrinsics.areEqual(g, c0xhp.LIZIZ())) {
                                intRef.element = i2;
                                g = "";
                            }
                            C0XHH c0xhh = (C0XHH) baseSideBarCellComponent;
                            arrayList.add(new C547770LTo(c0xhh, i2, false, zLJFF));
                            List<String> list = this.e;
                            String strLIZIZ2 = c0xhp.LIZIZ();
                            if (strLIZIZ2 != null) {
                                str = strLIZIZ2;
                            }
                            ((ArrayList) list).add(str);
                            c0xhh.LJFF(this, i2);
                            i2++;
                            C849830XFi.LJ(baseSideBarCellComponent, viewLJJIJIIJI, module, c0xgf);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.ban.sid8", "inbancon", "java/lang/Exception", ProfileManager.VERSION);
                        C1BQX c1bqx = C1BQX.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(module.LJIIIZ());
                        sb.append(" build view failed. businessId:");
                        sb.append(c0xhp.LIZIZ());
                        c1bqx.LIZIZ("SideBarLynxBannerContainer", StringBuilderCache.release(sb), e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SideBarLynxBannerContainer_");
                        sb2.append(c0xhp.LIZIZ());
                        Ensure.ensureNotReachHereWithLogType("HomeSideBar", e, StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return;
        }
        addView(this.d);
        this.d.setAutoPlayInternal(SideBarBannerAutoPlayInternal.LIZIZ * 1000);
        this.d.setAutoPlayInternalAfterUserTouch(SideBarBannerRestartAutoPlayInternal.LIZIZ * 1000);
        SideBarInfiniteBanner sideBarInfiniteBanner = this.d;
        C551090Lce factory = C547760LTn.i;
        sideBarInfiniteBanner.getClass();
        Intrinsics.checkNotNullParameter(factory, "factory");
        C551070Lcc adapter = sideBarInfiniteBanner.getAdapter();
        adapter.getClass();
        adapter.b.put("common_lynx", factory);
        ((ArrayList) adapter.c).add(factory);
        this.d.initViewPager2();
        this.d.setStartPosition(intRef.element);
        this.d.setData(arrayList);
        if (arrayList.size() > 1) {
            this.d.setIndicator(arrayList.size());
        }
        this.d.setOnPageChangeListener(new ViewPager2.OnPageChangeCallback(intRef, this) { // from class: X.0XHB
            public int a;
            public final /* synthetic */ C0XHA b;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i3) {
                InterfaceC829820Wa9 homeSideBarAbility;
                super.onPageSelected(i3);
                if (this.a < ((ArrayList) this.b.e).size() && this.a >= 0 && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
                    homeSideBarAbility.LJJLIIIIJ((String) ((ArrayList) this.b.e).get(this.a));
                }
                this.a = i3;
            }

            {
                this.b = this;
                this.a = intRef.element;
            }
        });
        ?? r1 = new InterfaceC565180LzN() { // from class: X.0XHC
            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
            }

            @Override // X.InterfaceC565180LzN
            public final void onClose() {
                this.a.d.setCurrentItem(0);
                SideBarInfiniteBanner sideBarInfiniteBanner2 = this.a.d;
                if (sideBarInfiniteBanner2.getFakeItemCount() > 1) {
                    View viewLJIIJ = sideBarInfiniteBanner2.LJIIJ(1);
                    if (viewLJIIJ != null) {
                        viewLJIIJ.setTranslationX(0.0f);
                    }
                    sideBarInfiniteBanner2.D = false;
                    View viewLJIIJ2 = sideBarInfiniteBanner2.LJIIJ(sideBarInfiniteBanner2.getFakeItemCount() - 2);
                    if (viewLJIIJ2 != null) {
                        viewLJIIJ2.setTranslationX(0.0f);
                    }
                    sideBarInfiniteBanner2.E = false;
                }
            }
        };
        this.f = r1;
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != 0) {
            homeSideBarAbility.LJLJJLL(r1);
        }
    }
}
