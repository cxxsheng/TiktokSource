package X;

import X.C1141200fh5;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.utils.CastSourceUIUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastUiOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141200fh5 extends ViewOnTouchListenerC1141150fh0 implements InterfaceC23545094i {
    public boolean A;
    public final boolean B;
    public ICastSourceUIDepend q;
    public boolean r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final Animation f2955t;
    public final Animation u;
    public final Animation v;
    public final Animation w;
    public boolean x;
    public DuxPopover y;
    public int z;

    public final ICastSourceUIDepend getDepend() {
        return this.q;
    }

    public float getPointX() {
        View view = this.s;
        if (view != null) {
            return view.getX();
        }
        return -1.0f;
    }

    public float getPointY() {
        View view = this.s;
        if (view != null) {
            return view.getY();
        }
        return -1.0f;
    }

    @Override // X.InterfaceC23545094i
    public final void LIZ() {
        DuxPopover duxPopover;
        DuxPopover duxPopover2 = this.y;
        if (duxPopover2 != null && duxPopover2.isShowing() && (duxPopover = this.y) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        View view = this.s;
        if (view != null && view.getParent() != null) {
            if (this.r) {
                View view2 = this.s;
                if (view2 != null) {
                    view2.startAnimation(this.v);
                    return;
                }
                return;
            }
            View view3 = this.s;
            if (view3 == null) {
                return;
            }
            view3.startAnimation(this.w);
        }
    }

    @Override // X.ViewOnTouchListenerC1141150fh0
    public final void LIZJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        this.r = false;
        View view = this.s;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6__res_0x7f0a18bd)) != null) {
            Context context = getContext();
            if (this.B) {
                i = R.drawable.__res_0x7f080a24;
            } else {
                i = R.drawable.__res_0x7f080a23;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(context.getDrawable(i));
        }
    }

    @Override // X.ViewOnTouchListenerC1141150fh0
    public final void LIZLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        this.r = true;
        View view = this.s;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6__res_0x7f0a18bd)) != null) {
            Context context = getContext();
            if (this.B) {
                i = R.drawable.__res_0x7f080a26;
            } else {
                i = R.drawable.__res_0x7f080a25;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(context.getDrawable(i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i2;
        super.onAttachedToWindow();
        View view = this.s;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        if (this.r) {
            View view2 = this.s;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c6__res_0x7f0a18bd)) != null) {
                Context context = getContext();
                if (this.B) {
                    i2 = R.drawable.__res_0x7f080a26;
                } else {
                    i2 = R.drawable.__res_0x7f080a25;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(context.getDrawable(i2));
            }
            View view3 = this.s;
            if (view3 != null) {
                view3.startAnimation(this.f2955t);
                return;
            }
            return;
        }
        View view4 = this.s;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.c6__res_0x7f0a18bd)) != null) {
            Context context2 = getContext();
            if (this.B) {
                i = R.drawable.__res_0x7f080a24;
            } else {
                i = R.drawable.__res_0x7f080a23;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(context2.getDrawable(i));
        }
        View view5 = this.s;
        if (view5 == null) {
            return;
        }
        view5.startAnimation(this.u);
    }

    public final void setDepend(ICastSourceUIDepend iCastSourceUIDepend) {
        this.q = iCastSourceUIDepend;
    }

    public final void setHasClicked(boolean z) {
        this.x = z;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag(obj);
    }

    @Override // X.InterfaceC23545094i
    public final void LIZIZ(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (z) {
            View view = this.s;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6__res_0x7f0a18bf)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                return;
            }
            return;
        }
        View view2 = this.s;
        if (view2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c6__res_0x7f0a18bf)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.4f);
    }

    @Override // X.ViewOnTouchListenerC1141150fh0, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro20.v.CastFlowItemView", "com_ss_android_ugc_aweme_projectscreen_impl_view_CastFlowItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1141200fh5(final Context context) throws Resources.NotFoundException {
        View viewLIZ;
        float f;
        float fDip2Px;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = null;
        this.r = !CastUiOptExperiment.LIZ();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010092);
        this.f2955t = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010091);
        this.u = animationLoadAnimation2;
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010094);
        this.v = animationLoadAnimation3;
        Animation animationLoadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010093);
        this.w = animationLoadAnimation4;
        boolean zLIZ = CastUiOptExperiment.LIZ();
        this.B = zLIZ;
        Animation.AnimationListener animationListener = new Animation.AnimationListener() { // from class: X.0fh6
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                this.a.A = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Context context2;
                float f2;
                Activity activity;
                String strOptString;
                C1141200fh5 c1141200fh5 = this.a;
                c1141200fh5.A = false;
                if (!c1141200fh5.x) {
                    int i = c1141200fh5.z;
                    LruCache<String, String> lruCache = CastSettingHelper.LIZ;
                    if (i < CastSettingsManager.LIZ().optInt("cast_flow_item_shown_popover_counts", 1)) {
                        if (this.a.B) {
                            context2 = context;
                            f2 = 11.0f;
                        } else {
                            context2 = context;
                            f2 = 4.0f;
                        }
                        int iDip2Px = (int) UIUtils.dip2Px(context2, f2);
                        Context context3 = context;
                        if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
                            final C1141200fh5 c1141200fh52 = this.a;
                            if (c1141200fh52.y == null) {
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setNeedArrow(true);
                                if (ICastInnerService.LIZ.getInstance().LIZ()) {
                                    strOptString = "点击进入投屏内流";
                                } else {
                                    strOptString = CastSettingsManager.LIZ().optString("cast_flow_item_shown_popover_text", "点击可投屏当前内容");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                }
                                builder.setBubbleText(strOptString);
                                if (c1141200fh52.r) {
                                    iDip2Px = -iDip2Px;
                                }
                                builder.setXOffset(iDip2Px);
                                builder.setAutoDismissDelayMillis(CastSettingsManager.LIZ().optLong("cast_flow_item_popover_duration", PageSessionHandleDelay.DEFAULT));
                                builder.setBgColor(C817760Vvn.LIZIZ(R.color.__res_0x7f0601d2));
                                Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                                Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
                                builder.setTypeface(typefaceDefaultFromStyle);
                                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0fh7
                                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                    public final void bubbleDismiss() {
                                        c1141200fh52.y = null;
                                    }
                                });
                                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fh8
                                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                                    public final void clickBubble() {
                                    }
                                });
                                c1141200fh52.y = builder.build();
                            }
                        }
                        Context context4 = context;
                        if ((context4 instanceof Activity) && context4 != null) {
                            C1141200fh5 c1141200fh53 = this.a;
                            if (c1141200fh53.r) {
                                DuxPopover duxPopover = c1141200fh53.y;
                                if (duxPopover != null) {
                                    duxPopover.show(c1141200fh53.s, 8388611, true);
                                }
                            } else {
                                DuxPopover duxPopover2 = c1141200fh53.y;
                                if (duxPopover2 != null) {
                                    duxPopover2.show(c1141200fh53.s, 8388613, true);
                                }
                            }
                            c1141200fh53.z++;
                        }
                    }
                }
            }
        };
        Animation.AnimationListener animationListener2 = new Animation.AnimationListener() { // from class: com.ss.android.ugc.aweme.projectscreen_impl.view.CastFlowItemView$outAnimationListener$1
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                final ViewGroup viewGroup;
                View view = this.a.s;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                ViewParent parent = this.a.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    final C1141200fh5 c1141200fh5 = this.a;
                    TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: com.ss.android.ugc.aweme.projectscreen_impl.view.CastFlowItemView$outAnimationListener$1$onAnimationEnd$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MapModeKtxKt.runOnUiThread(this.a, 0L, new ALambdaS550S0200000_25(c1141200fh5, viewGroup, 46));
                        }
                    });
                }
            }
        };
        setId(R.id.c69);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.projectscreen_impl.view.CastFlowItemView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, -2));
        if (zLIZ) {
            viewLIZ = C818500Vwz.LIZ(context, context, R.layout.__res_0x7f0d0620, this);
        } else {
            viewLIZ = C818500Vwz.LIZ(context, context, R.layout.__res_0x7f0d061f, this);
        }
        this.s = viewLIZ;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i = displayMetrics != null ? displayMetrics.widthPixels : 0;
        if (zLIZ) {
            f = 0.0f;
            fDip2Px = getAdsorptionArea().LIZ;
        } else {
            f = i;
            fDip2Px = CastSourceUIUtilsKt.dip2Px(context, 20.0f) + getAdsorptionArea().LIZJ;
        }
        LJ(f, fDip2Px);
        animationLoadAnimation4.setAnimationListener(animationListener2);
        animationLoadAnimation3.setAnimationListener(animationListener2);
        animationLoadAnimation2.setAnimationListener(animationListener);
        animationLoadAnimation.setAnimationListener(animationListener);
    }

    @Override // X.ViewOnTouchListenerC1141150fh0, android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !this.n && !this.A && (view2 = this.s) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c6__res_0x7f0a18bd)) != null) {
            Context context = getContext();
            if (this.B) {
                i = R.drawable.__res_0x7f080b2b;
            } else {
                i = R.drawable.__res_0x7f080b2a;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(context.getDrawable(i));
        }
        return super.onTouch(view, motionEvent);
    }
}
