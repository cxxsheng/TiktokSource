package com.bytedance.android.live.ktv.common.midi;

import X.C0PX2;
import X.C0XNL;
import X.C656360Pi3;
import X.C668970Q5s;
import X.InterfaceC656350Pi2;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomMidiView extends C0PX2 {
    public View c;
    public HSImageView d;
    public TextView e;
    public KtvMidiView f;
    public ImageView g;
    public KtvHitAnimationView h;
    public TextView i;
    public KtvComponentProgressView j;
    public C656360Pi3 k;
    public final AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public long f5816m;
    public int n;
    public final int o;
    public final int p;
    public MidiConfig q;
    public ObjectAnimator r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5817t;

    @Override // X.C0PX2
    public final void onResume() {
    }

    @Override // X.C0PX2
    public final void g8() {
        KtvComponentProgressView ktvComponentProgressView = this.j;
        if (ktvComponentProgressView != null) {
            ktvComponentProgressView.LIZ();
        }
    }

    private final AnimationSet getScoreHitAnimationSet() {
        return (AnimationSet) this.f5817t.getValue();
    }

    @Override // X.C0PX2
    public final void D1() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.C0PX2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
        ALogger.i("KtvRoomMidiView", "onAttachedToWindow");
    }

    @Override // X.C0PX2
    public final void onDetach() {
        reset();
        KtvMidiView ktvMidiView = this.f;
        if (ktvMidiView != null) {
            ktvMidiView.c = null;
        }
        setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        ALogger.i("KtvRoomMidiView", "onDetachedFromWindow");
    }

    @Override // X.C0PX2
    public final void reset() {
        AnimatorSet animatorSet;
        TextView textView;
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            textView4.setText("");
        }
        KtvComponentProgressView ktvComponentProgressView = this.j;
        if (ktvComponentProgressView != null) {
            ktvComponentProgressView.setProgress(100.0f);
        }
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        KtvMidiView ktvMidiView = this.f;
        if (ktvMidiView != null) {
            ((KSongToneLinesView) ktvMidiView.LIZ(R.id._0tk_res_0x7f0aae8b)).LIZ();
            ktvMidiView.LIZJ(0.0f);
        }
        C656360Pi3 c656360Pi3 = this.k;
        if (c656360Pi3 != null) {
            c656360Pi3.LIZ.setCurrentText("0.0分");
            View nextView = c656360Pi3.LIZ.getNextView();
            if ((nextView instanceof TextView) && (textView = (TextView) nextView) != null) {
                textView.setText("0.0分");
            }
            c656360Pi3.LIZ.setVisibility(8);
        }
        AnimatorSet animatorSet2 = this.l;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = this.l) != null) {
            animatorSet.end();
        }
    }

    @Override // X.C0PX2
    public void setConfig(MidiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.q = config;
    }

    @Override // X.C0PX2
    public final void V2(long j) {
        KtvMidiView ktvMidiView = this.f;
        if (ktvMidiView != null && ktvMidiView.getVisibility() == 0) {
            ktvMidiView.LIZIZ(j);
        }
    }

    @Override // X.C0PX2
    public final void H1(InterfaceC656350Pi2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        KtvMidiView ktvMidiView = this.f;
        if (ktvMidiView != null) {
            ktvMidiView.c = model;
        }
        KtvMidiView ktvMidiView2 = this.f;
        if (ktvMidiView2 != null) {
            ktvMidiView2.setScoreInterval(C668970Q5s.LJJIIJ());
        }
    }

    @Override // X.C0PX2, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.KtvRoomMidiView", "com_bytedance_android_live_ktv_common_midi_KtvRoomMidiView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0PX2
    public final void xa(Pair<Integer, Integer> pair) {
        KtvMidiView ktvMidiView;
        if (pair != null && (ktvMidiView = this.f) != null) {
            int iIntValue = pair.getFirst().intValue();
            int iIntValue2 = pair.getSecond().intValue();
            ktvMidiView.f = iIntValue;
            ktvMidiView.g = iIntValue2;
            KSongToneLinesView kSongToneLinesView = (KSongToneLinesView) ktvMidiView.LIZ(R.id._0tk_res_0x7f0aae8b);
            kSongToneLinesView.g = iIntValue;
            kSongToneLinesView.h = iIntValue2;
            kSongToneLinesView.f5813m = kSongToneLinesView.n / (iIntValue2 - iIntValue);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvRoomMidiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0PX2
    public final void I1(long j, long j2) {
        ValueAnimator valueAnimator;
        KtvComponentProgressView ktvComponentProgressView = this.j;
        if (ktvComponentProgressView != null && (valueAnimator = ktvComponentProgressView.g) != null && valueAnimator.isRunning()) {
            return;
        }
        KtvComponentProgressView ktvComponentProgressView2 = this.j;
        if (ktvComponentProgressView2 != null) {
            ktvComponentProgressView2.setProgress(0.0f);
        }
        KtvComponentProgressView ktvComponentProgressView3 = this.j;
        if (ktvComponentProgressView3 != null) {
            ktvComponentProgressView3.LIZJ(j, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    @Override // X.C0PX2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(X.C656340Pi1 r14, java.lang.Long r15) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.midi.KtvRoomMidiView.E1(X.0Pi1, java.lang.Long):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomMidiView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new AnimatorSet();
        this.o = C668970Q5s.LJJIIZ();
        this.p = C668970Q5s.LJJIJIIJI();
        this.s = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3e4c, this);
        this.f = (KtvMidiView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_c);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gq0);
        this.h = (KtvHitAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n0q);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n0p);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n0r);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n0s);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2b);
        this.j = (KtvComponentProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2h);
        this.k = new C656360Pi3(this);
        KtvComponentProgressView ktvComponentProgressView = this.j;
        if (ktvComponentProgressView != null) {
            ktvComponentProgressView.setProgress(100.0f);
        }
        KtvHitAnimationView ktvHitAnimationView = this.h;
        if (ktvHitAnimationView != null) {
            ktvHitAnimationView.setAnimGap(0);
        }
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(hSImageView, "rotation", 0.0f, 360.0f).setDuration(2000L);
            this.r = duration;
            if (duration != null) {
                duration.setRepeatMode(1);
            }
            ObjectAnimator objectAnimator = this.r;
            if (objectAnimator != null) {
                objectAnimator.setRepeatCount(-1);
            }
        }
        this.f5817t = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 81));
    }
}
