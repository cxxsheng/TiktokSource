package com.bytedance.android.format.live.rips.interaction.cleanscreen.audio;

import X.C0XNL;
import X.C1621630sBy;
import X.C776560URn;
import X.InterfaceC833930Wgm;
import X.RunnableC833920Wgl;
import Y.AUListenerS211S0200000_4;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioRecordingAnimView;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.VoiceWaveAnimView;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FormatLiveAudioRecordingAnimView extends LinearLayout {
    public final View a;
    public final TextView b;
    public final ViewGroup c;
    public final ViewGroup d;
    public final VoiceWaveAnimView e;
    public InterfaceC833930Wgm f;
    public boolean g;
    public final int h;
    public final long i;
    public boolean j;
    public final ValueAnimator k;
    public final RunnableC833920Wgl l;

    public final InterfaceC833930Wgm getListener() {
        return this.f;
    }

    public final void LIZIZ() {
        InterfaceC833930Wgm interfaceC833930Wgm = this.f;
        if (interfaceC833930Wgm != null) {
            interfaceC833930Wgm.stopRecord();
        }
        int i = 0;
        this.j = false;
        MainThreadPostUtils.LIZLLL(this.l);
        this.k.cancel();
        UtilityKotlinExtentionsKt.LJIJI(this.b);
        UtilityKotlinExtentionsKt.LJIJI(this.d);
        UtilityKotlinExtentionsKt.LJIJI(this.a);
        VoiceWaveAnimView voiceWaveAnimView = this.e;
        voiceWaveAnimView.e = false;
        ((ArrayList) voiceWaveAnimView.b).clear();
        do {
            ((ArrayList) voiceWaveAnimView.b).add(new C776560URn(voiceWaveAnimView.f));
            i++;
        } while (i < 36);
    }

    public final void setListener(InterfaceC833930Wgm interfaceC833930Wgm) {
        this.f = interfaceC833930Wgm;
    }

    public final void setVolumeLevel(float f) {
        this.e.setVolume(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.au.FormatLiveAudioRecordingAnimView", "com_bytedance_android_format_live_rips_interaction_cleanscreen_audio_FormatLiveAudioRecordingAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCountDownFrom10s(long j) {
        String strLJJIIJ;
        if (this.g) {
            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119758, Integer.valueOf((int) Math.ceil(j / 1000.0d)));
        } else {
            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119757, Integer.valueOf((int) Math.ceil(j / 1000.0d)));
        }
        LIZ(strLJJIIJ, this.g);
    }

    public final void LIZ(String str, boolean z) {
        if (!z) {
            TextView textView = this.b;
            if (str == null) {
                str = C1621630sBy.LJJIII(R.string.__res_0x7f119761);
            }
            textView.setText(str);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE3824"));
            this.d.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867ec));
            this.e.a.setColor(-1);
            return;
        }
        TextView textView2 = this.b;
        if (str == null) {
            str = C1621630sBy.LJJIII(R.string.__res_0x7f119762);
        }
        textView2.setText(str);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
        this.d.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867ed));
        this.e.a.setColor(ViewCompat.MEASURED_STATE_MASK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Wgl] */
    public FormatLiveAudioRecordingAnimView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1236, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pdi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dog);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dpp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nj9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (VoiceWaveAnimView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = true;
        this.h = 50;
        this.i = 200L;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(C1621630sBy.LIZJ(5.0f), C1621630sBy.LJJI() - C1621630sBy.LIZJ(24.0f));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setRepeatCount(0);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0200000_4(this, valueAnimatorOfInt, 1));
        this.k = valueAnimatorOfInt;
        this.l = new Runnable() { // from class: X.0Wgl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView = this.a;
                formatLiveAudioRecordingAnimView.LIZ(null, true);
                UtilityKotlinExtentionsKt.LJIL(formatLiveAudioRecordingAnimView.b);
                UtilityKotlinExtentionsKt.LJIL(formatLiveAudioRecordingAnimView.d);
                UtilityKotlinExtentionsKt.LJIL(formatLiveAudioRecordingAnimView.a);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(formatLiveAudioRecordingAnimView.d, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.start();
                formatLiveAudioRecordingAnimView.k.start();
                VoiceWaveAnimView voiceWaveAnimView = formatLiveAudioRecordingAnimView.e;
                voiceWaveAnimView.c = 0.0f;
                voiceWaveAnimView.d = 0.0f;
                voiceWaveAnimView.e = true;
            }
        };
    }
}
