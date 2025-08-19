package com.bytedance.android.live.ktv.common.midi;

import X.C0XNL;
import X.C1615680s2N;
import X.C661500PqL;
import X.C661980Pr7;
import X.InterfaceC661320Pq3;
import X.InterfaceC661660Pqb;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class KtvMidiHitDisplayView extends ConstraintLayout implements InterfaceC661660Pqb {
    public HSImageView a;
    public HSImageView b;
    public TextView c;
    public TextView d;
    public AnimatorSet e;
    public AnimatorSet f;
    public HSImageView g;
    public InterfaceC661320Pq3 h;
    public final CompositeDisposable i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, android.animation.AnimatorSet] */
    @Override // X.InterfaceC661660Pqb
    public final void LLLILZJ(int i, int i2, boolean z) {
        String strLLD;
        int i3;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        int i4;
        ObjectAnimator objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6;
        ObjectAnimator objectAnimatorOfFloat7;
        ObjectAnimator objectAnimatorOfFloat8;
        ObjectAnimator objectAnimatorOfFloat9;
        ObjectAnimator objectAnimatorOfFloat10;
        int i5;
        ObjectAnimator objectAnimatorOfFloat11;
        ObjectAnimator objectAnimatorOfFloat12;
        ObjectAnimator objectAnimatorOfFloat13;
        ObjectAnimator objectAnimatorOfFloat14;
        TextView textView;
        ObjectAnimator objectAnimatorOfFloat15;
        ObjectAnimator objectAnimatorOfFloat16;
        ObjectAnimator objectAnimatorOfFloat17;
        ObjectAnimator objectAnimatorOfFloat18;
        ObjectAnimator objectAnimatorOfFloat19;
        ObjectAnimator objectAnimatorOfFloat20;
        ObjectAnimator objectAnimatorOfFloat21;
        ObjectAnimator objectAnimatorOfFloat22;
        ObjectAnimator objectAnimatorOfFloat23;
        ObjectAnimator objectAnimatorOfFloat24;
        ObjectAnimator objectAnimatorOfFloat25;
        ObjectAnimator objectAnimatorOfFloat26;
        ObjectAnimator objectAnimatorOfFloat27;
        ObjectAnimator objectAnimatorOfFloat28;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showHitAnimation hitType ");
        sb.append(i);
        sb.append(" comboCount ");
        sb.append(i2);
        sb.append("  isAdvanced ");
        sb.append(z);
        C661500PqL.LIZIZ("KtvRoomMidiHitDisplayView", StringBuilderCache.release(sb));
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.h;
        if (interfaceC661320Pq3 == null || (strLLD = interfaceC661320Pq3.LLD(i, z)) == null) {
            return;
        }
        InterfaceC661320Pq3 interfaceC661320Pq32 = this.h;
        String strLJZL = interfaceC661320Pq32 != null ? interfaceC661320Pq32.LJZL() : null;
        if (i == 1 || i == 2) {
            AnimatorSet animatorSet = this.e;
            if (animatorSet == null || !animatorSet.isRunning()) {
                AnimatorSet animatorSet2 = this.f;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    ObjectAnimator objectAnimatorOfFloat29 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat29.setDuration(200L);
                    objectAnimatorOfFloat29.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f));
                    ObjectAnimator objectAnimatorOfFloat30 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_X, 1.6f, 1.0f);
                    objectAnimatorOfFloat30.setDuration(200L);
                    objectAnimatorOfFloat30.setInterpolator(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
                    ObjectAnimator objectAnimatorOfFloat31 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_Y, 1.6f, 1.0f);
                    objectAnimatorOfFloat31.setDuration(200L);
                    objectAnimatorOfFloat31.setInterpolator(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
                    ObjectAnimator objectAnimatorOfFloat32 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat32.setDuration(200L);
                    objectAnimatorOfFloat32.setStartDelay(1500L);
                    objectAnimatorOfFloat32.setInterpolator(new LinearInterpolator());
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? animatorSet3 = new AnimatorSet();
                    animatorSet3.playTogether(objectAnimatorOfFloat31, objectAnimatorOfFloat30, objectAnimatorOfFloat29, objectAnimatorOfFloat32);
                    objectRef.element = animatorSet3;
                    C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
                    c1615680s2NLJIIJJI.LJII(strLLD);
                    c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.FIT_CENTER);
                    c1615680s2NLJIIJJI.LJ = C661500PqL.LIZ(this, new ALambdaS540S0200000_15(this, (KtvMidiHitDisplayView) objectRef, (Ref.ObjectRef<AnimatorSet>) 4));
                    c1615680s2NLJIIJJI.LJFF(this.b);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            InterfaceC661320Pq3 interfaceC661320Pq33 = this.h;
            Intrinsics.checkNotNull(interfaceC661320Pq33);
            interfaceC661320Pq33.LLFII();
            InterfaceC661320Pq3 interfaceC661320Pq34 = this.h;
            Intrinsics.checkNotNull(interfaceC661320Pq34);
            if (i2 >= interfaceC661320Pq34.LJLLJ()) {
                if (strLJZL == null) {
                    strLJZL = getPerfectBg();
                }
                if (this.d != null && (textView = this.c) != null && this.g != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('x');
                    sb2.append(i2);
                    textView.setText(StringBuilderCache.release(sb2));
                    TextView textView2 = this.d;
                    if (textView2 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('x');
                        sb3.append(i2);
                        textView2.setText(StringBuilderCache.release(sb3));
                    }
                    TextView textView3 = this.c;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    TextView textView4 = this.d;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(this.c, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat15 = liveDegradeFpsAnimatorOfFloat;
                    } else {
                        objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat15.setStartDelay(400L);
                    objectAnimatorOfFloat15.setDuration(300L);
                    objectAnimatorOfFloat15.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat2 = LiveDegradeFpsAnimator.ofFloat(this.c, "scaleX", 2.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat2.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat16 = liveDegradeFpsAnimatorOfFloat2;
                    } else {
                        objectAnimatorOfFloat16 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.SCALE_X, 2.0f, 1.0f);
                    }
                    objectAnimatorOfFloat16.setStartDelay(400L);
                    objectAnimatorOfFloat16.setDuration(300L);
                    objectAnimatorOfFloat16.setInterpolator(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat3 = LiveDegradeFpsAnimator.ofFloat(this.c, "scaleY", 2.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat3.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat17 = liveDegradeFpsAnimatorOfFloat3;
                    } else {
                        objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.SCALE_Y, 2.0f, 1.0f);
                    }
                    objectAnimatorOfFloat17.setStartDelay(400L);
                    objectAnimatorOfFloat17.setDuration(300L);
                    objectAnimatorOfFloat17.setInterpolator(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat4 = LiveDegradeFpsAnimator.ofFloat(this.c, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat4.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat18 = liveDegradeFpsAnimatorOfFloat4;
                    } else {
                        objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat18.setStartDelay(1800L);
                    objectAnimatorOfFloat18.setDuration(200L);
                    objectAnimatorOfFloat18.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat5 = LiveDegradeFpsAnimator.ofFloat(this.d, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat5.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat19 = liveDegradeFpsAnimatorOfFloat5;
                    } else {
                        objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(this.d, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat19.setStartDelay(700L);
                    objectAnimatorOfFloat19.setDuration(300L);
                    objectAnimatorOfFloat19.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat6 = LiveDegradeFpsAnimator.ofFloat(this.d, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat6.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat20 = liveDegradeFpsAnimatorOfFloat6;
                    } else {
                        objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(this.d, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat20.setStartDelay(700L);
                    objectAnimatorOfFloat20.setDuration(300L);
                    objectAnimatorOfFloat20.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat7 = LiveDegradeFpsAnimator.ofFloat(this.d, "scaleX", 2.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat7.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat21 = liveDegradeFpsAnimatorOfFloat7;
                    } else {
                        objectAnimatorOfFloat21 = ObjectAnimator.ofFloat(this.d, (Property<TextView, Float>) View.SCALE_X, 2.0f, 1.0f);
                    }
                    objectAnimatorOfFloat21.setStartDelay(700L);
                    objectAnimatorOfFloat21.setDuration(300L);
                    objectAnimatorOfFloat21.setInterpolator(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat8 = LiveDegradeFpsAnimator.ofFloat(this.d, "scaleY", 2.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat8.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat22 = liveDegradeFpsAnimatorOfFloat8;
                    } else {
                        objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(this.d, (Property<TextView, Float>) View.SCALE_Y, 2.0f, 1.0f);
                    }
                    objectAnimatorOfFloat22.setStartDelay(700L);
                    objectAnimatorOfFloat22.setDuration(300L);
                    objectAnimatorOfFloat22.setInterpolator(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat9 = LiveDegradeFpsAnimator.ofFloat(this.g, "scaleX", 3.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat9.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat23 = liveDegradeFpsAnimatorOfFloat9;
                    } else {
                        objectAnimatorOfFloat23 = ObjectAnimator.ofFloat(this.g, (Property<HSImageView, Float>) View.SCALE_X, 3.0f, 1.0f);
                    }
                    objectAnimatorOfFloat23.setStartDelay(200L);
                    objectAnimatorOfFloat23.setDuration(200L);
                    objectAnimatorOfFloat23.setInterpolator(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat10 = LiveDegradeFpsAnimator.ofFloat(this.g, "scaleY", 3.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat10.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat24 = liveDegradeFpsAnimatorOfFloat10;
                    } else {
                        objectAnimatorOfFloat24 = ObjectAnimator.ofFloat(this.g, (Property<HSImageView, Float>) View.SCALE_Y, 3.0f, 1.0f);
                    }
                    objectAnimatorOfFloat24.setStartDelay(200L);
                    objectAnimatorOfFloat24.setDuration(200L);
                    objectAnimatorOfFloat24.setInterpolator(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat11 = LiveDegradeFpsAnimator.ofFloat(this.g, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat11.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat25 = liveDegradeFpsAnimatorOfFloat11;
                    } else {
                        objectAnimatorOfFloat25 = ObjectAnimator.ofFloat(this.g, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat25.setStartDelay(200L);
                    objectAnimatorOfFloat25.setDuration(200L);
                    objectAnimatorOfFloat25.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat12 = LiveDegradeFpsAnimator.ofFloat(this.g, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat12.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat26 = liveDegradeFpsAnimatorOfFloat12;
                    } else {
                        objectAnimatorOfFloat26 = ObjectAnimator.ofFloat(this.g, (Property<HSImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat26.setStartDelay(1800L);
                    objectAnimatorOfFloat26.setDuration(200L);
                    objectAnimatorOfFloat26.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat13 = LiveDegradeFpsAnimator.ofFloat(this.a, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat13.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat27 = liveDegradeFpsAnimatorOfFloat13;
                    } else {
                        objectAnimatorOfFloat27 = ObjectAnimator.ofFloat(this.a, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat27.setDuration(200L);
                    objectAnimatorOfFloat27.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat14 = LiveDegradeFpsAnimator.ofFloat(this.a, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat14.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat28 = liveDegradeFpsAnimatorOfFloat14;
                    } else {
                        objectAnimatorOfFloat28 = ObjectAnimator.ofFloat(this.a, (Property<HSImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat28.setStartDelay(2000L);
                    objectAnimatorOfFloat28.setDuration(200L);
                    objectAnimatorOfFloat28.setInterpolator(new LinearInterpolator());
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(objectAnimatorOfFloat15, objectAnimatorOfFloat16, objectAnimatorOfFloat17, objectAnimatorOfFloat23, objectAnimatorOfFloat24, objectAnimatorOfFloat25, objectAnimatorOfFloat26, objectAnimatorOfFloat18, objectAnimatorOfFloat19, objectAnimatorOfFloat20, objectAnimatorOfFloat22, objectAnimatorOfFloat21);
                    this.e = animatorSet4;
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(objectAnimatorOfFloat28, objectAnimatorOfFloat27);
                    this.f = animatorSet5;
                    C1615680s2N c1615680s2NLJIIJJI2 = C1615680s2N.LJIIJJI(getContext());
                    c1615680s2NLJIIJJI2.LJII(strLJZL);
                    c1615680s2NLJIIJJI2.LIZ(ImageView.ScaleType.FIT_CENTER);
                    c1615680s2NLJIIJJI2.LJ = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 77));
                    c1615680s2NLJIIJJI2.LJFF(this.a);
                    C1615680s2N c1615680s2NLJIIJJI3 = C1615680s2N.LJIIJJI(getContext());
                    c1615680s2NLJIIJJI3.LJII(strLLD);
                    c1615680s2NLJIIJJI3.LIZ(ImageView.ScaleType.FIT_CENTER);
                    c1615680s2NLJIIJJI3.LJ = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 78));
                    c1615680s2NLJIIJJI3.LJFF(this.g);
                    return;
                }
                return;
            }
            if (i2 > 1) {
                TextView textView5 = this.c;
                if (textView5 != null && this.b != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('x');
                    sb4.append(i2);
                    textView5.setText(StringBuilderCache.release(sb4));
                    TextView textView6 = this.c;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                    if (KtvSettingHelper.LJIJJLI()) {
                        i4 = 2;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat15 = LiveDegradeFpsAnimator.ofFloat(this.c, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat15.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat5 = liveDegradeFpsAnimatorOfFloat15;
                    } else {
                        i4 = 2;
                        objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat5.setDuration(300L);
                    objectAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr = new float[i4];
                        // fill-array-data instruction
                        fArr[0] = 2.0f;
                        fArr[1] = 1.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat16 = LiveDegradeFpsAnimator.ofFloat(this.c, "scaleX", fArr);
                        liveDegradeFpsAnimatorOfFloat16.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat6 = liveDegradeFpsAnimatorOfFloat16;
                    } else {
                        float[] fArr2 = new float[i4];
                        // fill-array-data instruction
                        fArr2[0] = 2.0f;
                        fArr2[1] = 1.0f;
                        objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.SCALE_X, fArr2);
                    }
                    objectAnimatorOfFloat6.setDuration(300L);
                    objectAnimatorOfFloat6.setInterpolator(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr3 = new float[i4];
                        // fill-array-data instruction
                        fArr3[0] = 2.0f;
                        fArr3[1] = 1.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat17 = LiveDegradeFpsAnimator.ofFloat(this.c, "scaleY", fArr3);
                        liveDegradeFpsAnimatorOfFloat17.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat7 = liveDegradeFpsAnimatorOfFloat17;
                    } else {
                        float[] fArr4 = new float[i4];
                        // fill-array-data instruction
                        fArr4[0] = 2.0f;
                        fArr4[1] = 1.0f;
                        objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.SCALE_Y, fArr4);
                    }
                    objectAnimatorOfFloat7.setDuration(300L);
                    objectAnimatorOfFloat7.setInterpolator(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr5 = new float[i4];
                        // fill-array-data instruction
                        fArr5[0] = 1.0f;
                        fArr5[1] = 1.3f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat18 = LiveDegradeFpsAnimator.ofFloat(this.b, "scaleX", fArr5);
                        liveDegradeFpsAnimatorOfFloat18.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat8 = liveDegradeFpsAnimatorOfFloat18;
                    } else {
                        float[] fArr6 = new float[i4];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 1.3f;
                        objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_X, fArr6);
                    }
                    objectAnimatorOfFloat8.setStartDelay(150L);
                    objectAnimatorOfFloat8.setDuration(90L);
                    objectAnimatorOfFloat8.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat19 = LiveDegradeFpsAnimator.ofFloat(this.b, "scaleY", 1.0f, 1.3f);
                        liveDegradeFpsAnimatorOfFloat19.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat9 = liveDegradeFpsAnimatorOfFloat19;
                    } else {
                        objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_Y, 1.0f, 1.3f);
                    }
                    objectAnimatorOfFloat9.setStartDelay(150L);
                    objectAnimatorOfFloat9.setDuration(90L);
                    objectAnimatorOfFloat9.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat20 = LiveDegradeFpsAnimator.ofFloat(this.b, "scaleX", 1.3f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat20.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat10 = liveDegradeFpsAnimatorOfFloat20;
                    } else {
                        objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_X, 1.3f, 1.0f);
                    }
                    objectAnimatorOfFloat10.setStartDelay(270L);
                    objectAnimatorOfFloat10.setDuration(80L);
                    objectAnimatorOfFloat10.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        i5 = 2;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat21 = LiveDegradeFpsAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat21.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat11 = liveDegradeFpsAnimatorOfFloat21;
                    } else {
                        i5 = 2;
                        objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat11.setDuration(300L);
                    objectAnimatorOfFloat11.setInterpolator(new LinearInterpolator());
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr7 = new float[i5];
                        // fill-array-data instruction
                        fArr7[0] = 1.3f;
                        fArr7[1] = 1.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat22 = LiveDegradeFpsAnimator.ofFloat(this.b, "scaleY", fArr7);
                        liveDegradeFpsAnimatorOfFloat22.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat12 = liveDegradeFpsAnimatorOfFloat22;
                    } else {
                        float[] fArr8 = new float[i5];
                        // fill-array-data instruction
                        fArr8[0] = 1.3f;
                        fArr8[1] = 1.0f;
                        objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_Y, fArr8);
                    }
                    objectAnimatorOfFloat12.setStartDelay(270L);
                    objectAnimatorOfFloat12.setDuration(80L);
                    objectAnimatorOfFloat12.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr9 = new float[i5];
                        // fill-array-data instruction
                        fArr9[0] = 1.0f;
                        fArr9[1] = 0.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat23 = LiveDegradeFpsAnimator.ofFloat(this.c, "alpha", fArr9);
                        liveDegradeFpsAnimatorOfFloat23.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat13 = liveDegradeFpsAnimatorOfFloat23;
                    } else {
                        float[] fArr10 = new float[i5];
                        // fill-array-data instruction
                        fArr10[0] = 1.0f;
                        fArr10[1] = 0.0f;
                        objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(this.c, (Property<TextView, Float>) View.ALPHA, fArr10);
                    }
                    objectAnimatorOfFloat13.setStartDelay(1300L);
                    objectAnimatorOfFloat13.setDuration(200L);
                    objectAnimatorOfFloat13.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat24 = LiveDegradeFpsAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f);
                        liveDegradeFpsAnimatorOfFloat24.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat14 = liveDegradeFpsAnimatorOfFloat24;
                    } else {
                        objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                    }
                    objectAnimatorOfFloat14.setStartDelay(1300L);
                    objectAnimatorOfFloat14.setDuration(200L);
                    objectAnimatorOfFloat14.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
                    AnimatorSet animatorSet6 = new AnimatorSet();
                    animatorSet6.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat11, objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14);
                    this.e = animatorSet6;
                    C1615680s2N c1615680s2NLJIIJJI4 = C1615680s2N.LJIIJJI(getContext());
                    c1615680s2NLJIIJJI4.LJII(strLLD);
                    c1615680s2NLJIIJJI4.LIZ(ImageView.ScaleType.CENTER_CROP);
                    c1615680s2NLJIIJJI4.LJ = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 79));
                    c1615680s2NLJIIJJI4.LJFF(this.b);
                    return;
                }
                return;
            }
            AnimatorSet animatorSet7 = this.e;
            if (animatorSet7 == null || !animatorSet7.isRunning()) {
                AnimatorSet animatorSet8 = this.f;
                if (animatorSet8 == null || !animatorSet8.isRunning()) {
                    if (KtvSettingHelper.LJIJJLI()) {
                        i3 = 2;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat25 = LiveDegradeFpsAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f);
                        liveDegradeFpsAnimatorOfFloat25.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat = liveDegradeFpsAnimatorOfFloat25;
                    } else {
                        i3 = 2;
                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    }
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr11 = new float[i3];
                        // fill-array-data instruction
                        fArr11[0] = 2.0f;
                        fArr11[1] = 1.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat26 = LiveDegradeFpsAnimator.ofFloat(this.b, "scaleX", fArr11);
                        liveDegradeFpsAnimatorOfFloat26.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat2 = liveDegradeFpsAnimatorOfFloat26;
                    } else {
                        float[] fArr12 = new float[i3];
                        // fill-array-data instruction
                        fArr12[0] = 2.0f;
                        fArr12[1] = 1.0f;
                        objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_X, fArr12);
                    }
                    objectAnimatorOfFloat2.setDuration(200L);
                    objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr13 = new float[i3];
                        // fill-array-data instruction
                        fArr13[0] = 2.0f;
                        fArr13[1] = 1.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat27 = LiveDegradeFpsAnimator.ofFloat(this.b, "scaleY", fArr13);
                        liveDegradeFpsAnimatorOfFloat27.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat3 = liveDegradeFpsAnimatorOfFloat27;
                    } else {
                        float[] fArr14 = new float[i3];
                        // fill-array-data instruction
                        fArr14[0] = 2.0f;
                        fArr14[1] = 1.0f;
                        objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.SCALE_Y, fArr14);
                    }
                    objectAnimatorOfFloat3.setDuration(200L);
                    objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
                    if (KtvSettingHelper.LJIJJLI()) {
                        float[] fArr15 = new float[i3];
                        // fill-array-data instruction
                        fArr15[0] = 1.0f;
                        fArr15[1] = 0.0f;
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat28 = LiveDegradeFpsAnimator.ofFloat(this.b, "alpha", fArr15);
                        liveDegradeFpsAnimatorOfFloat28.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                        objectAnimatorOfFloat4 = liveDegradeFpsAnimatorOfFloat28;
                    } else {
                        float[] fArr16 = new float[i3];
                        // fill-array-data instruction
                        fArr16[0] = 1.0f;
                        fArr16[1] = 0.0f;
                        objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.b, (Property<HSImageView, Float>) View.ALPHA, fArr16);
                    }
                    objectAnimatorOfFloat4.setDuration(200L);
                    objectAnimatorOfFloat4.setStartDelay(1500L);
                    objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                    AnimatorSet animatorSet9 = new AnimatorSet();
                    animatorSet9.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat4);
                    this.e = animatorSet9;
                    C1615680s2N c1615680s2NLJIIJJI5 = C1615680s2N.LJIIJJI(getContext());
                    c1615680s2NLJIIJJI5.LJII(strLLD);
                    c1615680s2NLJIIJJI5.LIZ(ImageView.ScaleType.CENTER_CROP);
                    c1615680s2NLJIIJJI5.LJ = C661500PqL.LIZ(this, new ALambdaS846S0100000_15(this, 80));
                    c1615680s2NLJIIJJI5.LJFF(this.b);
                    AnimatorSet animatorSet10 = this.e;
                    if (animatorSet10 != null) {
                        animatorSet10.start();
                    }
                }
            }
        }
    }

    private final String getPerfectBg() {
        String str = C661980Pr7.LIZ;
        return C661980Pr7.LIZ;
    }

    public final void onDetach() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        this.i.dispose();
        AnimatorSet animatorSet3 = this.e;
        if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.e) != null) {
            animatorSet2.end();
        }
        AnimatorSet animatorSet4 = this.f;
        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.f) != null) {
            animatorSet.end();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.ktv15", "com_bytedance_android_live_ktv_common_midi_KtvMidiHitDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMidiHitDisplayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KtvMidiHitDisplayView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.midi.KtvMidiHitDisplayView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
