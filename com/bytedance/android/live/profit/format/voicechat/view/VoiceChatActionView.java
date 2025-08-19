package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0P9R;
import X.C0XNL;
import X.C834280WhL;
import X.InterfaceC550660Lbx;
import Y.ACListenerS50S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class VoiceChatActionView extends FrameLayout {
    public static final String s;
    public final ImageView a;
    public InterfaceC550660Lbx b;
    public final TextView c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final ViewGroup f;
    public final ViewGroup g;
    public final TextView h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6047m;
    public final Lazy n;
    public VoiceChatState o;
    public View p;
    public Animator q;
    public boolean r;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class VoiceChatAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VoiceChatAction[] $VALUES;
        public static final VoiceChatAction ACTION_CLOSE;
        public static final VoiceChatAction ACTION_INTERCEPT;
        public static final VoiceChatAction ACTION_MUTE;

        public static EnumEntries<VoiceChatAction> getEntries() {
            return $ENTRIES;
        }

        public static VoiceChatAction[] values() {
            return (VoiceChatAction[]) $VALUES.clone();
        }

        static {
            VoiceChatAction voiceChatAction = new VoiceChatAction("ACTION_CLOSE", 0);
            ACTION_CLOSE = voiceChatAction;
            VoiceChatAction voiceChatAction2 = new VoiceChatAction("ACTION_MUTE", 1);
            ACTION_MUTE = voiceChatAction2;
            VoiceChatAction voiceChatAction3 = new VoiceChatAction("ACTION_INTERCEPT", 2);
            ACTION_INTERCEPT = voiceChatAction3;
            VoiceChatAction[] voiceChatActionArr = {voiceChatAction, voiceChatAction2, voiceChatAction3};
            $VALUES = voiceChatActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(voiceChatActionArr);
        }

        public static VoiceChatAction valueOf(String str) {
            return (VoiceChatAction) Enum.valueOf(VoiceChatAction.class, str);
        }

        public VoiceChatAction(String str, int i) {
        }
    }

    private final String getConnectingText() {
        return (String) this.k.getValue();
    }

    private final Drawable getMuteDrawable() {
        return (Drawable) this.i.getValue();
    }

    private final String getMutedText() {
        return (String) this.n.getValue();
    }

    private final String getTimeUPText() {
        return (String) this.l.getValue();
    }

    private final Drawable getUnMuteDrawable() {
        return (Drawable) this.j.getValue();
    }

    private final String getWaitingText() {
        return (String) this.f6047m.getValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/voice_chat_listening.webp");
        s = StringBuilderCache.release(sb);
    }

    public final void setActionListener(InterfaceC550660Lbx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final void LIZJ(boolean z) {
        this.a.setImageDrawable((Drawable) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), getUnMuteDrawable()), getMuteDrawable()));
        this.r = z;
        if (this.o == VoiceChatState.WAITING) {
            this.h.setText((CharSequence) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), getMutedText()), getWaitingText()));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.VoiceChatActionView", "com_bytedance_android_live_profit_format_voicechat_view_VoiceChatActionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(final View view) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (Intrinsics.areEqual(this.p, view)) {
            return;
        }
        Animator animator = this.q;
        if (animator != null) {
            animator.cancel();
        }
        final View view2 = this.p;
        if (view2 != null) {
            PathInterpolator pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
            Property property = View.ALPHA;
            Boolean bool = Boolean.FALSE;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, ((Number) OtherwiseKt.otherwise(ThenKt.then(bool, Float.valueOf(0.0f)), Float.valueOf(1.0f))).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(bool, Float.valueOf(1.0f)), Float.valueOf(0.0f))).floatValue());
            objectAnimatorOfFloat.setDuration(340L);
            objectAnimatorOfFloat.setStartDelay(0L);
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WSI
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ boolean a = false;
                public final /* synthetic */ boolean b = true;
                public final /* synthetic */ boolean d = false;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                    if (this.d) {
                        UtilityKotlinExtentionsKt.LJIL(view2);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                    if (!this.a && this.b) {
                        C1638160scd.LIZLLL(view2);
                    }
                }
            });
        } else {
            objectAnimatorOfFloat = null;
        }
        if (view != null) {
            PathInterpolator pathInterpolator2 = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
            Property property2 = View.ALPHA;
            Boolean bool2 = Boolean.TRUE;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, ((Number) OtherwiseKt.otherwise(ThenKt.then(bool2, Float.valueOf(0.0f)), Float.valueOf(1.0f))).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(bool2, Float.valueOf(1.0f)), Float.valueOf(0.0f))).floatValue());
            objectAnimatorOfFloat2.setDuration(340L);
            objectAnimatorOfFloat2.setStartDelay(0L);
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator2);
            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0WSJ
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ boolean a = true;
                public final /* synthetic */ boolean b = true;
                public final /* synthetic */ boolean d = true;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                    if (this.d) {
                        UtilityKotlinExtentionsKt.LJIL(view);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                    if (!this.a && this.b) {
                        C1638160scd.LIZLLL(view);
                    }
                }
            });
        } else {
            objectAnimatorOfFloat2 = null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0WhJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                this.a.p = view;
            }
        });
        animatorSet.start();
        this.q = animatorSet;
    }

    public final void LIZIZ(VoiceChatState state) {
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on chat state change, currentState:");
        sb.append(this.o);
        sb.append(", targetState: ");
        sb.append(state);
        C0P9R.LIZ(this, StringBuilderCache.release(sb));
        if (this.o == state) {
        }
        this.o = state;
        switch (C834280WhL.LIZ[state.ordinal()]) {
            case 1:
            case 2:
                if (state == VoiceChatState.CONNECTING) {
                    z = true;
                } else {
                    z = false;
                }
                final String str = (String) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), getConnectingText()), getTimeUPText());
                if (Intrinsics.areEqual(this.p, this.c)) {
                    final TextView textView = this.c;
                    LinearInterpolator linearInterpolator = new LinearInterpolator();
                    LinearInterpolator linearInterpolator2 = new LinearInterpolator();
                    Intrinsics.checkNotNullParameter(textView, "<this>");
                    AnimatorSet animatorSet = new AnimatorSet();
                    long j = 680 / 2;
                    Property property = View.ALPHA;
                    Boolean bool = Boolean.FALSE;
                    Float fValueOf = Float.valueOf(0.0f);
                    Object objThen = ThenKt.then(bool, fValueOf);
                    Float fValueOf2 = Float.valueOf(1.0f);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, ((Number) OtherwiseKt.otherwise(objThen, fValueOf2)).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(bool, fValueOf2), fValueOf)).floatValue());
                    objectAnimatorOfFloat.setDuration(j);
                    objectAnimatorOfFloat.setStartDelay(0L);
                    objectAnimatorOfFloat.setInterpolator(linearInterpolator);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WSG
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
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            if (!this.a && this.b) {
                                C1638160scd.LIZLLL(textView);
                            }
                            textView.setText(str);
                        }
                    });
                    Property property2 = View.ALPHA;
                    Boolean bool2 = Boolean.TRUE;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, ((Number) OtherwiseKt.otherwise(ThenKt.then(bool2, fValueOf), fValueOf2)).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(bool2, fValueOf2), fValueOf)).floatValue());
                    objectAnimatorOfFloat2.setDuration(j);
                    objectAnimatorOfFloat2.setStartDelay(0L);
                    objectAnimatorOfFloat2.setInterpolator(linearInterpolator2);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0WSH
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
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            if (!this.a && this.b) {
                                C1638160scd.LIZLLL(textView);
                            }
                        }
                    });
                    animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorSet.start();
                    break;
                } else {
                    this.c.setText(str);
                    LIZLLL(this.c);
                    break;
                }
            case 3:
            case 4:
                LIZLLL(this.d);
                break;
            case 5:
                LIZLLL(this.e);
                break;
            case 6:
                this.h.setText((CharSequence) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(this.r), getMutedText()), getWaitingText()));
                LIZLLL(this.f);
                break;
        }
    }

    public final Animator LIZ(long j, final boolean z) {
        long jLongValue = ((Number) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), 467L), 933L)).longValue();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        PathInterpolator pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<VoiceChatActionView, Float>) View.ALPHA, ((Number) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), fValueOf), fValueOf2)).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), fValueOf2), fValueOf)).floatValue());
        objectAnimatorOfFloat.setDuration(jLongValue);
        objectAnimatorOfFloat.setStartDelay(j);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WSK
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ boolean b = true;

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
                if (z) {
                    UtilityKotlinExtentionsKt.LJIL(this);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (!z && this.b) {
                    C1638160scd.LIZLLL(this);
                }
            }
        });
        return objectAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 33));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 36));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 32));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 35));
        this.f6047m = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 37));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 34));
        this.o = VoiceChatState.CONNECTING;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3b9f, this);
        setAlpha(0.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.td);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS50S0100000_13(this, 3));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.a = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 4));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS50S0100000_13(this, 5));
        }
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ua);
        if (draweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(s);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ej);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t__res_0x7f0a038a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.p = textView;
    }
}
