package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import O.O;
import X.AbstractC657220PjR;
import X.AbstractRunnableC657260PjV;
import X.C0PXB;
import X.C0XNL;
import X.C656340Pi1;
import X.C657210PjQ;
import X.C657230PjS;
import X.C661350Pq6;
import X.C661680Pqd;
import X.C661940Pr3;
import X.InterfaceC656350Pi2;
import X.InterfaceC661320Pq3;
import X.InterfaceC661600PqV;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.util.LiveKtvMidiRenderElementFpsAnimator;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvMidiSurfaceView extends AbstractRunnableC657260PjV implements C0PXB {
    public AsyncContext _async_context;
    public CallbackRunnable _d_p;
    public final C657210PjQ i;
    public final C657230PjS j;
    public InterfaceC661320Pq3 k;
    public InterfaceC661600PqV l;

    /* renamed from: m, reason: collision with root package name */
    public final List<AbstractC657220PjR> f6747m;
    public Function2<? super Boolean, ? super Long, Unit> n;
    public String o;

    @Override // X.C0PXB
    public final View asView() {
        return this;
    }

    @Override // X.InterfaceC650950PYk
    public final String name() {
        return "KtvMidiSurfaceView";
    }

    @Override // X.C0PXB
    public void setConfig(MidiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC654430Pew
    public Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.n;
    }

    @Override // X.InterfaceC654460Pez
    public String getTypeName() {
        return this.o;
    }

    @Override // X.C0PXB
    public final void g8() {
        this.j.LIZJ = false;
    }

    @Override // X.C0PXB
    public final void onDetach() {
        this.k.clear();
        Iterator<AbstractC657220PjR> it = this.f6747m.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // X.C0PXB
    public final void reset() {
        C657230PjS c657230PjS = this.j;
        c657230PjS.LIZ = -1;
        c657230PjS.LIZLLL = 0;
        c657230PjS.LIZJ = false;
        Float fValueOf = Float.valueOf(0.0f);
        c657230PjS.LIZIZ = new Pair<>(fValueOf, fValueOf);
        Iterator<AbstractC657220PjR> it = this.f6747m.iterator();
        while (it.hasNext()) {
            it.next().LJFF();
        }
    }

    @Override // X.C0PXB
    public void setContainerVisibility(int i) {
        setVisibility(i);
    }

    @Override // X.InterfaceC654430Pew
    public void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.n = function2;
    }

    public void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.o = str;
    }

    @Override // X.C0PXB
    public final void LJLLI(MidiSkinDressInfo midiSkinDressInfo) {
        for (AbstractC657220PjR abstractC657220PjR : this.f6747m) {
            this.k.LJLLI(midiSkinDressInfo);
            abstractC657220PjR.LJII(midiSkinDressInfo);
        }
    }

    @Override // X.C0PXB
    public final void V2(long j) {
        Iterator<AbstractC657220PjR> it = this.f6747m.iterator();
        while (it.hasNext()) {
            it.next().LJI(j);
        }
    }

    @Override // X.C0PXB
    public final void ra(InterfaceC661600PqV strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.l = strategy;
        for (AbstractC657220PjR abstractC657220PjR : this.f6747m) {
            abstractC657220PjR.getClass();
            abstractC657220PjR.LIZJ = strategy;
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        Iterator<AbstractC657220PjR> it = this.f6747m.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // X.AbstractRunnableC657260PjV
    public final void LIZJ(Canvas canvas) {
        if (canvas != null) {
            Iterator<AbstractC657220PjR> it = this.f6747m.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(canvas);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.ktv25", "osurdra", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("KtvMidiSurfaceView", O.C("onSurfaceDraw Exception ", Log.getStackTraceString(e)));
                }
            }
        }
    }

    @Override // X.AbstractRunnableC657260PjV, X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.ktv25", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_KtvMidiSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0PXB
    public void setPerformStrategy(InterfaceC661320Pq3 strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.k = strategy;
        Iterator it = ((ArrayList) this.f6747m).iterator();
        while (it.hasNext()) {
            AbstractC657220PjR abstractC657220PjR = (AbstractC657220PjR) it.next();
            InterfaceC661320Pq3 strategy2 = this.k;
            abstractC657220PjR.getClass();
            Intrinsics.checkNotNullParameter(strategy2, "strategy");
            abstractC657220PjR.LIZLLL = strategy2;
        }
    }

    @Override // X.C0PXB
    public final void xa(Pair<Integer, Integer> pair) {
        if (pair != null) {
            C657210PjQ c657210PjQ = this.i;
            int iIntValue = pair.getFirst().intValue();
            int iIntValue2 = pair.getSecond().intValue();
            c657210PjQ.LJI = iIntValue;
            c657210PjQ.LJII = iIntValue2;
            c657210PjQ.LJIIIIZZ = c657210PjQ.LIZLLL / (iIntValue2 - iIntValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvMidiSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new C657210PjQ();
        this.j = new C657230PjS();
        this.k = new C661940Pr3();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KtvMidiLineRender());
        arrayList.add(new C661350Pq6());
        arrayList.add(new AbstractC657220PjR() { // from class: X.0Pqc
            public long LJIIJJI;
            public float LJIILIIL;
            public C661690Pqe LJIILL;
            public C661690Pqe LJIILLIIL;
            public final int LJIIJ = C668970Q5s.LJJIIZI();
            public final float LJIIL = C1621630sBy.LIZJ(92.0f);
            public final SecureRandom LJIILJJIL = new SecureRandom();
            public final List<Pair<Integer, Integer>> LJIIZILJ = CollectionsKt__CollectionsJVMKt.listOf(new Pair(Integer.valueOf(C1621630sBy.LIZJ(14.0f)), Integer.valueOf(C1621630sBy.LIZJ(14.0f))));
            public long LJIJ = 2000;
            public final int LJIJI = C1621630sBy.LIZJ(80.0f);
            public final int LJIJJ = C1621630sBy.LIZJ(40.0f);
            public final int LJIJJLI = C1621630sBy.LIZJ(70.0f);
            public final int LJIL = C1621630sBy.LIZJ(30.0f);
            public final int LJJ = C1621630sBy.LIZJ(0.0f);
            public final int LJJI = C1621630sBy.LIZJ(2.0f);

            @Override // X.AbstractC657220PjR
            public final void LJ() {
                super.LJ();
                C661690Pqe c661690Pqe = this.LJIILL;
                if (c661690Pqe != null) {
                    c661690Pqe.LIZJ();
                }
                C661690Pqe c661690Pqe2 = this.LJIILLIIL;
                if (c661690Pqe2 != null) {
                    c661690Pqe2.LIZJ();
                }
            }

            @Override // X.InterfaceC657240PjT
            public final void LIZ(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                C661690Pqe c661690Pqe = this.LJIILL;
                if (c661690Pqe != null) {
                    c661690Pqe.LIZLLL(canvas);
                }
                C661690Pqe c661690Pqe2 = this.LJIILLIIL;
                if (c661690Pqe2 != null) {
                    c661690Pqe2.LIZLLL(canvas);
                }
            }

            @Override // X.AbstractC657220PjR
            public final void LIZLLL(InterfaceC656350Pi2 model) {
                int iLLFF;
                int iLJIJJLI;
                Intrinsics.checkNotNullParameter(model, "model");
                this.LJ = model;
                C661690Pqe c661690Pqe = this.LJIILL;
                if (c661690Pqe != null) {
                    c661690Pqe.LIZIZ();
                }
                C661690Pqe c661690Pqe2 = this.LJIILLIIL;
                if (c661690Pqe2 != null) {
                    c661690Pqe2.LIZIZ();
                }
                InterfaceC661320Pq3 interfaceC661320Pq3 = this.LIZLLL;
                if (interfaceC661320Pq3 != null) {
                    iLLFF = interfaceC661320Pq3.LLFF();
                } else {
                    iLLFF = 4;
                }
                this.LJIILL = new C661690Pqe(iLLFF);
                InterfaceC661320Pq3 interfaceC661320Pq32 = this.LIZLLL;
                if (interfaceC661320Pq32 != null) {
                    iLJIJJLI = interfaceC661320Pq32.LJLLLL();
                } else {
                    iLJIJJLI = C668970Q5s.LJIJJLI();
                }
                this.LJIILLIIL = new C661690Pqe(iLJIJJLI);
            }

            public final PointF LJIIIIZZ(PointF pointF, PointF pointF2) {
                int iNextInt;
                float f = pointF.x - pointF2.x;
                int i = (int) ((pointF.y - pointF2.y) + 1);
                if (i > 0) {
                    iNextInt = this.LJIILJJIL.nextInt(i);
                } else {
                    iNextInt = 0;
                }
                float f2 = pointF2.x + (f / 2);
                float f3 = this.LJJI;
                return new PointF(f2 - f3, (pointF2.y + iNextInt) - f3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v15, types: [android.animation.ValueAnimator] */
            @Override // X.AbstractC657220PjR
            public final void LIZIZ(C656340Pi1 scoreInfo, Long l, boolean z) {
                List<Bitmap> listLJZ;
                boolean zNextBoolean;
                final C661690Pqe c661690Pqe;
                final C661820Pqr c661820PqrRemove;
                int i;
                int i2;
                float f;
                int i3;
                int i4;
                long j;
                char c;
                LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfObject;
                Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
                super.LIZIZ(scoreInfo, l, z);
                C657230PjS c657230PjS = this.LJIIIZ;
                if (c657230PjS == null) {
                    return;
                }
                Pair<Float, Float> pair = c657230PjS.LIZIZ;
                int i5 = c657230PjS.LIZLLL;
                boolean z2 = c657230PjS.LIZJ;
                if (LIZJ(scoreInfo)) {
                    InterfaceC661600PqV interfaceC661600PqV = this.LIZJ;
                    int i6 = 0;
                    boolean z3 = true;
                    if (interfaceC661600PqV != null && interfaceC661600PqV.LIZ()) {
                        long j2 = this.LJIIJJI % this.LJIIJ;
                        this.LJIIJJI = 1 + j2;
                        if (j2 == 0) {
                            float fFloatValue = pair.getFirst().floatValue();
                            float fFloatValue2 = pair.getSecond().floatValue();
                            Integer numValueOf = Integer.valueOf(i5);
                            if (!z2) {
                                C661690Pqe c661690Pqe2 = this.LJIILL;
                                if (c661690Pqe2 == null || c661690Pqe2.LIZ.size() <= 0) {
                                    return;
                                }
                            } else {
                                C661690Pqe c661690Pqe3 = this.LJIILLIIL;
                                if (c661690Pqe3 == null || c661690Pqe3.LIZ.size() <= 0) {
                                    return;
                                }
                            }
                            this.LJIILIIL = fFloatValue2;
                            InterfaceC661320Pq3 interfaceC661320Pq3 = this.LIZLLL;
                            if (interfaceC661320Pq3 != null && (listLJZ = interfaceC661320Pq3.LJZ(numValueOf, z2)) != null) {
                                boolean z4 = false;
                                while (true) {
                                    int iNextInt = this.LJIILJJIL.nextInt(listLJZ.size());
                                    int iNextInt2 = this.LJIILJJIL.nextInt(this.LJIIZILJ.size());
                                    if (z2) {
                                        zNextBoolean = this.LJIILJJIL.nextBoolean();
                                        c661690Pqe = this.LJIILLIIL;
                                    } else {
                                        zNextBoolean = true;
                                        c661690Pqe = this.LJIILL;
                                    }
                                    Bitmap bitmap = listLJZ.get(iNextInt);
                                    if (c661690Pqe != null && c661690Pqe.LIZ.size() > 0 && (c661820PqrRemove = c661690Pqe.LIZ.remove(i6)) != null) {
                                        c661820PqrRemove.LJI = z3;
                                        c661820PqrRemove.LIZ = 1.0f;
                                        c661690Pqe.LIZIZ.add(c661820PqrRemove);
                                        c661820PqrRemove.LIZLLL(bitmap);
                                        c661820PqrRemove.LJI = z3;
                                        c661820PqrRemove.LIZ = 1.0f;
                                        Pair<Integer, Integer> pair2 = this.LJIIZILJ.get(iNextInt2);
                                        c661820PqrRemove.LJII.set(0.0f, 0.0f, pair2.getFirst().intValue(), pair2.getSecond().intValue());
                                        c661820PqrRemove.LIZLLL = fFloatValue;
                                        c661820PqrRemove.LJ = fFloatValue2;
                                        if (z2) {
                                            i = this.LJIJI;
                                            i2 = this.LJIJJ;
                                        } else {
                                            i = this.LJIJJLI;
                                            i2 = this.LJIL;
                                        }
                                        int iNextInt3 = this.LJIILJJIL.nextInt((i * 2) / 3);
                                        int iNextInt4 = this.LJIILJJIL.nextInt(i2);
                                        if (zNextBoolean) {
                                            f = (((this.LJIILIIL + this.LJJ) - i2) + iNextInt4) - this.LJJI;
                                        } else {
                                            f = (((this.LJIILIIL + this.LJJ) + i2) - iNextInt4) + this.LJJI;
                                        }
                                        PointF pointF = new PointF(((this.LJIIL - i) + iNextInt3) - this.LJJI, f % this.LIZ);
                                        float f2 = this.LJIIL;
                                        float f3 = this.LJJI;
                                        PointF pointF2 = new PointF(f2 - f3, (this.LJIILIIL + this.LJJ) - f3);
                                        if (z2) {
                                            i3 = this.LJIJI;
                                            i4 = this.LJIJJ;
                                            j = 2500;
                                        } else {
                                            i3 = this.LJIJJLI;
                                            i4 = this.LJIL;
                                            j = 2000;
                                        }
                                        float f4 = pointF2.x - pointF.x;
                                        float f5 = pointF2.y - pointF.y;
                                        this.LJIJ = (long) ((Math.sqrt((f4 * f4) + (f5 * f5)) / ((int) Math.sqrt((i3 * i3) + (i4 * i4)))) * j);
                                        if (!KtvSettingHelper.LJIIJJI() && !KtvSettingHelper.LJIJJLI()) {
                                            c = 1;
                                            liveDegradeFpsAnimatorOfObject = ValueAnimator.ofObject(new C661850Pqu(LJIIIIZZ(pointF2, pointF)), pointF2, pointF);
                                        } else {
                                            c = 1;
                                            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfObject2 = LiveDegradeFpsAnimator.ofObject((TypeEvaluator) new C661850Pqu(LJIIIIZZ(pointF2, pointF)), pointF2, pointF);
                                            liveDegradeFpsAnimatorOfObject2.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
                                            liveDegradeFpsAnimatorOfObject = liveDegradeFpsAnimatorOfObject2;
                                        }
                                        liveDegradeFpsAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(c661820PqrRemove) { // from class: X.0Pqn
                                            public final AbstractC661840Pqt a;

                                            {
                                                Intrinsics.checkNotNullParameter(c661820PqrRemove, "target");
                                                this.a = c661820PqrRemove;
                                            }

                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                Object animatedValue = animation.getAnimatedValue();
                                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
                                                PointF pointF3 = (PointF) animatedValue;
                                                this.a.LIZLLL = pointF3.x;
                                                this.a.LJ = pointF3.y;
                                            }
                                        });
                                        liveDegradeFpsAnimatorOfObject.setTarget(c661820PqrRemove);
                                        liveDegradeFpsAnimatorOfObject.setDuration(this.LJIJ);
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "rotation", 0.0f, 360.0f);
                                        int iLJIIIIZZ = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ.a = iLJIIIIZZ;
                                        }
                                        liveKtvMidiRenderElementFpsAnimatorLIZ.setDuration(this.LJIJ);
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        Animator[] animatorArr = new Animator[2];
                                        animatorArr[0] = liveKtvMidiRenderElementFpsAnimatorLIZ;
                                        animatorArr[c] = liveDegradeFpsAnimatorOfObject;
                                        animatorSet.playTogether(animatorArr);
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ2 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "alpha", 0.0f, 1.0f);
                                        int iLJIIIIZZ2 = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ2 > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ2.a = iLJIIIIZZ2;
                                        }
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ3 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "scaleX", 0.0f, 1.0f);
                                        int iLJIIIIZZ3 = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ3 > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ3.a = iLJIIIIZZ3;
                                        }
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ4 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "scaleY", 0.0f, 1.0f);
                                        int iLJIIIIZZ4 = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ4 > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ4.a = iLJIIIIZZ4;
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        animatorSet2.setDuration(this.LJIJ / 3);
                                        animatorSet2.setInterpolator(new LinearInterpolator());
                                        animatorSet2.playTogether(liveKtvMidiRenderElementFpsAnimatorLIZ2, liveKtvMidiRenderElementFpsAnimatorLIZ3, liveKtvMidiRenderElementFpsAnimatorLIZ4);
                                        animatorSet2.setTarget(c661820PqrRemove);
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ5 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "alpha", 1.0f, 0.0f);
                                        int iLJIIIIZZ5 = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ5 > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ5.a = iLJIIIIZZ5;
                                        }
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ6 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "scaleX", 1.0f, 0.0f);
                                        int iLJIIIIZZ6 = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ6 > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ6.a = iLJIIIIZZ6;
                                        }
                                        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimatorLIZ7 = LiveKtvMidiRenderElementFpsAnimator.LIZ(c661820PqrRemove, "scaleY", 1.0f, 0.0f);
                                        int iLJIIIIZZ7 = KtvSettingHelper.LJIIIIZZ();
                                        if (iLJIIIIZZ7 > 0) {
                                            liveKtvMidiRenderElementFpsAnimatorLIZ7.a = iLJIIIIZZ7;
                                        }
                                        AnimatorSet animatorSet3 = new AnimatorSet();
                                        animatorSet3.setDuration(this.LJIJ / 5);
                                        animatorSet3.setInterpolator(new LinearInterpolator());
                                        animatorSet3.setStartDelay(this.LJIJ - animatorSet3.getDuration());
                                        animatorSet3.playTogether(liveKtvMidiRenderElementFpsAnimatorLIZ5, liveKtvMidiRenderElementFpsAnimatorLIZ6, liveKtvMidiRenderElementFpsAnimatorLIZ7);
                                        animatorSet3.setTarget(c661820PqrRemove);
                                        AnimatorSet animatorSet4 = new AnimatorSet();
                                        animatorSet4.playTogether(animatorSet2, animatorSet, animatorSet3);
                                        animatorSet4.setInterpolator(new LinearInterpolator());
                                        animatorSet4.setTarget(c661820PqrRemove);
                                        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0Pqv
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                super.onAnimationEnd(animation);
                                                c661690Pqe.LIZ(c661820PqrRemove);
                                            }
                                        });
                                        animatorSet4.start();
                                    }
                                    if (!z4) {
                                        z4 = true;
                                        z3 = true;
                                        i6 = 0;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
        arrayList.add(new C661680Pqd());
        this.f6747m = arrayList;
        LIZIZ();
        this.o = "midi";
    }

    @Override // X.C0PXB
    public final void eb(InterfaceC656350Pi2 model, InterfaceC661320Pq3 interfaceC661320Pq3) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.l != null) {
            if (this.k.LIZJ() == 1) {
                C657210PjQ c657210PjQ = this.i;
                c657210PjQ.LJIIIZ = 1000L;
                c657210PjQ.LJIIJ = 2500L;
                c657210PjQ.LJIIJJI = 3500L;
                float f = c657210PjQ.LIZ / 3500;
                c657210PjQ.LJIIL = f;
                c657210PjQ.LJIILIIL = (int) (c657210PjQ.LIZIZ / (f * 2.0f));
            } else {
                C657210PjQ c657210PjQ2 = this.i;
                c657210PjQ2.LJIIIZ = 1360L;
                c657210PjQ2.LJIIJ = 3470L;
                c657210PjQ2.LJIIJJI = 4830L;
                float f2 = c657210PjQ2.LIZ / 4830;
                c657210PjQ2.LJIIL = f2;
                c657210PjQ2.LJIILIIL = (int) (c657210PjQ2.LIZIZ / (f2 * 2.0f));
            }
            Iterator it = ((ArrayList) this.f6747m).iterator();
            while (it.hasNext()) {
                AbstractC657220PjR abstractC657220PjR = (AbstractC657220PjR) it.next();
                C657210PjQ toneMapHelper = this.i;
                abstractC657220PjR.getClass();
                Intrinsics.checkNotNullParameter(toneMapHelper, "toneMapHelper");
                abstractC657220PjR.LJFF = toneMapHelper;
                C657230PjS dataCenter = this.j;
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                abstractC657220PjR.LJIIIZ = dataCenter;
                InterfaceC661320Pq3 strategy = this.k;
                Intrinsics.checkNotNullParameter(strategy, "strategy");
                abstractC657220PjR.LIZLLL = strategy;
                abstractC657220PjR.LIZLLL(model);
            }
        }
    }

    @Override // X.C0PXB
    public final void p1(C656340Pi1 scoreInfo, Long l, boolean z) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        Iterator it = ((ArrayList) this.f6747m).iterator();
        while (it.hasNext()) {
            ((AbstractC657220PjR) it.next()).LIZIZ(scoreInfo, l, z);
        }
    }

    @Override // X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Function2<Boolean, Long, Unit> oneDrawCallback = getOneDrawCallback();
        if (oneDrawCallback != null) {
            oneDrawCallback.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
