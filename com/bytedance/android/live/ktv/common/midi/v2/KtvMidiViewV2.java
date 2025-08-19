package com.bytedance.android.live.ktv.common.midi.v2;

import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C653970PeC;
import X.C661500PqL;
import X.C661510PqM;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC656350Pi2;
import X.InterfaceC661320Pq3;
import X.InterfaceC661380Pq9;
import X.InterfaceC661600PqV;
import X.ViewTreeObserverOnGlobalLayoutListenerC661450PqG;
import Y.AConsumerS102S0100000_15;
import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.midi.KSongToneLinesView;
import com.bytedance.android.live.ktv.common.midi.v2.KtvMidiViewV2;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.BuoyMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvMidiViewV2 extends ConstraintLayout implements InterfaceC661380Pq9 {
    public final int A;
    public final TransmitHandler B;
    public ConstraintLayout C;
    public TextView D;
    public ImageView E;
    public View F;
    public float G;
    public final DecimalFormat H;
    public InterfaceC661320Pq3 I;

    /* renamed from: J, reason: collision with root package name */
    public int f5819J;
    public InterfaceC661600PqV K;
    public MidiSkinDressInfo L;
    public IImageModel M;
    public final ViewTreeObserverOnGlobalLayoutListenerC661450PqG N;
    public final C661510PqM a;
    public final boolean b;
    public long c;
    public InterfaceC656350Pi2 d;
    public Disposable e;
    public ValueAnimator f;
    public int g;
    public int h;
    public Integer i;
    public Disposable j;
    public long k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f5820m;
    public HSImageView n;
    public KSongToneLinesView o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final C661510PqM f5821t;
    public final int u;
    public int v;
    public AnimatorSet w;
    public AnimatorSet x;
    public boolean y;
    public final int z;

    public final DecimalFormat getDf() {
        return this.H;
    }

    @Override // X.InterfaceC661380Pq9
    public final void hide() {
        setVisibility(8);
    }

    @Override // X.InterfaceC661380Pq9
    public final void show() {
        setVisibility(0);
    }

    @Override // X.InterfaceC661380Pq9
    public final void detach() {
        this.d = null;
        this.I = null;
        TransmitHandler transmitHandler = this.B;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 0);
        }
        TransmitHandler transmitHandler2 = this.B;
        if (transmitHandler2 != null) {
            QmiHandler.removeMessages2(transmitHandler2, 1);
        }
    }

    public final boolean H1() {
        String dressId;
        MidiSkinDressInfo midiSkinDressInfo = this.L;
        String dressId2 = null;
        if (midiSkinDressInfo != null) {
            dressId = midiSkinDressInfo.getDressId();
        } else {
            dressId = null;
        }
        if (!TextUtils.isEmpty(dressId)) {
            MidiSkinDressInfo midiSkinDressInfo2 = this.L;
            if (midiSkinDressInfo2 != null) {
                dressId2 = midiSkinDressInfo2.getDressId();
            }
            if (!Intrinsics.areEqual(dressId2, "0")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Pair<Long, Long> getTimeRange() {
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.I;
        if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 1) {
            return new Pair<>(1000L, 2500L);
        }
        return new Pair<>(1360L, 3470L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.w;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    @Override // X.InterfaceC661380Pq9
    public final void LLJLIL() {
        Disposable disposable;
        InterfaceC656350Pi2 interfaceC656350Pi2 = this.d;
        if (interfaceC656350Pi2 != null) {
            Disposable disposable2 = this.j;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.j) != null) {
                disposable.dispose();
            }
            Observable<C653970PeC> observableBQ = interfaceC656350Pi2.bQ(this.c);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.j = observableBQ.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 88), 55), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(52), 55));
        }
    }

    @Override // X.InterfaceC661380Pq9
    public final void clear() {
        int iLJ;
        KSongToneLinesView kSongToneLinesView = this.o;
        if (kSongToneLinesView != null) {
            kSongToneLinesView.LIZ();
        }
        LLFZ(0.0f, this.h, 0.0f, false, false);
        this.G = -1.0f;
        this.f5819J = 1;
        E1(this.n);
        E1(this.l);
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119eec));
        }
        Integer num = this.i;
        if (num == null || num.intValue() != 0) {
            TextView textView2 = this.D;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.defaultFromStyle(0));
            }
            this.i = 0;
        }
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.I;
        if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 2) {
            ImageView imageView = this.E;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086dbf);
            }
            TextView textView3 = this.D;
            if (textView3 != null) {
                InterfaceC661320Pq3 interfaceC661320Pq32 = this.I;
                if (interfaceC661320Pq32 != null) {
                    iLJ = interfaceC661320Pq32.LL();
                } else {
                    iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d44);
                }
                textView3.setTextColor(iLJ);
                return;
            }
            return;
        }
        ImageView imageView2 = this.E;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f086dc4);
        }
        TextView textView4 = this.D;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
    }

    @Override // X.InterfaceC661380Pq9
    public final void K0(long j) {
        this.c = j;
    }

    @Override // X.InterfaceC661380Pq9
    public void setScoreInterval(long j) {
        this.k = j;
    }

    public static void E1(View view) {
        if (view != null) {
            view.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.v2.KtvMidiViewV2", "com_bytedance_android_live_ktv_common_midi_v2_KtvMidiViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPerformStrategy(InterfaceC661320Pq3 strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.I = strategy;
        TextView textView = this.D;
        if (textView != null) {
            textView.setTextColor(strategy.LL());
        }
        LJLLI(strategy.LJLLILLLL());
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PqF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.a.N);
            }
        }, 100L);
    }

    @Override // X.InterfaceC661380Pq9
    public final void LLJJIJI(long j) {
        Single<List<C653970PeC>> singleBW;
        Disposable disposable;
        this.c = j;
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.e) != null) {
            disposable.dispose();
        }
        InterfaceC656350Pi2 interfaceC656350Pi2 = this.d;
        if (interfaceC656350Pi2 != null) {
            InterfaceC661320Pq3 interfaceC661320Pq3 = this.I;
            if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 1) {
                singleBW = interfaceC656350Pi2.BW(j - 1000, 2500 + j);
                if (singleBW == null) {
                    return;
                }
            } else {
                singleBW = interfaceC656350Pi2.BW(j - 1360, 3470 + j);
                if (singleBW == null) {
                    return;
                }
            }
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.e = singleBW.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 4), 55), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(51), 55));
        }
    }

    @Override // X.InterfaceC661380Pq9
    public final void LJLLI(MidiSkinDressInfo midiSkinDressInfo) {
        int iLJ;
        IImageModel buoyTailing;
        IImageModel buoyBall;
        String toneLineStart;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        MidiSkinMaterial material2;
        BackgroundMaterial bg2;
        MidiSkinMaterial material3;
        BuoyMaterial buoy;
        MidiSkinMaterial material4;
        BuoyMaterial buoy2;
        this.L = midiSkinDressInfo;
        Pair<String, String> pairLJLLLLLL = null;
        toneLineEnd = null;
        toneLineEnd = null;
        String toneLineEnd = null;
        if (H1()) {
            ImageView imageView = this.l;
            MidiSkinDressInfo midiSkinDressInfo2 = this.L;
            if (midiSkinDressInfo2 != null && (material4 = midiSkinDressInfo2.getMaterial()) != null && (buoy2 = material4.getBuoy()) != null) {
                buoyTailing = buoy2.getBuoyTailing();
            } else {
                buoyTailing = null;
            }
            ImageUtil.LJ(imageView, buoyTailing, 0);
            ImageView imageView2 = this.f5820m;
            MidiSkinDressInfo midiSkinDressInfo3 = this.L;
            if (midiSkinDressInfo3 != null && (material3 = midiSkinDressInfo3.getMaterial()) != null && (buoy = material3.getBuoy()) != null) {
                buoyBall = buoy.getBuoyBall();
            } else {
                buoyBall = null;
            }
            ImageUtil.LJ(imageView2, buoyBall, 0);
            KSongToneLinesView kSongToneLinesView = this.o;
            if (kSongToneLinesView != null) {
                MidiSkinDressInfo midiSkinDressInfo4 = this.L;
                if (midiSkinDressInfo4 != null && (material2 = midiSkinDressInfo4.getMaterial()) != null && (bg2 = material2.getBg()) != null) {
                    toneLineStart = bg2.getToneLineStart();
                } else {
                    toneLineStart = null;
                }
                MidiSkinDressInfo midiSkinDressInfo5 = this.L;
                if (midiSkinDressInfo5 != null && (material = midiSkinDressInfo5.getMaterial()) != null && (bg = material.getBg()) != null) {
                    toneLineEnd = bg.getToneLineEnd();
                }
                kSongToneLinesView.o = TuplesKt.to(toneLineStart, toneLineEnd);
            }
        } else {
            InterfaceC661320Pq3 interfaceC661320Pq3 = this.I;
            if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 2) {
                ImageView imageView3 = this.l;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f086673);
                }
                KSongToneLinesView kSongToneLinesView2 = this.o;
                if (kSongToneLinesView2 != null) {
                    InterfaceC661320Pq3 interfaceC661320Pq32 = this.I;
                    if (interfaceC661320Pq32 != null) {
                        pairLJLLLLLL = interfaceC661320Pq32.LJLLLLLL();
                    }
                    kSongToneLinesView2.o = pairLJLLLLLL;
                }
            } else {
                ImageView imageView4 = this.l;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f086de6);
                }
                ImageView imageView5 = this.f5820m;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f086de5);
                }
                KSongToneLinesView kSongToneLinesView3 = this.o;
                if (kSongToneLinesView3 != null) {
                    kSongToneLinesView3.o = null;
                }
            }
        }
        TextView textView = this.D;
        if (textView != null) {
            InterfaceC661320Pq3 interfaceC661320Pq33 = this.I;
            if (interfaceC661320Pq33 != null) {
                iLJ = interfaceC661320Pq33.LL();
            } else {
                iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d44);
            }
            textView.setTextColor(iLJ);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMidiViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC661380Pq9
    public final void t1(int i, int i2) {
        this.g = i;
        this.h = i2;
        KSongToneLinesView kSongToneLinesView = this.o;
        if (kSongToneLinesView != null) {
            kSongToneLinesView.g = i;
            kSongToneLinesView.h = i2;
            kSongToneLinesView.f5813m = kSongToneLinesView.n / (i2 - i);
        }
    }

    public final void D1(long j, long j2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object layoutParams2;
        int width;
        long j3 = j2 + j;
        int width2 = getWidth();
        if (width2 == 0) {
            return;
        }
        ImageView imageView = this.f5820m;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            layoutParams2 = imageView2.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        }
        float f = (width2 * j) / j3;
        ImageView imageView3 = this.f5820m;
        if (imageView3 != null) {
            width = imageView3.getWidth();
        } else {
            width = 0;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart((int) (f - (width / 2)));
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginStart((int) (f - C1621630sBy.LIZIZ(55.0f)));
        }
        ImageView imageView4 = this.f5820m;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, marginLayoutParams);
        }
        ImageView imageView5 = this.l;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, marginLayoutParams2);
        }
    }

    @Override // X.InterfaceC661380Pq9
    public final void h1(InterfaceC656350Pi2 midiDataHolder, InterfaceC661320Pq3 strategy) {
        boolean z;
        Intrinsics.checkNotNullParameter(midiDataHolder, "midiDataHolder");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.d = midiDataHolder;
        this.I = strategy;
        if (strategy.LIZJ() == 2) {
            UIUtils.updateLayout(this.o, -3, -1);
            KSongToneLinesView kSongToneLinesView = this.o;
            if (kSongToneLinesView != null) {
                kSongToneLinesView.n = C1621630sBy.LIZJ(18.0f);
            }
            KSongToneLinesView kSongToneLinesView2 = this.o;
            if (kSongToneLinesView2 != null) {
                kSongToneLinesView2.d = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d65);
            }
        }
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.I;
        if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            KSongToneLinesView kSongToneLinesView3 = this.o;
            if (kSongToneLinesView3 != null) {
                kSongToneLinesView3.LJ(1000L, 2500L);
            }
            View view = this.F;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            KSongToneLinesView kSongToneLinesView4 = this.o;
            if (kSongToneLinesView4 != null) {
                kSongToneLinesView4.LJ(1360L, 3470L);
            }
            ConstraintLayout constraintLayout = this.C;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
        }
        InterfaceC661320Pq3 interfaceC661320Pq32 = this.I;
        if (interfaceC661320Pq32 != null && interfaceC661320Pq32.LLF()) {
            InterfaceC661320Pq3 interfaceC661320Pq33 = this.I;
            if (interfaceC661320Pq33 != null && interfaceC661320Pq33.LIZJ() == 2) {
                this.v = 0 - this.u;
            } else {
                this.v = C1621630sBy.LIZJ(19.0f) - this.u;
            }
        } else {
            this.v = 0 - this.u;
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PqE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.a.N);
            }
        }, 100L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initView topAdapter : ");
        sb.append(this.v);
        C661500PqL.LIZIZ("KtvMidiViewV2", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0PqG] */
    public KtvMidiViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 83));
        this.b = ((Boolean) C668970Q5s.LLJILJIL.getValue(null, C668970Q5s.LIZ[134])).booleanValue();
        this.g = 58;
        this.h = 90;
        this.k = C668970Q5s.LJJIIJ();
        this.f5821t = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 82));
        this.u = C1621630sBy.LIZJ(9.0f);
        this.v = C1621630sBy.LIZJ(14.0f);
        C1621630sBy.LIZJ(92.0f);
        this.z = C668970Q5s.LJJIJ();
        this.A = C668970Q5s.LJJIJIIJIL();
        this.G = -1.0f;
        this.H = new DecimalFormat("#0.0");
        this.f5819J = 1;
        this.N = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PqG
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                InterfaceC661320Pq3 interfaceC661320Pq3 = this.a.I;
                if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 1) {
                    this.a.D1(1000L, 2500L);
                } else {
                    this.a.D1(1360L, 3470L);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0Pq1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void LIZ(Message msg) {
                ObjectAnimator objectAnimatorOfFloat;
                ObjectAnimator objectAnimatorOfFloat2;
                IImageModel buoyAreaBg;
                MidiSkinMaterial material;
                BackgroundMaterial bg;
                AnimatorSet animatorSet;
                ObjectAnimator objectAnimatorOfFloat3;
                ObjectAnimator objectAnimatorOfFloat4;
                AnimatorSet animatorSet2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i2 = msg.what;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            final Ref.IntRef intRef = new Ref.IntRef();
                            Object obj = msg.obj;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                            intRef.element = ((Integer) obj).intValue();
                            C661500PqL.LIZIZ("KtvMidiViewV2", "tonePoint?.post");
                            final KtvMidiViewV2 ktvMidiViewV2 = this.a;
                            ImageView imageView = ktvMidiViewV2.f5820m;
                            if (imageView != null) {
                                TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0Pq5
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ValueAnimator valueAnimatorOfFloat;
                                        long jMax = 100;
                                        if (ktvMidiViewV2.p <= intRef.element) {
                                            jMax = Math.max((long) (Math.abs(r1 - r0) * 4.0f), 100L);
                                        }
                                        KtvMidiViewV2 ktvMidiViewV22 = ktvMidiViewV2;
                                        if (KtvSettingHelper.LJIJJLI()) {
                                            valueAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(ktvMidiViewV2.p, intRef.element);
                                        } else {
                                            valueAnimatorOfFloat = ValueAnimator.ofFloat(ktvMidiViewV2.p, intRef.element);
                                        }
                                        KtvMidiViewV2 ktvMidiViewV23 = ktvMidiViewV2;
                                        valueAnimatorOfFloat.setDuration(jMax);
                                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                        valueAnimatorOfFloat.setEvaluator(new C661540PqP());
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(ktvMidiViewV23, 2));
                                        ktvMidiViewV22.f = valueAnimatorOfFloat;
                                        ValueAnimator valueAnimator = ktvMidiViewV2.f;
                                        if (valueAnimator != null) {
                                            valueAnimator.start();
                                        }
                                        ktvMidiViewV2.p = intRef.element;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    final KtvMidiViewV2 ktvMidiViewV22 = this.a;
                    ktvMidiViewV22.y = false;
                    AnimatorSet animatorSet3 = ktvMidiViewV22.x;
                    if (animatorSet3 != null && animatorSet3.isRunning()) {
                        return;
                    }
                    AnimatorSet animatorSet4 = ktvMidiViewV22.w;
                    if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet2 = ktvMidiViewV22.w) != null) {
                        animatorSet2.cancel();
                    }
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(ktvMidiViewV22.l, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat3 = liveDegradeFpsAnimatorOfFloat;
                    } else {
                        objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(ktvMidiViewV22.l, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat3.setDuration(500L);
                    objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat2 = LiveDegradeFpsAnimator.ofFloat(ktvMidiViewV22.n, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat2.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat4 = liveDegradeFpsAnimatorOfFloat2;
                    } else {
                        objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(ktvMidiViewV22.n, (Property<HSImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat4.setDuration(500L);
                    objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                    InterfaceC661320Pq3 interfaceC661320Pq3 = ktvMidiViewV22.I;
                    if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 1) {
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        animatorSet5.playTogether(objectAnimatorOfFloat3);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.0PqN
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                KtvMidiViewV2.E1(ktvMidiViewV22.l);
                            }
                        });
                        ktvMidiViewV22.x = animatorSet5;
                        animatorSet5.start();
                        return;
                    }
                    AnimatorSet animatorSet6 = new AnimatorSet();
                    animatorSet6.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet6, new AnimatorListenerAdapter() { // from class: X.0PqC
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            KtvMidiViewV2.E1(ktvMidiViewV22.n);
                            KtvMidiViewV2.E1(ktvMidiViewV22.l);
                        }
                    });
                    ktvMidiViewV22.x = animatorSet6;
                    animatorSet6.start();
                    return;
                }
                KtvMidiViewV2 ktvMidiViewV23 = this.a;
                ktvMidiViewV23.y = true;
                AnimatorSet animatorSet7 = ktvMidiViewV23.w;
                if (animatorSet7 != null && animatorSet7.isRunning()) {
                    return;
                }
                AnimatorSet animatorSet8 = ktvMidiViewV23.x;
                if (animatorSet8 != null && animatorSet8.isRunning() && (animatorSet = ktvMidiViewV23.x) != null) {
                    animatorSet.cancel();
                }
                if (KtvSettingHelper.LJIJJLI()) {
                    LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat3 = LiveDegradeFpsAnimator.ofFloat(ktvMidiViewV23.l, "alpha", 0.0f, 1.0f);
                    liveDegradeFpsAnimatorOfFloat3.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                    objectAnimatorOfFloat = liveDegradeFpsAnimatorOfFloat3;
                } else {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(ktvMidiViewV23.l, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                }
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                if (KtvSettingHelper.LJIJJLI()) {
                    LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat4 = LiveDegradeFpsAnimator.ofFloat(ktvMidiViewV23.n, "alpha", 0.0f, 1.0f);
                    liveDegradeFpsAnimatorOfFloat4.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                    objectAnimatorOfFloat2 = liveDegradeFpsAnimatorOfFloat4;
                } else {
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(ktvMidiViewV23.n, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                }
                objectAnimatorOfFloat2.setDuration(500L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                InterfaceC661320Pq3 interfaceC661320Pq32 = ktvMidiViewV23.I;
                if (interfaceC661320Pq32 != null && interfaceC661320Pq32.LIZJ() == 1) {
                    AnimatorSet animatorSet9 = new AnimatorSet();
                    animatorSet9.playTogether(objectAnimatorOfFloat);
                    ktvMidiViewV23.w = animatorSet9;
                    InterfaceC661600PqV interfaceC661600PqV = ktvMidiViewV23.K;
                    if (interfaceC661600PqV != null && interfaceC661600PqV.LIZLLL()) {
                        ImageView imageView2 = ktvMidiViewV23.l;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                        }
                    } else {
                        KtvMidiViewV2.E1(ktvMidiViewV23.l);
                    }
                    AnimatorSet animatorSet10 = ktvMidiViewV23.w;
                    if (animatorSet10 == null) {
                        return;
                    }
                    animatorSet10.start();
                    return;
                }
                AnimatorSet animatorSet11 = new AnimatorSet();
                animatorSet11.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                ktvMidiViewV23.w = animatorSet11;
                InterfaceC661320Pq3 interfaceC661320Pq33 = ktvMidiViewV23.I;
                if (interfaceC661320Pq33 == null || (buoyAreaBg = interfaceC661320Pq33.LLFFF()) == null) {
                    MidiSkinDressInfo midiSkinDressInfo = ktvMidiViewV23.L;
                    if (midiSkinDressInfo != null && (material = midiSkinDressInfo.getMaterial()) != null && (bg = material.getBg()) != null) {
                        buoyAreaBg = bg.getBuoyAreaBg();
                    } else {
                        buoyAreaBg = null;
                    }
                }
                if (ktvMidiViewV23.b && buoyAreaBg != null && Intrinsics.areEqual(ktvMidiViewV23.M, buoyAreaBg)) {
                    C661510PqM c661510PqM = ktvMidiViewV23.a;
                    if (c661510PqM == null) {
                        return;
                    }
                    c661510PqM.onFinalImageSet("", null, null);
                    return;
                }
                ktvMidiViewV23.M = buoyAreaBg;
                if (ktvMidiViewV23.H1()) {
                    C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(ktvMidiViewV23.getContext());
                    c1615680s2NLJIIJJI.LJI = buoyAreaBg;
                    c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
                    c1615680s2NLJIIJJI.LJ = ktvMidiViewV23.a;
                    c1615680s2NLJIIJJI.LJFF(ktvMidiViewV23.n);
                    return;
                }
                InterfaceC661320Pq3 interfaceC661320Pq34 = ktvMidiViewV23.I;
                if (interfaceC661320Pq34 != null && interfaceC661320Pq34.LIZJ() == 2) {
                    C1615680s2N c1615680s2NLJIIJJI2 = C1615680s2N.LJIIJJI(ktvMidiViewV23.getContext());
                    c1615680s2NLJIIJJI2.LJII(C661580PqT.LIZJ);
                    c1615680s2NLJIIJJI2.LIZ(ImageView.ScaleType.CENTER_CROP);
                    c1615680s2NLJIIJJI2.LJ = ktvMidiViewV23.f5821t;
                    c1615680s2NLJIIJJI2.LJFF(ktvMidiViewV23.n);
                    return;
                }
                C1615680s2N c1615680s2NLJIIJJI3 = C1615680s2N.LJIIJJI(ktvMidiViewV23.getContext());
                c1615680s2NLJIIJJI3.LJII(C661980Pr7.LIZLLL);
                c1615680s2NLJIIJJI3.LIZ(ImageView.ScaleType.CENTER_CROP);
                c1615680s2NLJIIJJI3.LJ = ktvMidiViewV23.f5821t;
                c1615680s2NLJIIJJI3.LJFF(ktvMidiViewV23.n);
            }
        });
        QmiHandler.setName2(transmitHandler, "KtvMidiViewV2_<init>_animationHandler");
        this.B = transmitHandler;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3d99, this);
        this.n = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_b);
        this.f5820m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0tl_res_0x7f0aae8c);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0tm_res_0x7f0aae8d);
        this.o = (KSongToneLinesView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0tk_res_0x7f0aae8b);
        this.C = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ny__res_0x7f0a5d6f);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ny_);
        this.E = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ny9);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q___res_0x7f0a7231);
    }

    @Override // X.InterfaceC661380Pq9
    public final Pair<Float, Float> LLFZ(float f, float f2, float f3, boolean z, boolean z2) {
        int iLIZJ;
        boolean z3;
        boolean z4;
        TransmitHandler transmitHandler;
        boolean z5;
        int iLJ;
        boolean z6;
        Message messageObtainMessage;
        TransmitHandler transmitHandler2;
        Message messageObtainMessage2;
        TransmitHandler transmitHandler3;
        InterfaceC661600PqV interfaceC661600PqV;
        InterfaceC661600PqV interfaceC661600PqV2;
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.I;
        if (interfaceC661320Pq3 != null) {
            iLIZJ = interfaceC661320Pq3.LIZJ();
        } else {
            iLIZJ = -1;
        }
        if (iLIZJ != 1 || ((interfaceC661600PqV2 = this.K) != null && interfaceC661600PqV2.LIZLLL())) {
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC661320Pq3 interfaceC661320Pq32 = this.I;
        if (interfaceC661320Pq32 != null && interfaceC661320Pq32.LLF() && (interfaceC661600PqV = this.K) != null && interfaceC661600PqV.LIZIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        Message messageObtainMessage3 = null;
        if (z3 && !z) {
            if (f > 0.0f && f2 > 0.0f && Math.abs(f - f2) <= ((Number) KtvSettingHelper.LJLI.getValue()).intValue()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                if (!this.y) {
                    TransmitHandler transmitHandler4 = this.B;
                    if (transmitHandler4 != null) {
                        messageObtainMessage2 = transmitHandler4.obtainMessage(0);
                    } else {
                        messageObtainMessage2 = null;
                    }
                    TransmitHandler transmitHandler5 = this.B;
                    if (transmitHandler5 != null) {
                        QmiHandler.removeMessages2(transmitHandler5, 1);
                    }
                    if (messageObtainMessage2 != null && (transmitHandler3 = this.B) != null) {
                        transmitHandler3.sendMessageDelayed(messageObtainMessage2, 300L);
                    }
                }
            } else if (this.y) {
                TransmitHandler transmitHandler6 = this.B;
                if (transmitHandler6 != null) {
                    messageObtainMessage = transmitHandler6.obtainMessage(1);
                } else {
                    messageObtainMessage = null;
                }
                TransmitHandler transmitHandler7 = this.B;
                if (transmitHandler7 != null) {
                    QmiHandler.removeMessages2(transmitHandler7, 0);
                }
                if (messageObtainMessage != null && (transmitHandler2 = this.B) != null) {
                    transmitHandler2.sendMessageDelayed(messageObtainMessage, 300L);
                }
            }
        }
        if (z4) {
            ConstraintLayout constraintLayout = this.C;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            if (f3 > 0.0f && f3 != this.G && f3 != 0.0f) {
                this.G = f3;
                ConstraintLayout constraintLayout2 = this.C;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(0);
                }
                Integer num = this.i;
                if (num == null || 2 != num.intValue()) {
                    TextView textView = this.D;
                    if (textView != null) {
                        textView.setTypeface(Typeface.defaultFromStyle(2));
                    }
                    this.i = 2;
                }
                float f4 = this.G;
                if (((int) f4) >= 100) {
                    TextView textView2 = this.D;
                    if (textView2 != null) {
                        textView2.setText("100");
                    }
                } else {
                    TextView textView3 = this.D;
                    if (textView3 != null) {
                        textView3.setText(this.H.format(Float.valueOf(f4)));
                    }
                }
                ImageView imageView = this.E;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                TextView textView4 = this.D;
                if (textView4 != null) {
                    textView4.setBackground(null);
                }
                InterfaceC661320Pq3 interfaceC661320Pq33 = this.I;
                if (interfaceC661320Pq33 != null && interfaceC661320Pq33.LIZJ() == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    ImageView imageView2 = this.E;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f086dbf);
                    }
                    TextView textView5 = this.D;
                    if (textView5 != null) {
                        InterfaceC661320Pq3 interfaceC661320Pq34 = this.I;
                        if (interfaceC661320Pq34 != null) {
                            iLJ = interfaceC661320Pq34.LL();
                        } else {
                            iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d44);
                        }
                        textView5.setTextColor(iLJ);
                    }
                } else {
                    int i = this.f5819J;
                    if (i != 1) {
                        if (i == 2) {
                            if (this.G >= C668970Q5s.LJJI()) {
                                ImageView imageView3 = this.E;
                                if (imageView3 != null) {
                                    imageView3.setImageResource(R.drawable.__res_0x7f086dc0);
                                }
                                TextView textView6 = this.D;
                                if (textView6 != null) {
                                    textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062038));
                                }
                            } else {
                                ImageView imageView4 = this.E;
                                if (imageView4 != null) {
                                    imageView4.setImageResource(R.drawable.__res_0x7f086dc2);
                                }
                                TextView textView7 = this.D;
                                if (textView7 != null) {
                                    textView7.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
                                }
                            }
                        }
                    } else if (this.G >= C668970Q5s.LJJI()) {
                        ImageView imageView5 = this.E;
                        if (imageView5 != null) {
                            imageView5.setImageResource(R.drawable.__res_0x7f086dc1);
                        }
                        TextView textView8 = this.D;
                        if (textView8 != null) {
                            textView8.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062038));
                        }
                    } else {
                        ImageView imageView6 = this.E;
                        if (imageView6 != null) {
                            imageView6.setImageResource(R.drawable.__res_0x7f086dbf);
                        }
                        TextView textView9 = this.D;
                        if (textView9 != null) {
                            textView9.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
                        }
                    }
                }
            }
        } else if (!z2) {
            E1(this.C);
        }
        int i2 = this.r % this.z;
        this.r = i2 + 1;
        if (i2 == 0 && getVisibility() == 0) {
            if (f >= this.g && f <= this.h) {
                this.s = 0;
            } else {
                int i3 = this.s + 1;
                this.s = i3;
                if (i3 < this.A) {
                    return new Pair<>(Float.valueOf(C1621630sBy.LIZJ(92.0f)), Float.valueOf(this.q));
                }
            }
            KSongToneLinesView kSongToneLinesView = this.o;
            Intrinsics.checkNotNull(kSongToneLinesView);
            int iLJFF = kSongToneLinesView.LJFF((int) f2) + this.v;
            this.q = iLJFF;
            ValueAnimator valueAnimator = this.f;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && this.p != iLJFF) {
                TransmitHandler transmitHandler8 = this.B;
                if (transmitHandler8 != null && (messageObtainMessage3 = transmitHandler8.obtainMessage(3)) != null) {
                    messageObtainMessage3.obj = Integer.valueOf(this.q);
                }
                TransmitHandler transmitHandler9 = this.B;
                if (transmitHandler9 != null) {
                    QmiHandler.removeMessages2(transmitHandler9, 3);
                }
                if (messageObtainMessage3 != null && (transmitHandler = this.B) != null) {
                    transmitHandler.sendMessage(messageObtainMessage3);
                }
            }
            return new Pair<>(Float.valueOf(C1621630sBy.LIZJ(92.0f)), Float.valueOf(this.q));
        }
        return new Pair<>(Float.valueOf(C1621630sBy.LIZJ(92.0f)), Float.valueOf(this.q));
    }
}
