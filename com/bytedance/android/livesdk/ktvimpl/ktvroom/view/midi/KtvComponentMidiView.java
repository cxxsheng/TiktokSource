package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi;

import X.C0PXB;
import X.C0XNL;
import X.C1621630sBy;
import X.C661940Pr3;
import X.C668970Q5s;
import X.InterfaceC656350Pi2;
import X.InterfaceC661320Pq3;
import X.InterfaceC661600PqV;
import X.InterfaceC661870Pqw;
import X.ViewTreeObserverOnGlobalLayoutListenerC661310Pq2;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.midi.KtvMidiHitDisplayView;
import com.bytedance.android.live.ktv.common.midi.v2.KtvHitAnimationViewV2;
import com.bytedance.android.live.ktv.common.midi.v2.KtvMidiViewV2;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvComponentMidiView extends ConstraintLayout implements C0PXB {
    public KtvMidiHitDisplayView a;
    public KtvMidiViewV2 b;
    public ViewGroup c;
    public KtvHitAnimationViewV2 d;
    public long e;
    public int f;
    public final int g;
    public final int h;
    public boolean i;
    public int j;
    public InterfaceC661320Pq3 k;
    public InterfaceC661600PqV l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC661310Pq2 f6751m;
    public MidiSkinDressInfo n;
    public Animator o;
    public Animator p;
    public HSImageView q;
    public IImageModel r;
    public Function2<? super Boolean, ? super Long, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public String f6752t;

    @Override // X.C0PXB
    public final View asView() {
        return this;
    }

    @Override // X.C0PXB
    public void setConfig(MidiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.C0PXB
    public void setContainerVisibility(int i) {
    }

    @Override // X.InterfaceC654430Pew
    public Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.s;
    }

    @Override // X.InterfaceC654460Pez
    public String getTypeName() {
        return this.f6752t;
    }

    @Override // X.C0PXB
    public final void g8() {
        Animator animator;
        this.i = false;
        Animator animator2 = this.p;
        if (animator2 != null && animator2.isRunning() && (animator = this.p) != null) {
            animator.cancel();
        }
    }

    @Override // X.C0PXB
    public final void onDetach() {
        KtvHitAnimationViewV2 ktvHitAnimationViewV2 = this.d;
        if (ktvHitAnimationViewV2 != null) {
            InterfaceC661870Pqw interfaceC661870Pqw = ktvHitAnimationViewV2.b;
            if (interfaceC661870Pqw != null) {
                interfaceC661870Pqw.clear();
            }
            InterfaceC661870Pqw interfaceC661870Pqw2 = ktvHitAnimationViewV2.a;
            if (interfaceC661870Pqw2 != null) {
                interfaceC661870Pqw2.clear();
            }
        }
        KtvMidiHitDisplayView ktvMidiHitDisplayView = this.a;
        if (ktvMidiHitDisplayView != null) {
            ktvMidiHitDisplayView.onDetach();
        }
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            ktvMidiViewV2.detach();
        }
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.k;
        if (interfaceC661320Pq3 != null) {
            interfaceC661320Pq3.clear();
        }
        setVisibility(8);
    }

    @Override // X.C0PXB
    public final void reset() {
        Animator animator;
        Animator animator2 = this.p;
        if (animator2 != null && animator2.isRunning() && (animator = this.p) != null) {
            animator.cancel();
        }
        this.i = false;
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            ktvMidiViewV2.clear();
        }
        this.f = -1;
        this.j = 0;
    }

    @Override // X.InterfaceC654430Pew
    public void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.s = function2;
    }

    public void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f6752t = str;
    }

    @Override // X.C0PXB
    public final void LJLLI(MidiSkinDressInfo midiSkinDressInfo) {
        this.n = midiSkinDressInfo;
        this.k.LJLLI(midiSkinDressInfo);
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            ktvMidiViewV2.LJLLI(midiSkinDressInfo);
        }
    }

    @Override // X.C0PXB
    public final void V2(long j) {
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null && ktvMidiViewV2.getVisibility() == 0) {
            ktvMidiViewV2.LLJJIJI(j);
        }
    }

    @Override // X.C0PXB
    public final void ra(InterfaceC661600PqV strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.l = strategy;
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            ktvMidiViewV2.K = strategy;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        Function2<Boolean, Long, Unit> oneDrawCallback = getOneDrawCallback();
        if (oneDrawCallback != null) {
            oneDrawCallback.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // X.C0PXB
    public final void xa(Pair<Integer, Integer> pair) {
        KtvMidiViewV2 ktvMidiViewV2;
        if (pair != null && (ktvMidiViewV2 = this.b) != null) {
            ktvMidiViewV2.t1(pair.getFirst().intValue(), pair.getSecond().intValue());
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.mid1.KtvComponentMidiView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_midi_KtvComponentMidiView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0PXB
    public void setPerformStrategy(InterfaceC661320Pq3 strategy) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.k = strategy;
        MidiSkinDressInfo midiSkinDressInfoLJLLILLLL = strategy.LJLLILLLL();
        if (midiSkinDressInfoLJLLILLLL != null) {
            strategy.LJLLI(midiSkinDressInfoLJLLILLLL);
        }
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            ktvMidiViewV2.setPerformStrategy(this.k);
        }
        KtvHitAnimationViewV2 ktvHitAnimationViewV2 = this.d;
        if (ktvHitAnimationViewV2 != null) {
            ktvHitAnimationViewV2.LIZIZ(this.k);
        }
        KtvMidiHitDisplayView ktvMidiHitDisplayView = this.a;
        if (ktvMidiHitDisplayView != null) {
            InterfaceC661320Pq3 strategy2 = this.k;
            Intrinsics.checkNotNullParameter(strategy2, "strategy");
            ktvMidiHitDisplayView.h = strategy2;
        }
        if (this.k.LIZJ() == 2) {
            KtvMidiHitDisplayView ktvMidiHitDisplayView2 = this.a;
            if (ktvMidiHitDisplayView2 != null) {
                layoutParams = ktvMidiHitDisplayView2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = C1621630sBy.LIZJ(144.0f);
                }
            } else {
                layoutParams = null;
            }
            KtvMidiHitDisplayView ktvMidiHitDisplayView3 = this.a;
            if (ktvMidiHitDisplayView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ktvMidiHitDisplayView3, layoutParams);
            }
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PqI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.a.f6751m);
            }
        }, 100L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvComponentMidiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(SpannableString spannableString, boolean z) {
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            if (z) {
                ConstraintLayout constraintLayout = ktvMidiViewV2.C;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
            } else {
                KtvMidiViewV2.E1(ktvMidiViewV2.C);
            }
            TextView textView = ktvMidiViewV2.D;
            if (textView != null) {
                textView.setText(spannableString);
            }
            TextView textView2 = ktvMidiViewV2.D;
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.__res_0x7f086dc4);
            }
            KtvMidiViewV2.E1(ktvMidiViewV2.E);
        }
    }

    @Override // X.C0PXB
    public final void eb(InterfaceC656350Pi2 model, InterfaceC661320Pq3 interfaceC661320Pq3) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (interfaceC661320Pq3 != null) {
            this.k = interfaceC661320Pq3;
        }
        if (this.k.LIZJ() == 2) {
            UIUtils.updateLayout(this, -3, -1);
            UIUtils.updateLayout(this.c, -3, -1);
            UIUtils.updateLayout(this.a, -3, -1);
        }
        KtvMidiViewV2 ktvMidiViewV2 = this.b;
        if (ktvMidiViewV2 != null) {
            ktvMidiViewV2.h1(model, this.k);
        }
        KtvMidiViewV2 ktvMidiViewV22 = this.b;
        if (ktvMidiViewV22 != null) {
            ktvMidiViewV22.setScoreInterval(C668970Q5s.LJJIIJ());
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PqH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.a.f6751m);
            }
        }, 100L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Pq2] */
    public KtvComponentMidiView(Context context, AttributeSet attributeSet, int i) {
        IImageModel globalBg;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = -1;
        this.g = C668970Q5s.LJJIIZI();
        this.h = C668970Q5s.LJJIJIIJI();
        this.k = new C661940Pr3();
        this.f6751m = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Pq2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewGroup.LayoutParams layoutParams;
                KtvComponentMidiView ktvComponentMidiView = this.a;
                KtvMidiViewV2 ktvMidiViewV2 = ktvComponentMidiView.b;
                if (ktvMidiViewV2 != null) {
                    Pair<Long, Long> timeRange = ktvMidiViewV2.getTimeRange();
                    long jLongValue = timeRange.getFirst().longValue();
                    long jLongValue2 = timeRange.getSecond().longValue() + jLongValue;
                    int width = ktvComponentMidiView.getWidth();
                    if (width != 0) {
                        float f = (width * jLongValue) / jLongValue2;
                        KtvHitAnimationViewV2 ktvHitAnimationViewV2 = ktvComponentMidiView.d;
                        if (ktvHitAnimationViewV2 != null) {
                            layoutParams = ktvHitAnimationViewV2.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = (int) f;
                            }
                        } else {
                            layoutParams = null;
                        }
                        KtvHitAnimationViewV2 ktvHitAnimationViewV22 = ktvComponentMidiView.d;
                        if (ktvHitAnimationViewV22 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ktvHitAnimationViewV22, layoutParams);
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3e47, this);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ny__res_0x7f0a5d72);
        this.b = (KtvMidiViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evx);
        KtvHitAnimationViewV2 ktvHitAnimationViewV2 = (KtvHitAnimationViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evv);
        this.d = ktvHitAnimationViewV2;
        Intrinsics.checkNotNull(ktvHitAnimationViewV2);
        ktvHitAnimationViewV2.LIZIZ(this.k);
        KtvMidiHitDisplayView ktvMidiHitDisplayView = (KtvMidiHitDisplayView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evw);
        this.a = ktvMidiHitDisplayView;
        Intrinsics.checkNotNull(ktvMidiHitDisplayView);
        InterfaceC661320Pq3 strategy = this.k;
        ktvMidiHitDisplayView.getClass();
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        ktvMidiHitDisplayView.h = strategy;
        this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n00);
        KtvHitAnimationViewV2 ktvHitAnimationViewV22 = this.d;
        if (ktvHitAnimationViewV22 != null) {
            ktvHitAnimationViewV22.setAnimGap(0);
        }
        MidiSkinDressInfo midiSkinDressInfo = this.n;
        if (midiSkinDressInfo != null && (material = midiSkinDressInfo.getMaterial()) != null && (bg = material.getBg()) != null) {
            globalBg = bg.getGlobalBg();
        } else {
            globalBg = null;
        }
        this.r = globalBg;
        this.f6752t = "midi";
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x020c  */
    @Override // X.C0PXB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(X.C656340Pi1 r11, java.lang.Long r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView.p1(X.0Pi1, java.lang.Long, boolean):void");
    }
}
