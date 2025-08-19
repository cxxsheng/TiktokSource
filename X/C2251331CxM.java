package X;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.search.SettingSearchHighlightDelayExp;
import com.ss.android.ugc.aweme.setting.search.ui.BackgroundAlphaLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1CxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251331CxM {
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("SettingSearchManager", msg);
    }

    public static void LIZLLL(View view, Function1 onClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(onClick, (Function1<? super View, Unit>) view, (View) 96);
        final long j = 500;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(j, aLambdaS529S0200000_4) { // from class: X.04l1
            public final long a;
            public final Function0<Unit> b;
            public long c;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1231204l1.class.getName());
                    LIZ(this, view2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS529S0200000_4, "callback");
                this.a = j;
                this.b = aLambdaS529S0200000_4;
            }

            public static void LIZ(ViewOnClickListenerC1231204l1 viewOnClickListenerC1231204l1, View view2) {
                String simpleName;
                viewOnClickListenerC1231204l1.getClass();
                if (view2 != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(jCurrentTimeMillis - viewOnClickListenerC1231204l1.c) > viewOnClickListenerC1231204l1.a) {
                        viewOnClickListenerC1231204l1.c = jCurrentTimeMillis;
                        viewOnClickListenerC1231204l1.b.invoke();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1231204l1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.sea.DebounceClickListener", "com_ss_android_ugc_aweme_setting_search_DebounceClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static final C1007470cDO LIZ(C1007470cDO c1007470cDO, String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            c1007470cDO.getClass();
            c1007470cDO.LJFF(str, str2);
            Intrinsics.checkNotNull(c1007470cDO);
        }
        return c1007470cDO;
    }

    public static final void LJ(IComponent iComponent, ViewGroup viewGroup, Intent intent) {
        String stringExtra;
        RelativeLayout relativeLayout;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollAndHighlightItemView intent: ");
        sb.append(intent);
        LIZIZ(StringBuilderCache.release(sb));
        if (viewGroup == null || intent == null || (stringExtra = intent.getStringExtra("search_highlight_id")) == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scrollAndHighlightItemView search_highlight_id: ");
        sb2.append(stringExtra);
        LIZIZ(StringBuilderCache.release(sb2));
        View viewFindViewWithTag = viewGroup.findViewWithTag(stringExtra);
        if ((viewFindViewWithTag instanceof RelativeLayout) && (relativeLayout = (RelativeLayout) viewFindViewWithTag) != null) {
            LJFF(iComponent, viewGroup, relativeLayout, true, stringExtra, true);
        }
    }

    public static final void LIZJ(String str, String str2, String str3, String str4, String str5) {
        C1007470cDO c1007470cDO = new C1007470cDO();
        if (str == null) {
            str = "";
        }
        LIZ(c1007470cDO, "action_type", str);
        if (str2 == null) {
            str2 = "";
        }
        LIZ(c1007470cDO, "search_query", str2);
        if (str3 == null) {
            str3 = "";
        }
        LIZ(c1007470cDO, "search_results", str3);
        LIZ(c1007470cDO, "click_results", str4);
        LIZ(c1007470cDO, "click_index", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_in_setting", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.setting.search.SettingSearchManagerKt", "com.ss.android.ugc.aweme.setting.search.SettingSearchManagerKt", "mobSearchInSetting", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJFF(final IComponent iComponent, final ViewGroup viewGroup, final RelativeLayout relativeLayout, final boolean z, final String str, boolean z2) {
        if (relativeLayout == null || viewGroup == null) {
            return;
        }
        long jIntValue = ((Number) SettingSearchHighlightDelayExp.LIZ.getValue()).intValue();
        TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.1CxN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (relativeLayout.getVisibility() == 8) {
                    if (z) {
                        Context context = relativeLayout.getContext();
                        if (context != null) {
                            DuxToast.showToast(context, R.string.__res_0x7f117ef4, (Drawable) null);
                        }
                        String str2 = str;
                        if (str2 != null) {
                            C2251331CxM.LIZIZ(str2.concat(" 不可见"));
                            C1007470cDO c1007470cDO = new C1007470cDO();
                            C2251331CxM.LIZ(c1007470cDO, "setting_id", str2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("find_invisible_item", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.setting.search.SettingSearchManagerKt", "com.ss.android.ugc.aweme.setting.search.SettingSearchManagerKt", "mobSearchInvisibleItem", "(Ljava/lang/String;)V", ProfileManager.VERSION);
                            return;
                        }
                        return;
                    }
                    return;
                }
                View view = relativeLayout;
                int top = 0;
                if (view != null) {
                    do {
                        top += view.getTop();
                        Object parent = view.getParent();
                        if (!(parent instanceof View)) {
                            break;
                        } else {
                            view = (View) parent;
                        }
                    } while (view != null);
                }
                IComponent iComponent2 = iComponent;
                if (iComponent2 != null && !iComponent2.isViewValid()) {
                    return;
                }
                double d = top;
                if (d < ScreenUtils.getScreenHeight() * 0.5d) {
                    return;
                }
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewGroup, "scrollY", (int) (d - (ScreenUtils.getScreenHeight() * 0.5d)));
                objectAnimatorOfInt.setDuration(220L);
                objectAnimatorOfInt.start();
            }
        }, jIntValue);
        if (!z2) {
            return;
        }
        if (!(relativeLayout instanceof CommonItemView) && !(relativeLayout instanceof BackgroundAlphaLayout) && !(relativeLayout instanceof C041Q)) {
            LIZIZ("该选项不是 CommonItemView 或 BackgroundAlphaLayout,无法高亮");
            return;
        }
        final Drawable background = relativeLayout.getBackground();
        long j = jIntValue + 220;
        TimonTransmit.android_view_View_postDelayed(relativeLayout, new Runnable() { // from class: X.1CxR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimatorOfInt;
                IComponent iComponent2 = iComponent;
                if ((iComponent2 != null && !iComponent2.isViewValid()) || relativeLayout.getVisibility() == 8) {
                    return;
                }
                relativeLayout.setBackgroundResource(R.color.__res_0x7f06002e);
                RelativeLayout relativeLayout2 = relativeLayout;
                if (relativeLayout2 instanceof CommonItemView) {
                    objectAnimatorOfInt = ObjectAnimator.ofInt(relativeLayout2, "backgroundAlpha", 0, 255);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                } else if (relativeLayout2 instanceof BackgroundAlphaLayout) {
                    objectAnimatorOfInt = ObjectAnimator.ofInt(relativeLayout2, "backgroundAlpha", 0, 255);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                } else {
                    if (!(relativeLayout2 instanceof C041Q)) {
                        return;
                    }
                    objectAnimatorOfInt = ObjectAnimator.ofInt(relativeLayout2, "backgroundAlpha", 0, 255);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                }
                objectAnimatorOfInt.setDuration(500L);
                objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                objectAnimatorOfInt.start();
            }
        }, j);
        TimonTransmit.android_view_View_postDelayed(relativeLayout, new Runnable() { // from class: X.1CxQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimatorOfInt;
                IComponent iComponent2 = iComponent;
                if ((iComponent2 != null && !iComponent2.isViewValid()) || relativeLayout.getVisibility() == 8) {
                    return;
                }
                relativeLayout.setBackgroundResource(R.color.__res_0x7f06002e);
                RelativeLayout relativeLayout2 = relativeLayout;
                if (relativeLayout2 instanceof CommonItemView) {
                    objectAnimatorOfInt = ObjectAnimator.ofInt(relativeLayout2, "backgroundAlpha", 255, 0);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                } else if (relativeLayout2 instanceof BackgroundAlphaLayout) {
                    objectAnimatorOfInt = ObjectAnimator.ofInt(relativeLayout2, "backgroundAlpha", 255, 0);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                } else {
                    if (!(relativeLayout2 instanceof C041Q)) {
                        return;
                    }
                    objectAnimatorOfInt = ObjectAnimator.ofInt(relativeLayout2, "backgroundAlpha", 255, 0);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                }
                objectAnimatorOfInt.setDuration(500L);
                final Drawable drawable = background;
                final RelativeLayout relativeLayout3 = relativeLayout;
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0Wmo
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C2251331CxM.LIZIZ("onAnimationCancel");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Drawable drawable2 = drawable;
                        if (drawable2 != null) {
                            relativeLayout3.setBackground(drawable2);
                        }
                        C2251331CxM.LIZIZ("onAnimationEnd");
                    }
                });
                objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                objectAnimatorOfInt.start();
            }
        }, j + 1000 + 500);
    }
}
