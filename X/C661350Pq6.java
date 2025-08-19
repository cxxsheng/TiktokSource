package X;

import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.util.LiveKtvMidiRenderElementFpsAnimator;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.BuoyMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.text.DecimalFormat;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Pq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661350Pq6 extends AbstractC657220PjR {
    public float LJIILIIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public LiveDegradeFpsAnimator LJIL;
    public volatile boolean LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public final TransmitHandler LJJII;
    public AnimatorSet LJJIII;
    public AnimatorSet LJJIIJ;
    public final float LJIIJ = C1621630sBy.LIZJ(55.0f);
    public final float LJIIJJI = C1621630sBy.LIZJ(13.0f);
    public final float LJIIL = C1621630sBy.LIZJ(16.0f);
    public boolean LJIILJJIL = true;
    public final int LJIJJ = C668970Q5s.LJJIJ();
    public final int LJIJJLI = C668970Q5s.LJJIJIIJIL();
    public float LJJIIJZLJL = -1.0f;
    public final int LJJIIZ = 1;
    public final Bitmap LJJIIZI = C1621630sBy.LIZLLL(R.drawable.__res_0x7f086dc1);
    public final Bitmap LJJIJ = C1621630sBy.LIZLLL(R.drawable.__res_0x7f086dc3);
    public final Bitmap LJJIJIIJI = C1621630sBy.LIZLLL(R.drawable.__res_0x7f086dc0);
    public final Bitmap LJJIJIIJIL = C1621630sBy.LIZLLL(R.drawable.__res_0x7f086dc2);
    public final Bitmap LJJIJIL = C1621630sBy.LIZLLL(R.drawable.__res_0x7f086de5);
    public final Bitmap LJJIJL = C1621630sBy.LIZLLL(R.drawable.__res_0x7f086de6);
    public boolean LJJIJLIJ = true;
    public final C661820Pqr LJJIL = new C661820Pqr();
    public final C661820Pqr LJJIZ = new C661820Pqr();
    public final C661820Pqr LJJJ = new C661820Pqr();
    public final C661830Pqs LJJJI = new C661830Pqs();
    public final C661820Pqr LJJJIL = new C661820Pqr();

    @Override // X.AbstractC657220PjR
    public final void LJ() {
        super.LJ();
        TransmitHandler transmitHandler = this.LJJII;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 0);
        }
        TransmitHandler transmitHandler2 = this.LJJII;
        if (transmitHandler2 != null) {
            QmiHandler.removeMessages2(transmitHandler2, 1);
        }
        AnimatorSet animatorSet = this.LJJIIJ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJJIII;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = this.LJIL;
        if (liveDegradeFpsAnimator != null) {
            liveDegradeFpsAnimator.cancel();
        }
        this.LJJ = false;
        Bitmap bitmap = this.LJJIIZI;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.LJJIJ;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.LJJIJIIJI;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        Bitmap bitmap4 = this.LJJIJIIJIL;
        if (bitmap4 != null) {
            bitmap4.recycle();
        }
        this.LJJIL.LIZJ();
        this.LJJJIL.LIZJ();
        this.LJJIL.LIZJ();
        this.LJJIZ.LIZJ();
        this.LJJJI.getClass();
        this.LJJJ.LIZJ();
    }

    @Override // X.AbstractC657220PjR
    public final void LJFF() {
        this.LJJIIJZLJL = -1.0f;
        this.LJIILLIIL = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        this.LJJIFFI = false;
        this.LJJJI.LJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119eec);
        this.LJJIL.LJI = false;
        this.LJJJIL.LJI = false;
        C661830Pqs c661830Pqs = this.LJJJI;
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
        c661830Pqs.getClass();
        c661830Pqs.LJIIJJI = typefaceDefaultFromStyle;
        this.LJJJI.LJIIL.setTypeface(Typeface.defaultFromStyle(0));
        this.LJJJ.LIZLLL(this.LJJIJ);
        this.LJJJI.LJIIL.setColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
    }

    public C661350Pq6() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0Pq7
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

            public final void LIZ(Message msg) {
                boolean z;
                AnimatorSet animatorSet;
                AnimatorSet animatorSet2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 0) {
                    if (i == 1) {
                        final C661350Pq6 c661350Pq6 = this.a;
                        c661350Pq6.LJJIFFI = false;
                        AnimatorSet animatorSet3 = c661350Pq6.LJJIIJ;
                        if (animatorSet3 != null && animatorSet3.isRunning()) {
                            return;
                        }
                        AnimatorSet animatorSet4 = c661350Pq6.LJJIII;
                        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet2 = c661350Pq6.LJJIII) != null) {
                            animatorSet2.cancel();
                        }
                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661350Pq6.LJJIL, "alpha", 1.0f, 0.0f);
                        int iLJIIIIZZ = KtvSettingHelper.LJIIIIZZ();
                        if (iLJIIIIZZ > 0) {
                            liveKtvMidiRenderElementFpsAnimatorLIZ.a = iLJIIIIZZ;
                        }
                        liveKtvMidiRenderElementFpsAnimatorLIZ.setDuration(500L);
                        liveKtvMidiRenderElementFpsAnimatorLIZ.setInterpolator(new LinearInterpolator());
                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ2 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661350Pq6.LJJJIL, "alpha", 1.0f, 0.0f);
                        int iLJIIIIZZ2 = KtvSettingHelper.LJIIIIZZ();
                        if (iLJIIIIZZ2 > 0) {
                            liveKtvMidiRenderElementFpsAnimatorLIZ2.a = iLJIIIIZZ2;
                        }
                        liveKtvMidiRenderElementFpsAnimatorLIZ2.setDuration(500L);
                        liveKtvMidiRenderElementFpsAnimatorLIZ2.setInterpolator(new LinearInterpolator());
                        InterfaceC661320Pq3 interfaceC661320Pq3 = c661350Pq6.LIZLLL;
                        if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LIZJ() == 1) {
                            AnimatorSet animatorSet5 = new AnimatorSet();
                            animatorSet5.playTogether(liveKtvMidiRenderElementFpsAnimatorLIZ);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.0PqK
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c661350Pq6.LJJIL.LJI = false;
                                }
                            });
                            c661350Pq6.LJJIIJ = animatorSet5;
                            animatorSet5.start();
                            return;
                        }
                        AnimatorSet animatorSet6 = new AnimatorSet();
                        animatorSet6.playTogether(liveKtvMidiRenderElementFpsAnimatorLIZ, liveKtvMidiRenderElementFpsAnimatorLIZ2);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet6, new AnimatorListenerAdapter() { // from class: X.0PqD
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c661350Pq6.LJJIL.LJI = false;
                                c661350Pq6.LJJJIL.LJI = false;
                                c661350Pq6.LJJIL.LJI = false;
                            }
                        });
                        c661350Pq6.LJJIIJ = animatorSet6;
                        animatorSet6.start();
                        return;
                    }
                    return;
                }
                C661350Pq6 c661350Pq62 = this.a;
                c661350Pq62.LJJIFFI = true;
                AnimatorSet animatorSet7 = c661350Pq62.LJJIII;
                if (animatorSet7 != null && animatorSet7.isRunning()) {
                    return;
                }
                AnimatorSet animatorSet8 = c661350Pq62.LJJIIJ;
                if (animatorSet8 != null && animatorSet8.isRunning() && (animatorSet = c661350Pq62.LJJIIJ) != null) {
                    animatorSet.cancel();
                }
                c661350Pq62.LJJIL.LJI = c661350Pq62.LJJIJLIJ;
                c661350Pq62.LJJIL.LIZ = 0.0f;
                LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ3 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661350Pq62.LJJIL, "alpha", 0.0f, 1.0f);
                int iLJIIIIZZ3 = KtvSettingHelper.LJIIIIZZ();
                if (iLJIIIIZZ3 > 0) {
                    liveKtvMidiRenderElementFpsAnimatorLIZ3.a = iLJIIIIZZ3;
                }
                liveKtvMidiRenderElementFpsAnimatorLIZ3.setDuration(500L);
                liveKtvMidiRenderElementFpsAnimatorLIZ3.setInterpolator(new LinearInterpolator());
                C661820Pqr c661820Pqr = c661350Pq62.LJJJIL;
                InterfaceC661320Pq3 interfaceC661320Pq32 = c661350Pq62.LIZLLL;
                if (interfaceC661320Pq32 != null && interfaceC661320Pq32.LIZJ() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c661820Pqr.LJI = !z;
                c661350Pq62.LJJJIL.LIZ = 0.0f;
                LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ4 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661350Pq62.LJJJIL, "alpha", 0.0f, 1.0f);
                int iLJIIIIZZ4 = KtvSettingHelper.LJIIIIZZ();
                if (iLJIIIIZZ4 > 0) {
                    liveKtvMidiRenderElementFpsAnimatorLIZ4.a = iLJIIIIZZ4;
                }
                liveKtvMidiRenderElementFpsAnimatorLIZ4.setDuration(500L);
                liveKtvMidiRenderElementFpsAnimatorLIZ4.setInterpolator(new LinearInterpolator());
                InterfaceC661320Pq3 interfaceC661320Pq33 = c661350Pq62.LIZLLL;
                if (interfaceC661320Pq33 != null && interfaceC661320Pq33.LIZJ() == 1) {
                    AnimatorSet animatorSet9 = new AnimatorSet();
                    animatorSet9.playTogether(liveKtvMidiRenderElementFpsAnimatorLIZ3);
                    c661350Pq62.LJJIII = animatorSet9;
                    animatorSet9.start();
                    return;
                }
                AnimatorSet animatorSet10 = new AnimatorSet();
                animatorSet10.playTogether(liveKtvMidiRenderElementFpsAnimatorLIZ3, liveKtvMidiRenderElementFpsAnimatorLIZ4);
                c661350Pq62.LJJIII = animatorSet10;
                animatorSet10.start();
            }
        });
        QmiHandler.setName2(transmitHandler, "KtvMidiHitToneRender_<init>_animationHandler");
        this.LJJII = transmitHandler;
    }

    @Override // X.InterfaceC657240PjT
    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LJJJIL.LIZIZ(canvas);
        this.LJJIL.LIZIZ(canvas);
        this.LJJIZ.LIZIZ(canvas);
        if (this.LJIILJJIL) {
            this.LJJJ.LIZIZ(canvas);
            this.LJJJI.LIZIZ(canvas);
        }
    }

    @Override // X.AbstractC657220PjR
    public final void LJII(MidiSkinDressInfo midiSkinDressInfo) {
        String dressId;
        MidiSkinDressInfo midiSkinDressInfo2;
        MidiSkinMaterial material;
        BuoyMaterial buoy;
        IImageModel buoyTailing;
        String strLJI;
        MidiSkinMaterial material2;
        BuoyMaterial buoy2;
        IImageModel buoyBall;
        String strLJI2;
        MidiSkinMaterial material3;
        BackgroundMaterial bg;
        IImageModel buoyAreaBg;
        String strLJI3;
        this.LJI = midiSkinDressInfo;
        String dressId2 = null;
        if (midiSkinDressInfo != null) {
            dressId = midiSkinDressInfo.getDressId();
        } else {
            dressId = null;
        }
        if (!TextUtils.isEmpty(dressId)) {
            MidiSkinDressInfo midiSkinDressInfo3 = this.LJI;
            if (midiSkinDressInfo3 != null) {
                dressId2 = midiSkinDressInfo3.getDressId();
            }
            if (!Intrinsics.areEqual(dressId2, "0")) {
                MidiSkinDressInfo midiSkinDressInfo4 = this.LJI;
                if (midiSkinDressInfo4 != null && (material3 = midiSkinDressInfo4.getMaterial()) != null && (bg = material3.getBg()) != null && (buoyAreaBg = bg.getBuoyAreaBg()) != null && (strLJI3 = KtvUtilsKt.LJI(buoyAreaBg)) != null) {
                    ImageLoader.LJIJ(strLJI3, new C661390PqA(this.LJJJIL));
                }
                MidiSkinDressInfo midiSkinDressInfo5 = this.LJI;
                if (midiSkinDressInfo5 != null && (material2 = midiSkinDressInfo5.getMaterial()) != null && (buoy2 = material2.getBuoy()) != null && (buoyBall = buoy2.getBuoyBall()) != null && (strLJI2 = KtvUtilsKt.LJI(buoyBall)) != null) {
                    ImageLoader.LJIJ(strLJI2, new C661390PqA(this.LJJIZ));
                }
                if (this.LJJIJLIJ && (midiSkinDressInfo2 = this.LJI) != null && (material = midiSkinDressInfo2.getMaterial()) != null && (buoy = material.getBuoy()) != null && (buoyTailing = buoy.getBuoyTailing()) != null && (strLJI = KtvUtilsKt.LJI(buoyTailing)) != null) {
                    ImageLoader.LJIJ(strLJI, new C661390PqA(this.LJJIL));
                    return;
                }
                return;
            }
        }
        ImageLoader.LJIJ(C661980Pr7.LIZLLL, new C661390PqA(this.LJJJIL));
        Bitmap tonePointerDefaultBitmap = this.LJJIJIL;
        Intrinsics.checkNotNullExpressionValue(tonePointerDefaultBitmap, "tonePointerDefaultBitmap");
        this.LJJIZ.LIZLLL(tonePointerDefaultBitmap);
        if (!this.LJJIJLIJ) {
            return;
        }
        Bitmap toneTailDefaultBitmap = this.LJJIJL;
        Intrinsics.checkNotNullExpressionValue(toneTailDefaultBitmap, "toneTailDefaultBitmap");
        this.LJJIL.LIZLLL(toneTailDefaultBitmap);
    }

    @Override // X.AbstractC657220PjR
    public final void LIZLLL(InterfaceC656350Pi2 model) {
        boolean z;
        InterfaceC661600PqV interfaceC661600PqV;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJ = model;
        C657210PjQ c657210PjQ = this.LJFF;
        if (c657210PjQ == null) {
            return;
        }
        this.LJIILIIL = (c657210PjQ.LJIIIZ * c657210PjQ.LJIIL) - c657210PjQ.LIZIZ;
        InterfaceC661600PqV interfaceC661600PqV2 = this.LIZJ;
        boolean z2 = false;
        if (interfaceC661600PqV2 != null && interfaceC661600PqV2.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        this.LJJIJLIJ = z;
        this.LJJIL.LJI = z;
        ImageLoader.LJIJ(C661980Pr7.LIZLLL, new C661390PqA(this.LJJJIL));
        Bitmap tonePointerDefaultBitmap = this.LJJIJIL;
        Intrinsics.checkNotNullExpressionValue(tonePointerDefaultBitmap, "tonePointerDefaultBitmap");
        this.LJJIZ.LIZLLL(tonePointerDefaultBitmap);
        if (this.LJJIJLIJ) {
            this.LJJIL.LIZ = 0.0f;
            Bitmap toneTailDefaultBitmap = this.LJJIJL;
            Intrinsics.checkNotNullExpressionValue(toneTailDefaultBitmap, "toneTailDefaultBitmap");
            this.LJJIL.LIZLLL(toneTailDefaultBitmap);
        }
        this.LJJIZ.LJI = true;
        float f = this.LIZ;
        float f2 = c657210PjQ.LIZIZ;
        float f3 = (f - f2) / 2.0f;
        RectF rectF = this.LJJIZ.LJII;
        float f4 = this.LJIILIIL;
        rectF.set(f4, f3, f2 + f4, f3 + f2);
        int i = (int) f3;
        this.LJIILLIIL = i;
        this.LJIIZILJ = i;
        float fLIZJ = ((this.LJIILIIL + c657210PjQ.LIZIZ) - this.LJIIJ) - C1621630sBy.LIZJ(2.0f);
        RectF rectF2 = this.LJJIZ.LJII;
        float f5 = rectF2.top;
        float fHeight = rectF2.height();
        float f6 = this.LJIIJJI;
        float f7 = f5 + ((fHeight - f6) / 2.0f);
        this.LJJIL.LJII.set(fLIZJ, f7, this.LJIIJ + fLIZJ, f6 + f7);
        this.LJJJIL.LJII.set(0.0f, 0.0f, this.LJIILIIL + (c657210PjQ.LIZIZ / 2.0f), this.LIZ);
        this.LJJJI.LJIIL.setColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
        C661830Pqs c661830Pqs = this.LJJJI;
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(2);
        Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
        c661830Pqs.getClass();
        c661830Pqs.LJIIJJI = typefaceDefaultFromStyle;
        float f8 = 9;
        this.LJJJI.LJIILIIL = UtilityKotlinExtentionsKt.LJIIIZ(f8);
        this.LJJJI.LJIIL.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(f8));
        this.LJJJI.LJI = true;
        this.LJJJI.LJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119eec);
        float fMeasureText = this.LJJJI.LJIIL.measureText("44.44");
        float fLIZJ2 = (C1621630sBy.LIZJ(1.0f) * 2) + fMeasureText;
        RectF rectF3 = this.LJJIZ.LJII;
        float f9 = rectF3.left - ((fLIZJ2 - c657210PjQ.LIZIZ) / 2.0f);
        float f10 = rectF3.top;
        float f11 = this.LJIIL;
        float f12 = f10 - f11;
        this.LJJJ.LJI = true;
        this.LJJJ.LIZLLL(this.LJJIJ);
        this.LJJJ.LJII.set(f9, f12, fLIZJ2 + f9, f11 + f12);
        RectF rectF4 = this.LJJJ.LJII;
        float fWidth = rectF4.left + ((rectF4.width() - fMeasureText) / 2.0f);
        RectF rectF5 = this.LJJJ.LJII;
        this.LJJJI.LJII.set(fWidth, rectF5.top, fMeasureText + fWidth, rectF5.bottom - UtilityKotlinExtentionsKt.LJIIIZ(3));
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.LIZLLL;
        if (interfaceC661320Pq3 != null && interfaceC661320Pq3.LLF() && (interfaceC661600PqV = this.LIZJ) != null && interfaceC661600PqV.LIZIZ()) {
            z2 = true;
        }
        this.LJIILJJIL = z2;
    }

    @Override // X.AbstractC657220PjR
    public final void LIZIZ(C656340Pi1 scoreInfo, Long l, boolean z) {
        int iLIZJ;
        boolean z2;
        boolean z3;
        Pair<Float, Float> pair;
        boolean z4;
        TransmitHandler transmitHandler;
        TransmitHandler transmitHandler2;
        InterfaceC661600PqV interfaceC661600PqV;
        InterfaceC661600PqV interfaceC661600PqV2;
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        super.LIZIZ(scoreInfo, l, z);
        float f = scoreInfo.LIZ;
        float f2 = scoreInfo.LIZIZ;
        float f3 = scoreInfo.LIZLLL;
        if (this.LJFF == null) {
            pair = new Pair<>(Float.valueOf(this.LJIILIIL), Float.valueOf(this.LJJI));
        } else {
            InterfaceC661320Pq3 interfaceC661320Pq3 = this.LIZLLL;
            if (interfaceC661320Pq3 != null) {
                iLIZJ = interfaceC661320Pq3.LIZJ();
            } else {
                iLIZJ = -1;
            }
            if (iLIZJ == 0 || ((interfaceC661600PqV2 = this.LIZJ) != null && interfaceC661600PqV2.LIZLLL())) {
                z2 = true;
            } else {
                z2 = false;
            }
            InterfaceC661320Pq3 interfaceC661320Pq32 = this.LIZLLL;
            if (interfaceC661320Pq32 != null && interfaceC661320Pq32.LLF() && (interfaceC661600PqV = this.LIZJ) != null && interfaceC661600PqV.LIZIZ()) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.LJIILL = z3;
            if (z2) {
                if (f > 0.0f && f2 > 0.0f && Math.abs(f - f2) <= ((Number) KtvSettingHelper.LJLI.getValue()).intValue()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                Message messageObtainMessage = null;
                if (z4) {
                    if (!this.LJJIFFI) {
                        TransmitHandler transmitHandler3 = this.LJJII;
                        if (transmitHandler3 != null) {
                            messageObtainMessage = transmitHandler3.obtainMessage(0);
                        }
                        TransmitHandler transmitHandler4 = this.LJJII;
                        if (transmitHandler4 != null) {
                            QmiHandler.removeMessages2(transmitHandler4, 1);
                        }
                        if (messageObtainMessage != null && (transmitHandler2 = this.LJJII) != null) {
                            transmitHandler2.sendMessageDelayed(messageObtainMessage, 300L);
                        }
                    }
                } else if (this.LJJIFFI) {
                    TransmitHandler transmitHandler5 = this.LJJII;
                    if (transmitHandler5 != null) {
                        messageObtainMessage = transmitHandler5.obtainMessage(1);
                    }
                    TransmitHandler transmitHandler6 = this.LJJII;
                    if (transmitHandler6 != null) {
                        QmiHandler.removeMessages2(transmitHandler6, 0);
                    }
                    if (messageObtainMessage != null && (transmitHandler = this.LJJII) != null) {
                        transmitHandler.sendMessageDelayed(messageObtainMessage, 300L);
                    }
                }
            }
            if (this.LJIILL) {
                this.LJIILJJIL = true;
                if (f3 > 0.0f && f3 != this.LJJIIJZLJL && f3 != 0.0f) {
                    this.LJJIIJZLJL = f3;
                    this.LJJJ.LJI = true;
                    this.LJJJI.LJI = true;
                    this.LJJJI.LJIIJ = new DecimalFormat("#0.0").format(Float.valueOf(this.LJJIIJZLJL));
                    int i = this.LJJIIZ;
                    if (i != 1) {
                        if (i == 2) {
                            if (this.LJJIIJZLJL >= C668970Q5s.LJJI()) {
                                this.LJJJ.LIZLLL(this.LJJIJIIJI);
                                this.LJJJI.LJIIL.setColor(C1621630sBy.LJ(R.color.__res_0x7f062038));
                            } else {
                                this.LJJJ.LIZLLL(this.LJJIJIIJIL);
                                this.LJJJI.LJIIL.setColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
                            }
                        }
                    } else if (this.LJJIIJZLJL >= C668970Q5s.LJJI()) {
                        this.LJJJ.LIZLLL(this.LJJIIZI);
                        this.LJJJI.LJIIL.setColor(C1621630sBy.LJ(R.color.__res_0x7f062038));
                    } else {
                        this.LJJJ.LIZLLL(this.LJJIJ);
                        this.LJJJI.LJIIL.setColor(C1621630sBy.LJ(R.color.__res_0x7f062039));
                    }
                }
            } else if (!z) {
                this.LJIILJJIL = false;
            }
            int i2 = this.LJIJI % this.LJIJJ;
            this.LJIJI = i2 + 1;
            if (i2 != 0) {
                pair = new Pair<>(Float.valueOf(this.LJIILIIL), Float.valueOf(this.LJJI));
            } else {
                if (f >= r4.LJI && f <= r4.LJII) {
                    this.LJIJ = 0;
                } else {
                    int i3 = this.LJIJ + 1;
                    this.LJIJ = i3;
                    if (i3 < this.LJIJJLI) {
                        pair = new Pair<>(Float.valueOf(this.LJIILIIL), Float.valueOf(this.LJJI));
                    } else {
                        this.LJIJ = 0;
                    }
                }
                float fLIZ = r4.LIZ(this.LIZ, (int) f) - (this.LJJIZ.LJII.height() / 2.0f);
                int i4 = (int) fLIZ;
                this.LJJI = i4;
                if (!this.LJJ && this.LJIILLIIL != i4) {
                    final float f4 = fLIZ - this.LJIIZILJ;
                    this.LJJ = true;
                    LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(this.LJJIZ.LJ, f4);
                    liveDegradeFpsAnimatorOfFloat.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                    liveDegradeFpsAnimatorOfFloat.setDuration(100L);
                    liveDegradeFpsAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    liveDegradeFpsAnimatorOfFloat.setEvaluator(new C661540PqP());
                    TimonTransmit.android_animation_Animator_addListener(liveDegradeFpsAnimatorOfFloat, new BaseAnimatorListener() { // from class: X.0PqB
                        public DelegateAnimatorListener _d_p;

                        @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationCancel(animation);
                            this.a.LJJ = false;
                        }

                        @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            this.a.LJJ = false;
                            this.a.LJJIZ.LJ = f4;
                            this.a.LJJIL.LJ = f4;
                            this.a.LJJJ.LJ = f4;
                            this.a.LJJJI.LJ = f4;
                        }
                    });
                    liveDegradeFpsAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(this, 16));
                    this.LJIL = liveDegradeFpsAnimatorOfFloat;
                    liveDegradeFpsAnimatorOfFloat.start();
                    this.LJIILLIIL = i4;
                }
                pair = new Pair<>(Float.valueOf(this.LJIILIIL), Float.valueOf(this.LJJI));
            }
        }
        C657230PjS c657230PjS = this.LJIIIZ;
        if (c657230PjS != null) {
            c657230PjS.LIZIZ = pair;
        }
    }
}
