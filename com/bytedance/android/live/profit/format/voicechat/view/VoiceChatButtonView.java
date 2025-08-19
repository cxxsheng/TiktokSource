package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0XNL;
import X.C21075617St;
import X.C21075717Su;
import X.InterfaceC831990Wde;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class VoiceChatButtonView extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public InterfaceC831990Wde a;
    public C21075617St b;
    public final TextView c;
    public final TextView d;

    public final void setButtonClickListener(InterfaceC831990Wde listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.for.voi1.v.VoiceChatButtonView", "com_bytedance_android_live_profit_format_voicechat_view_VoiceChatButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C21075617St.g;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ba1, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4yv_res_0x7f0ac892);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4za_res_0x7f0ac8a5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4yy_res_0x7f0ac895);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.bytedance.android.live.profit.format.voicechat.view.VoiceChatButtonView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    InterfaceC831990Wde interfaceC831990Wde;
                    anonymousClass1.getClass();
                    if (C21075717Su.LIZ(new MutablePropertyReference0Impl(VoiceChatButtonView.this) { // from class: com.bytedance.android.live.profit.format.voicechat.view.VoiceChatButtonView.1.1
                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                        public Object get() {
                            return ((VoiceChatButtonView) this.receiver).b;
                        }

                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                        public void set(Object obj) {
                            ((VoiceChatButtonView) this.receiver).b = (C21075617St) obj;
                        }
                    }, new C21075617St(500L)) && (interfaceC831990Wde = VoiceChatButtonView.this.a) != null) {
                        interfaceC831990Wde.onClickExit();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.for.voi1.v.VoiceChatButtonView$1", "com_bytedance_android_live_profit_format_voicechat_view_VoiceChatButtonView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4yt_res_0x7f0ac890);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: com.bytedance.android.live.profit.format.voicechat.view.VoiceChatButtonView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    InterfaceC831990Wde interfaceC831990Wde;
                    anonymousClass2.getClass();
                    if (C21075717Su.LIZ(new MutablePropertyReference0Impl(VoiceChatButtonView.this) { // from class: com.bytedance.android.live.profit.format.voicechat.view.VoiceChatButtonView.2.1
                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                        public Object get() {
                            return ((VoiceChatButtonView) this.receiver).b;
                        }

                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                        public void set(Object obj) {
                            ((VoiceChatButtonView) this.receiver).b = (C21075617St) obj;
                        }
                    }, new C21075617St(500L)) && (interfaceC831990Wde = VoiceChatButtonView.this.a) != null) {
                        interfaceC831990Wde.LIZ();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.for.voi1.v.VoiceChatButtonView$2", "com_bytedance_android_live_profit_format_voicechat_view_VoiceChatButtonView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final Animator LIZ(long j, boolean z) {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (z) {
            PathInterpolator pathInterpolator = new PathInterpolator(0.76f, 0.0f, 0.24f, 1.0f);
            Property property = View.ALPHA;
            Boolean bool = Boolean.TRUE;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<VoiceChatButtonView, Float>) property, ((Number) OtherwiseKt.otherwise(ThenKt.then(bool, fValueOf2), fValueOf)).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(bool, fValueOf), fValueOf2)).floatValue());
            objectAnimatorOfFloat.setDuration(417L);
            objectAnimatorOfFloat.setStartDelay(j);
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WSL
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ boolean a = true;
                public final /* synthetic */ boolean b = true;
                public final /* synthetic */ boolean d = true;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    if (this.d) {
                        UtilityKotlinExtentionsKt.LJIL(this);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    if (!this.a && this.b) {
                        C1638160scd.LIZLLL(this);
                    }
                }
            });
            return objectAnimatorOfFloat;
        }
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.5f, 0.0f, 0.5f, 1.0f);
        Property property2 = View.ALPHA;
        Boolean bool2 = Boolean.FALSE;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<VoiceChatButtonView, Float>) property2, ((Number) OtherwiseKt.otherwise(ThenKt.then(bool2, fValueOf2), fValueOf)).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(bool2, fValueOf), fValueOf2)).floatValue());
        objectAnimatorOfFloat2.setDuration(383L);
        objectAnimatorOfFloat2.setStartDelay(j);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator2);
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0WSM
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ boolean a = false;
            public final /* synthetic */ boolean b = true;
            public final /* synthetic */ boolean d = false;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (this.d) {
                    UtilityKotlinExtentionsKt.LJIL(this);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (!this.a && this.b) {
                    C1638160scd.LIZLLL(this);
                }
            }
        });
        return objectAnimatorOfFloat2;
    }
}
