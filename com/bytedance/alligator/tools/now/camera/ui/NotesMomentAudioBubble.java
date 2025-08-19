package com.bytedance.alligator.tools.now.camera.ui;

import X.C0XNL;
import X.C1399100mP3;
import X.C1772870w7u;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.audio.AudioRecordAnimView;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentAudioBubble;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayerState;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class NotesMomentAudioBubble extends LinearLayout implements ByteXGenericLifecycleObserver {
    public final FrameLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final AudioRecordAnimView e;
    public final FrameLayout f;
    public final DuxImageView g;
    public final FrameLayout h;
    public IAudioWaveProgressWidget i;
    public IAudioViewContext j;
    public IAudioPlayerContext k;
    public final C1399100mP3 l;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final AudioRecordAnimView getRecordAnimView() {
        return this.e;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IAudioPlayerContext iAudioPlayerContext = this.k;
        if (iAudioPlayerContext != null) {
            iAudioPlayerContext.tryStop();
        }
        IAudioPlayerContext iAudioPlayerContext2 = this.k;
        if (iAudioPlayerContext2 != null) {
            iAudioPlayerContext2.unbind();
        }
        this.j = null;
        this.i = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        AudioPlayerState state;
        IAudioPlayerContext iAudioPlayerContext = this.k;
        if (iAudioPlayerContext != null) {
            state = iAudioPlayerContext.getState();
        } else {
            state = null;
        }
        if (state != AudioPlayerState.STATE_PAUSED) {
            IAudioPlayerContext iAudioPlayerContext2 = this.k;
            if (iAudioPlayerContext2 != null) {
                iAudioPlayerContext2.tryStop();
            }
            IAudioViewContext iAudioViewContext = this.j;
            if (iAudioViewContext != null) {
                iAudioViewContext.setPlayProgress(1.0f);
            }
        }
    }

    public final void LIZ() {
        IAudioPlayerContext iAudioPlayerContext = this.k;
        if (iAudioPlayerContext != null) {
            iAudioPlayerContext.tryStop();
        }
        IAudioPlayerContext iAudioPlayerContext2 = this.k;
        if (iAudioPlayerContext2 != null) {
            iAudioPlayerContext2.unbind();
        }
        this.j = null;
        this.i = null;
        C1772870w7u.LIZJ(this.c);
        float f = 144;
        getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.a.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setGravity(1);
        this.e.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setGravity(1);
        C1772870w7u.LJIIL(this.b);
        TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.0mbR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e.LIZIZ();
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.NotesMomentAudioBubble", "com_bytedance_alligator_tools_now_camera_ui_NotesMomentAudioBubble_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0mP3] */
    public NotesMomentAudioBubble(final Context context, AttributeSet attributeSet) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061501);
        setOrientation(1);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d2033, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FrameLayout frameLayout2 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        frameLayout2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0829c2));
        this.d = frameLayout2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(16.0f));
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        frameLayout.setBackground(gradientDrawable);
        addView(frameLayout2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.a7k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (AudioRecordAnimView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mbQ
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.a.a.getHeight();
                    NotesMomentAudioBubble notesMomentAudioBubble = this.a;
                    Context context2 = context;
                    AudioRecordAnimView audioRecordAnimView = notesMomentAudioBubble.e;
                    if (audioRecordAnimView != null) {
                        float fDip2Px = (int) UIUtils.dip2Px(context2, 27.0f);
                        if (audioRecordAnimView.i != fDip2Px) {
                            audioRecordAnimView.i = fDip2Px;
                            audioRecordAnimView.LIZJ();
                            if (audioRecordAnimView.getVisibility() == 0) {
                                audioRecordAnimView.postInvalidate();
                            }
                        }
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u7f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        final DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.g = duxImageView;
        this.l = new IAudioControlView(duxImageView) { // from class: X.0mP3
            public final DuxImageView a;

            @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
            public final void onRenderFirstFrame() {
                IAudioControlView.DefaultImpls.onRenderFirstFrame(this);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
            public final void onBufferingState() {
                IAudioControlView.DefaultImpls.onBufferingState(this);
                this.a.setImageResource(R.drawable.__res_0x7f0829bd);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
            public final void onErrorState() {
                IAudioControlView.DefaultImpls.onErrorState(this);
                this.a.setImageResource(R.drawable.__res_0x7f0829bd);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
            public final void onNonPlayingState() {
                IAudioControlView.DefaultImpls.onNonPlayingState(this);
                this.a.setImageResource(R.drawable.__res_0x7f0829bd);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
            public final void onPlayingState() {
                IAudioControlView.DefaultImpls.onPlayingState(this);
                this.a.setImageResource(R.drawable.__res_0x7f0829bc);
            }

            {
                Intrinsics.checkNotNullParameter(duxImageView, "playBtn");
                this.a = duxImageView;
            }
        };
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
