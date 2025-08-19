package com.bytedance.android.live.ktv.common.midi.v2;

import X.C0PX2;
import X.C0XNL;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C656340Pi1;
import X.C661500PqL;
import X.C661540PqP;
import X.C661970Pr6;
import X.C661980Pr7;
import X.C668970Q5s;
import X.InterfaceC656350Pi2;
import X.InterfaceC661380Pq9;
import X.InterfaceC661590PqU;
import X.InterfaceC661660Pqb;
import X.InterfaceC661870Pqw;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.midi.KtvMidiHitDisplayView;
import com.bytedance.android.live.ktv.common.midi.v2.KtvRoomMidiViewV2;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.text.DecimalFormat;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvRoomMidiViewV2 extends C0PX2 {
    public final boolean c;
    public final float d;
    public ImageView e;
    public KtvMidiHitDisplayView f;
    public TextView g;
    public KtvMidiViewV2 h;
    public KtvHitAnimationViewV2 i;
    public TextView j;
    public HSImageView k;
    public Animator l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f5822m;
    public float n;
    public long o;
    public int p;
    public final int q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f5823t;
    public final C661970Pr6 u;
    public MidiSkinDressInfo v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvRoomMidiViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, false, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0PX2
    public final void D1() {
    }

    @Override // X.C0PX2
    public final void I1(long j, long j2) {
    }

    @Override // X.C0PX2
    public final void onResume() {
    }

    @Override // X.C0PX2
    public void setConfig(MidiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    private final InterfaceC661590PqU getMidiHit() {
        return this.i;
    }

    private final InterfaceC661660Pqb getMidiHitDisplay() {
        return this.f;
    }

    private final InterfaceC661380Pq9 getMidiLine() {
        return this.h;
    }

    public final boolean getEnableFontScale() {
        return this.c;
    }

    public final boolean L1() {
        String dressId;
        MidiSkinDressInfo midiSkinDressInfo = this.v;
        String dressId2 = null;
        if (midiSkinDressInfo != null) {
            dressId = midiSkinDressInfo.getDressId();
        } else {
            dressId = null;
        }
        if (!TextUtils.isEmpty(dressId)) {
            MidiSkinDressInfo midiSkinDressInfo2 = this.v;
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

    @Override // X.C0PX2
    public final void g8() {
        Animator animator;
        Animator animator2;
        Animator animator3 = this.l;
        if (animator3 != null && animator3.isRunning() && (animator2 = this.l) != null) {
            animator2.cancel();
        }
        Animator animator4 = this.f5822m;
        if (animator4 != null && animator4.isRunning() && (animator = this.f5822m) != null) {
            animator.cancel();
        }
        this.s = false;
        HSImageView hSImageView = this.k;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // X.C0PX2
    public final void onDetach() {
        reset();
        KtvHitAnimationViewV2 ktvHitAnimationViewV2 = this.i;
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
        KtvMidiHitDisplayView ktvMidiHitDisplayView = this.f;
        if (ktvMidiHitDisplayView != null) {
            ktvMidiHitDisplayView.onDetach();
        }
        InterfaceC661380Pq9 midiLine = getMidiLine();
        if (midiLine != null) {
            midiLine.detach();
        }
        C661970Pr6 c661970Pr6 = this.u;
        if (c661970Pr6 != null) {
            c661970Pr6.clear();
        }
        setVisibility(8);
    }

    @Override // X.C0PX2
    public final void reset() {
        Animator animator;
        Animator animator2;
        TextView textView = this.j;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText("评分");
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086dee);
        }
        this.s = false;
        this.n = 0.0f;
        InterfaceC661380Pq9 midiLine = getMidiLine();
        if (midiLine != null) {
            midiLine.clear();
        }
        this.p = -1;
        this.f5823t = 0;
        Animator animator3 = this.l;
        if (animator3 != null && animator3.isRunning() && (animator2 = this.l) != null) {
            animator2.cancel();
        }
        Animator animator4 = this.f5822m;
        if (animator4 != null && animator4.isRunning() && (animator = this.f5822m) != null) {
            animator.cancel();
        }
        HSImageView hSImageView = this.k;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // X.C0PX2
    public final void H1(InterfaceC656350Pi2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC661380Pq9 midiLine = getMidiLine();
        if (midiLine != null) {
            midiLine.h1(model, this.u);
        }
        InterfaceC661380Pq9 midiLine2 = getMidiLine();
        if (midiLine2 != null) {
            midiLine2.setScoreInterval(C668970Q5s.LJJIIJ());
        }
    }

    @Override // X.C0PX2
    public final void V2(long j) {
        InterfaceC661380Pq9 midiLine = getMidiLine();
        if (midiLine != null) {
            midiLine.show();
        }
        InterfaceC661380Pq9 midiLine2 = getMidiLine();
        if (midiLine2 != null) {
            midiLine2.LLJJIJI(j);
        }
    }

    @Override // X.C0PX2
    public final void xa(Pair<Integer, Integer> pair) {
        InterfaceC661380Pq9 midiLine;
        if (pair != null && (midiLine = getMidiLine()) != null) {
            midiLine.t1(pair.getFirst().intValue(), pair.getSecond().intValue());
        }
    }

    public final void P1(boolean z) {
        int i;
        TextView textView = this.j;
        if (textView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
        if (z) {
            InterfaceC661380Pq9 midiLine = getMidiLine();
            if (midiLine != null) {
                midiLine.show();
                return;
            }
            return;
        }
        InterfaceC661380Pq9 midiLine2 = getMidiLine();
        if (midiLine2 == null) {
            return;
        }
        midiLine2.hide();
    }

    public final void Q1(C656340Pi1 scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        int i = this.p;
        int i2 = scoreInfo.LJ;
        if (((i != i2 && scoreInfo.LIZLLL > 0.0f && i2 >= 0) || scoreInfo.LJII) && scoreInfo.LIZLLL == 0.0f && scoreInfo.LJII) {
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119eec));
            }
            InterfaceC661380Pq9 midiLine = getMidiLine();
            if (midiLine != null) {
                midiLine.clear();
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.v2.KtvRoomMidiViewV2", "com_bytedance_android_live_ktv_common_midi_v2_KtvRoomMidiViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0PX2
    public final void LJLLI(MidiSkinDressInfo midiSkinDressInfo) {
        MidiSkinDressInfo midiSkinDressInfo2;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        IImageModel scoreboardBg;
        IImageModel scoreboardBg2;
        MidiSkinMaterial material2;
        BackgroundMaterial bg2;
        this.v = midiSkinDressInfo;
        this.u.LJLLI(midiSkinDressInfo);
        InterfaceC661380Pq9 midiLine = getMidiLine();
        if (midiLine != null) {
            midiLine.LJLLI(midiSkinDressInfo);
        }
        if (L1() && this.n > this.d && (midiSkinDressInfo2 = this.v) != null && (material = midiSkinDressInfo2.getMaterial()) != null && (bg = material.getBg()) != null && (scoreboardBg = bg.getScoreboardBg()) != null && scoreboardBg.isValid()) {
            ImageView imageView = this.e;
            MidiSkinDressInfo midiSkinDressInfo3 = this.v;
            if (midiSkinDressInfo3 != null && (material2 = midiSkinDressInfo3.getMaterial()) != null && (bg2 = material2.getBg()) != null) {
                scoreboardBg2 = bg2.getScoreboardBg();
            } else {
                scoreboardBg2 = null;
            }
            ImageUtil.LJ(imageView, scoreboardBg2, 0);
        }
    }

    public final void T1(boolean z) {
        ImageView imageView = this.e;
        if (imageView == null) {
            return;
        }
        if (z) {
            Intrinsics.checkNotNull(imageView);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.k, (Property<HSImageView, Float>) View.TRANSLATION_X, 0.0f, 0 - imageView.getX());
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.07f, 0.0f, 0.43f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Pq8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    IImageModel scoreboardBg;
                    MidiSkinMaterial material;
                    BackgroundMaterial bg;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.L1()) {
                        KtvRoomMidiViewV2 ktvRoomMidiViewV2 = this.a;
                        ImageView imageView2 = ktvRoomMidiViewV2.e;
                        MidiSkinDressInfo midiSkinDressInfo = ktvRoomMidiViewV2.v;
                        if (midiSkinDressInfo != null && (material = midiSkinDressInfo.getMaterial()) != null && (bg = material.getBg()) != null) {
                            scoreboardBg = bg.getScoreboardBg();
                        } else {
                            scoreboardBg = null;
                        }
                        ImageUtil.LJ(imageView2, scoreboardBg, 0);
                    } else {
                        ImageView imageView3 = this.a.e;
                        if (imageView3 != null) {
                            imageView3.setImageResource(R.drawable.__res_0x7f086ded);
                        }
                    }
                    super.onAnimationStart(animation);
                }
            });
            objectAnimatorOfFloat.start();
            return;
        }
        Intrinsics.checkNotNull(imageView);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.k, (Property<HSImageView, Float>) View.TRANSLATION_X, 0.0f, 0 - imageView.getX());
        objectAnimatorOfFloat2.setDuration(500L);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.07f, 0.0f, 0.43f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0PqJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ImageView imageView2 = this.a.e;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f086dee);
                }
                super.onAnimationStart(animation);
            }
        });
        objectAnimatorOfFloat2.start();
    }

    @Override // X.C0PX2
    public final void E1(C656340Pi1 scoreInfo, Long l) {
        Pair<Float, Float> pair;
        InterfaceC661590PqU midiHit;
        int iIntValue;
        Animator animator;
        Animator animator2;
        IImageModel globalBg;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        InterfaceC661380Pq9 midiLine;
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        if (l != null && (midiLine = getMidiLine()) != null) {
            midiLine.K0(l.longValue());
        }
        InterfaceC661380Pq9 midiLine2 = getMidiLine();
        if (midiLine2 == null || (pair = midiLine2.LLFZ(scoreInfo.LIZ, scoreInfo.LIZIZ, 0.0f, scoreInfo.LJII, false)) == null) {
            pair = new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        int i = this.p;
        int i2 = scoreInfo.LJ;
        if ((i != i2 && scoreInfo.LIZLLL > 0.0f && i2 >= 0) || scoreInfo.LJII) {
            Integer num = scoreInfo.LJFF;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i3 = scoreInfo.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showHitAnimation hitType ");
            sb.append(iIntValue);
            sb.append(" comboCount ");
            sb.append(i3);
            C661500PqL.LIZIZ("KtvRoomMidiViewV2", StringBuilderCache.release(sb));
            if (iIntValue == 3) {
                if (!this.s && i3 >= C668970Q5s.LJIL()) {
                    this.s = true;
                }
            } else if (iIntValue != 3 && this.s && i3 < C668970Q5s.LJIL()) {
                this.s = false;
            }
            InterfaceC661660Pqb midiHitDisplay = getMidiHitDisplay();
            if (midiHitDisplay != null) {
                midiHitDisplay.LLLILZJ(iIntValue, i3, this.s);
            }
            if (this.s) {
                Animator animator3 = this.l;
                if ((animator3 == null || !animator3.isRunning()) && ((animator2 = this.f5822m) == null || !animator2.isRunning())) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.k, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(500L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0PqR
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Animator animator4 = this.a.f5822m;
                            if (animator4 != null) {
                                animator4.start();
                            }
                        }
                    });
                    this.l = objectAnimatorOfFloat;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.k, (Property<HSImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat2.setDuration(500L);
                    objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0PqO
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Animator animator4;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            KtvRoomMidiViewV2 ktvRoomMidiViewV2 = this.a;
                            if (ktvRoomMidiViewV2.s && (animator4 = ktvRoomMidiViewV2.l) != null) {
                                animator4.start();
                            }
                        }
                    });
                    this.f5822m = objectAnimatorOfFloat2;
                    if (L1()) {
                        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
                        MidiSkinDressInfo midiSkinDressInfo = this.v;
                        if (midiSkinDressInfo != null && (material = midiSkinDressInfo.getMaterial()) != null && (bg = material.getBg()) != null) {
                            globalBg = bg.getGlobalBg();
                        } else {
                            globalBg = null;
                        }
                        c1615680s2NLJIIJJI.LJI = globalBg;
                        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
                        c1615680s2NLJIIJJI.LJ = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 84));
                        c1615680s2NLJIIJJI.LJFF(this.k);
                    } else {
                        C1615680s2N c1615680s2NLJIIJJI2 = C1615680s2N.LJIIJJI(getContext());
                        c1615680s2NLJIIJJI2.LJII(C661980Pr7.LIZIZ);
                        c1615680s2NLJIIJJI2.LIZ(ImageView.ScaleType.CENTER_CROP);
                        c1615680s2NLJIIJJI2.LJ = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 85));
                        c1615680s2NLJIIJJI2.LJFF(this.k);
                    }
                }
            } else {
                Animator animator4 = this.l;
                if ((animator4 != null && animator4.isRunning()) || ((animator = this.f5822m) != null && animator.isRunning())) {
                    Animator animator5 = this.l;
                    if (animator5 != null) {
                        animator5.end();
                    }
                    Animator animator6 = this.f5822m;
                    if (animator6 != null) {
                        animator6.end();
                    }
                }
            }
            float f = this.n;
            float f2 = scoreInfo.LIZLLL;
            final boolean z = scoreInfo.LJII;
            if (f2 == 0.0f && z) {
                TextView textView = this.g;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119eec));
                }
                InterfaceC661380Pq9 midiLine3 = getMidiLine();
                if (midiLine3 != null) {
                    midiLine3.clear();
                }
            }
            if (f != f2 && f2 > 0.0f) {
                float f3 = this.n;
                float f4 = this.d;
                if (f3 < f4 && f2 >= f4) {
                    T1(true);
                }
                float f5 = this.d;
                if (f >= f5 && f2 < f5) {
                    T1(false);
                }
                this.n = f2;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.g, (Property<TextView, Float>) View.SCALE_X, 1.0f, 1.3f);
                objectAnimatorOfFloat3.setDuration(280L);
                objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.g, (Property<TextView, Float>) View.SCALE_Y, 1.0f, 1.3f);
                objectAnimatorOfFloat4.setDuration(280L);
                objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.g, (Property<TextView, Float>) View.SCALE_X, 1.3f, 1.0f);
                objectAnimatorOfFloat5.setStartDelay(480L);
                objectAnimatorOfFloat5.setDuration(120L);
                objectAnimatorOfFloat5.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.g, (Property<TextView, Float>) View.SCALE_Y, 1.3f, 1.0f);
                objectAnimatorOfFloat6.setStartDelay(480L);
                objectAnimatorOfFloat6.setDuration(120L);
                objectAnimatorOfFloat6.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
                valueAnimatorOfFloat.setDuration(280L);
                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat.setEvaluator(new C661540PqP());
                final DecimalFormat decimalFormat = new DecimalFormat("#.#");
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0PhY
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        TextView textView2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        String str = decimalFormat.format(Float.valueOf(fFloatValue));
                        if ((fFloatValue > 0.0f || (fFloatValue == 0.0f && z)) && (textView2 = this.g) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append((char) 20998);
                            textView2.setText(StringBuilderCache.release(sb2));
                        }
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, valueAnimatorOfFloat);
                animatorSet.start();
            }
            this.p = scoreInfo.LJ;
            Integer num2 = scoreInfo.LJFF;
            if (num2 != null && num2.intValue() > 0) {
                Integer num3 = scoreInfo.LJFF;
                Intrinsics.checkNotNull(num3);
                this.f5823t = num3.intValue();
            }
        }
        float f6 = scoreInfo.LIZ;
        if (f6 > 0.0f) {
            float f7 = scoreInfo.LIZIZ;
            if (f7 > 0.0f && Math.abs(f6 - f7) <= this.r) {
                InterfaceC661380Pq9 midiLine4 = getMidiLine();
                if (midiLine4 != null) {
                    midiLine4.LLJLIL();
                }
                long j = this.o % this.q;
                this.o = 1 + j;
                if (j == 0 && (midiHit = getMidiHit()) != null) {
                    midiHit.LIZ(pair.getFirst().floatValue(), pair.getSecond().floatValue(), Integer.valueOf(this.f5823t), 1, this.s);
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KtvRoomMidiViewV2(Context context, AttributeSet attributeSet, boolean z, int i) {
        int i2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.c = z;
        this.d = C668970Q5s.LJJI();
        this.p = -1;
        this.q = C668970Q5s.LJJIIZI();
        this.r = C668970Q5s.LJJIJIIJI();
        C661970Pr6 c661970Pr6 = new C661970Pr6();
        this.u = c661970Pr6;
        if (z) {
            i2 = R.layout.__res_0x7f0d3e4e;
        } else {
            i2 = R.layout.__res_0x7f0d3e4d;
        }
        LayoutInflater.from(context).inflate(i2, this);
        this.h = (KtvMidiViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_c);
        this.i = (KtvHitAnimationViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kom);
        KtvMidiHitDisplayView ktvMidiHitDisplayView = (KtvMidiHitDisplayView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.koo);
        this.f = ktvMidiHitDisplayView;
        Intrinsics.checkNotNull(ktvMidiHitDisplayView);
        ktvMidiHitDisplayView.getClass();
        ktvMidiHitDisplayView.h = c661970Pr6;
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_a);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q___res_0x7f0a7234);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2b);
        this.k = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n00);
        InterfaceC661590PqU midiHit = getMidiHit();
        if (midiHit != null) {
            midiHit.LIZIZ(c661970Pr6);
        }
        InterfaceC661590PqU midiHit2 = getMidiHit();
        if (midiHit2 != null) {
            midiHit2.setAnimGap(0);
        }
    }
}
