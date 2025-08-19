package X;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.view.NearbyFeedStyleAnimSwitch;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleSwitch;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* renamed from: X.0bmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990600bmB extends FrameLayout {
    public String A;
    public final InterfaceC973680bKt a;
    public final View b;
    public final InterfaceC990770bmS c;
    public final ViewGroup d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final NearbyFeedStyleSwitch j;
    public final FrameLayout k;
    public final NearbyFeedStyleAnimSwitch l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f2769m;
    public final NearbyFeedStyleAnimSwitch n;
    public final View o;
    public Animator p;
    public Animator q;
    public DuxPopover r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public Job f2770t;
    public Animator u;
    public final CoroutineScope v;
    public Function0<Unit> w;
    public boolean x;
    public boolean y;
    public String z;

    public final String getC2Title() {
        return this.A;
    }

    public final NearbyFeedStyleAnimSwitch getFillAnimSwitch() {
        return this.n;
    }

    public final NearbyFeedStyleSwitch getFlSwitch() {
        return this.j;
    }

    public final NearbyFeedStyleAnimSwitch getFloatAnimSwitch() {
        return this.l;
    }

    public final String getFullTitle() {
        return this.z;
    }

    public final Function0<Unit> getOnSwitchAnimConfirmClick() {
        return this.w;
    }

    public final FrameLayout getSearchContainer() {
        return this.e;
    }

    public final boolean getShowSwitchBtn() {
        return this.x;
    }

    public final FrameLayout getTopResourceContainer() {
        return this.f;
    }

    public final void setActivityEnabled(boolean z) {
        this.y = z;
    }

    public final void setOnSwitchAnimConfirmClick(Function0<Unit> function0) {
        this.w = function0;
    }

    public final void setShowSwitchBtn(boolean z) {
        int i;
        this.x = z;
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
        }
    }

    public final void setC2Title(String str) {
        this.A = str;
        NearbyFeedStyleAnimSwitch nearbyFeedStyleAnimSwitch = this.l;
        if (nearbyFeedStyleAnimSwitch != null) {
            nearbyFeedStyleAnimSwitch.setC2Title(str);
        }
        NearbyFeedStyleAnimSwitch nearbyFeedStyleAnimSwitch2 = this.n;
        if (nearbyFeedStyleAnimSwitch2 != null) {
            nearbyFeedStyleAnimSwitch2.setC2Title(str);
        }
    }

    public final void setFullTitle(String str) {
        this.z = str;
        NearbyFeedStyleAnimSwitch nearbyFeedStyleAnimSwitch = this.l;
        if (nearbyFeedStyleAnimSwitch != null) {
            nearbyFeedStyleAnimSwitch.setFullTitle(str);
        }
        NearbyFeedStyleAnimSwitch nearbyFeedStyleAnimSwitch2 = this.n;
        if (nearbyFeedStyleAnimSwitch2 != null) {
            nearbyFeedStyleAnimSwitch2.setFullTitle(str);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.sea.v.NearbyC2FixedContainer", "com_bytedance_locallife_aweme_groupon_bizmodule_search_view_NearbyC2FixedContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C990600bmB(Context context, InterfaceC973680bKt c2Context, View searchView, C987360bgx c987360bgx, C987380bgz c987380bgz) throws Throwable {
        ViewGroup viewGroup;
        NearbyFeedStyleAnimSwitch nearbyFeedStyleAnimSwitch;
        FrameLayout frameLayout;
        NearbyFeedStyleAnimSwitch nearbyFeedStyleAnimSwitch2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(searchView, "searchView");
        this.a = c2Context;
        this.b = searchView;
        this.c = c987360bgx;
        if (GrouponRefreshRefactorExp.LIZ()) {
            View viewLIZ = C1003890c7c.LIZ(R.layout.__res_0x7f0d2687, this);
            addView(viewLIZ);
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZ;
        } else {
            C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
            if (NearbyC2MultiTabOptExperiment.LJ(c2Context.getPageType())) {
                View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d2687, context, "homepage_groupon");
                if (viewLJIIIZ != null) {
                    addView(viewLJIIIZ);
                } else {
                    viewLJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2687, this, true);
                }
                Intrinsics.checkNotNull(viewLJIIIZ, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup = (ViewGroup) viewLJIIIZ;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2687, this, true);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        this.d = viewGroup;
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pmw);
        this.e = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i8t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout flLeftContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i24);
        this.g = flLeftContainer;
        FrameLayout frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i2w);
        this.h = frameLayout3;
        FrameLayout frameLayout4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i2x);
        this.i = frameLayout4;
        this.j = (NearbyFeedStyleSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i2u);
        C983940bbR c983940bbR2 = NearbyC2MultiTabOptExperiment.LIZ;
        if (!NearbyC2MultiTabOptExperiment.LIZ(c2Context.getPageType())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2686, frameLayout4, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2685, frameLayout3, true);
        }
        FrameLayout frameLayout5 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i2t);
        this.k = frameLayout5;
        if (frameLayout5 != null) {
            nearbyFeedStyleAnimSwitch = (NearbyFeedStyleAnimSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.jm3);
        } else {
            nearbyFeedStyleAnimSwitch = null;
        }
        this.l = nearbyFeedStyleAnimSwitch;
        if (frameLayout3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.i2t);
        } else {
            frameLayout = null;
        }
        this.f2769m = frameLayout;
        if (frameLayout != null) {
            nearbyFeedStyleAnimSwitch2 = (NearbyFeedStyleAnimSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.jm3);
        } else {
            nearbyFeedStyleAnimSwitch2 = null;
        }
        this.n = nearbyFeedStyleAnimSwitch2;
        this.o = frameLayout != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._39h_res_0x7f0ac3f4) : null;
        this.v = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        if (nearbyFeedStyleAnimSwitch != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(nearbyFeedStyleAnimSwitch, new View.OnClickListener() { // from class: X.04fT
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1196804fT.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1196804fT viewOnClickListenerC1196804fT, View view) {
                    String simpleName;
                    viewOnClickListenerC1196804fT.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1196804fT.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.sea.v.NearbyC2FixedContainer$2", "com_bytedance_locallife_aweme_groupon_bizmodule_search_view_NearbyC2FixedContainer$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (nearbyFeedStyleAnimSwitch2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(nearbyFeedStyleAnimSwitch2, new View.OnClickListener() { // from class: X.04fU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1196904fU.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1196904fU viewOnClickListenerC1196904fU, View view) {
                    String simpleName;
                    viewOnClickListenerC1196904fU.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1196904fU.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.sea.v.NearbyC2FixedContainer$3", "com_bytedance_locallife_aweme_groupon_bizmodule_search_view_NearbyC2FixedContainer$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (c987380bgz != null) {
            Intrinsics.checkNotNullExpressionValue(flLeftContainer, "flLeftContainer");
            c987380bgz.Yk1(flLeftContainer);
        }
        if (C081300Ca.LIZ && searchView.getParent() != null) {
            return;
        }
        frameLayout2.addView(searchView, new FrameLayout.LayoutParams(-1, -2));
    }
}
