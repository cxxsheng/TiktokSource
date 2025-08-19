package com.bytedance.android.live.ktv.common.midi;

import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C653970PeC;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.midi.KtvMidiView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvMidiView extends RelativeLayout {
    public Map<Integer, View> a;
    public long b;
    public InterfaceC656350Pi2 c;
    public Disposable d;
    public ValueAnimator e;
    public int f;
    public int g;
    public Disposable h;
    public long i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5815m;
    public final int n;
    public final int o;
    public final int p;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void LIZLLL() {
        Disposable disposable;
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        InterfaceC656350Pi2 interfaceC656350Pi2 = this.c;
        if (interfaceC656350Pi2 != null) {
            Observable<C653970PeC> observableBQ = interfaceC656350Pi2.bQ(this.b);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.h = observableBQ.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 87), 54), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(50), 54));
        }
    }

    public final void setScoreInterval(long j) {
        this.i = j;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.KtvMidiView", "com_bytedance_android_live_ktv_common_midi_KtvMidiView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(long j) {
        Single<List<C653970PeC>> singleBW;
        Disposable disposable;
        this.b = j;
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        InterfaceC656350Pi2 interfaceC656350Pi2 = this.c;
        if (interfaceC656350Pi2 == null || (singleBW = interfaceC656350Pi2.BW(j - 800, 4000 + j)) == null) {
            return;
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.d = singleBW.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 3), 54), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(49), 54));
    }

    public final int LIZJ(float f) {
        int i = this.l % this.o;
        this.l = i + 1;
        if (i == 0 && getVisibility() == 0) {
            if (f >= this.f && f <= this.g) {
                this.f5815m = 0;
            } else {
                int i2 = this.f5815m + 1;
                this.f5815m = i2;
                if (i2 < this.p) {
                    return this.k;
                }
            }
            final int iLJFF = ((KSongToneLinesView) LIZ(R.id._0tk_res_0x7f0aae8b)).LJFF((int) f) - this.n;
            this.k = iLJFF;
            TimonTransmit.android_view_View_post(LIZ(R.id._0tl_res_0x7f0aae8c), new Runnable() { // from class: X.0Phz
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    ObjectAnimator objectAnimatorOfFloat;
                    ValueAnimator valueAnimator = this.a.e;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        return;
                    }
                    KtvMidiView ktvMidiView = this.a;
                    if (ktvMidiView.j == iLJFF) {
                        return;
                    }
                    if (KtvSettingHelper.LJIIJJI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(this.a.LIZ(R.id._0tl_res_0x7f0aae8c), "translationX", this.a.j, iLJFF);
                        liveDegradeFpsAnimatorOfFloat.setFpsConfig(2);
                        objectAnimatorOfFloat = liveDegradeFpsAnimatorOfFloat;
                    } else {
                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a.LIZ(R.id._0tl_res_0x7f0aae8c), "translationY", this.a.j, iLJFF);
                    }
                    ktvMidiView.e = objectAnimatorOfFloat;
                    KtvMidiView ktvMidiView2 = this.a;
                    if (ktvMidiView2.j > iLJFF) {
                        ValueAnimator valueAnimator2 = ktvMidiView2.e;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(100L);
                        }
                    } else {
                        ValueAnimator valueAnimator3 = ktvMidiView2.e;
                        if (valueAnimator3 != null) {
                            valueAnimator3.setDuration(Math.max((long) (Math.abs(r1 - r0) * 4.0f), 100L));
                        }
                    }
                    ValueAnimator valueAnimator4 = this.a.e;
                    if (valueAnimator4 != null) {
                        valueAnimator4.start();
                    }
                    this.a.j = iLJFF;
                }
            });
            return iLJFF;
        }
        return this.k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvMidiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.f = 58;
        this.g = 90;
        this.i = ((Number) C668970Q5s.LLILZLL.getValue(null, C668970Q5s.LIZ[128])).longValue();
        this.n = C1621630sBy.LIZJ(5.0f);
        this.o = C668970Q5s.LJJIJ();
        this.p = C668970Q5s.LJJIJIIJIL();
        RelativeLayout.inflate(context, R.layout.__res_0x7f0d3d98, this);
        ((KSongToneLinesView) LIZ(R.id._0tk_res_0x7f0aae8b)).LJ(800L, 4000L);
    }
}
