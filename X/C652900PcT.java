package X;

import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652900PcT extends CommonLyricDisplayView implements InterfaceC654430Pew {
    public float F;
    public float G;
    public float H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public Function2<? super Boolean, ? super Long, Unit> f1958J;
    public final int K;
    public Paint L;
    public final C652970Pca M;
    public ValueAnimator N;

    /* renamed from: O, reason: collision with root package name */
    public ValueAnimator f1959O;
    public AnimatorSet P;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView
    public final void LIZIZ(List<C652880PcR> list) {
    }

    public final C652970Pca getAlignController() {
        return this.M;
    }

    public final AnimatorSet getAlphaAnimSet() {
        return this.P;
    }

    public final ValueAnimator getAlphaHide() {
        return this.N;
    }

    public final ValueAnimator getAlphaShow() {
        return this.f1959O;
    }

    public final int getInterlude_gap() {
        return this.K;
    }

    public final float getMiddleBaseDynamicPaint() {
        return this.H;
    }

    public final float getMiddleBaseOtherPaint() {
        return this.G;
    }

    public final float getMiddleBaseShowPaint() {
        return this.F;
    }

    @Override // X.InterfaceC654430Pew
    public Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.f1958J;
    }

    @Override // X.InterfaceC654460Pez
    public String getTypeName() {
        return this.I;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.C0PYO
    public final void onConfigComplete() {
        LyricsDisplayConfig config = getConfig();
        C652970Pca c652970Pca = this.M;
        config.getClass();
        Intrinsics.checkNotNullParameter(c652970Pca, "<set-?>");
        config.LJII = c652970Pca;
        Paint.FontMetrics fontMetrics = getConfig().LJIIJ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
        this.F = LIZ(fontMetrics);
        Paint.FontMetrics fontMetrics2 = getConfig().LJIIIIZZ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics2, "getFontMetrics(...)");
        this.G = LIZ(fontMetrics2);
        Paint.FontMetrics fontMetrics3 = getConfig().LJIIJJI.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics3, "getFontMetrics(...)");
        this.H = LIZ(fontMetrics3);
    }

    public final void setAlphaAnimSet(AnimatorSet animatorSet) {
        this.P = animatorSet;
    }

    public final void setAlphaHide(ValueAnimator valueAnimator) {
        this.N = valueAnimator;
    }

    public final void setAlphaShow(ValueAnimator valueAnimator) {
        this.f1959O = valueAnimator;
    }

    public final void setMiddleBaseDynamicPaint(float f) {
        this.H = f;
    }

    public final void setMiddleBaseOtherPaint(float f) {
        this.G = f;
    }

    public final void setMiddleBaseShowPaint(float f) {
        this.F = f;
    }

    @Override // X.InterfaceC654430Pew
    public void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.f1958J = function2;
    }

    public void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.I = str;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView
    public final void LIZJ(long j) {
        this.M.LJI = getCurShowIndex();
        super.LIZJ(j);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.C0PYO
    public final void renderLyricsByPlayTime(long j) {
        setCurrMusicProcess(j);
        int iLJ = LJ(j);
        setLastMusicProcess(j);
        if (getCurShowIndex() != iLJ) {
            LJII(iLJ);
        } else {
            if (this.p) {
                return;
            }
            invalidate();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.AbstractC652810PcK, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.MvLyricView", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_MvLyricView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView
    public final void LJII(final int i) {
        boolean z;
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null && animatorSet.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AnimatorSet animatorSet2 = this.P;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.P;
            if (animatorSet3 != null) {
                animatorSet3.removeAllListeners();
            }
            ValueAnimator valueAnimator = this.f1959O;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            getConfig().LJIIIIZZ.setAlpha(255);
        }
        this.P = new AnimatorSet();
        int alpha = getConfig().LJIIIIZZ.getAlpha();
        AnimatorSet animatorSet4 = this.P;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0PcV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setAnimating(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setAnimating(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setAnimating(true);
                    if (i % 2 == 0 && this.a.getCountDownEnable() && this.a.getLyricsLineInfos().get(i).LJIIIIZZ && this.a.getLyricsLineInfos().size() > i + 1) {
                        ArrayList<C652880PcR> lyricsLineInfos = this.a.getLyricsLineInfos();
                        int i2 = i + 1;
                        C652880PcR c652880PcR = new C652880PcR();
                        c652880PcR.LIZ = 1;
                        lyricsLineInfos.add(i2, c652880PcR);
                    }
                    this.a.setCurShowIndex(i);
                    if (this.a.getCountDownEnable()) {
                        this.a.getDynamicRectF().left = 0.0f;
                        this.a.getDynamicRectF().right = 0.0f;
                    }
                    this.a.invalidate();
                }
            });
        }
        this.N = LJIIIZ(alpha, 0);
        this.f1959O = LJIIIZ(0, 255);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0Pcc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setAnimating(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setAnimating(false);
                this.a.invalidate();
            }
        };
        AnimatorSet animatorSet5 = this.P;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, animatorListenerAdapter);
        }
        ValueAnimator valueAnimator3 = this.N;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0PcP
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setAnimatingHide(true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setAnimatingHide(false);
                    this.a.invalidate();
                }
            });
        }
        AnimatorSet animatorSet6 = this.P;
        if (animatorSet6 != null) {
            animatorSet6.playSequentially(this.N, this.f1959O);
        }
        AnimatorSet animatorSet7 = this.P;
        if (animatorSet7 != null) {
            animatorSet7.setDuration(500L);
        }
        AnimatorSet animatorSet8 = this.P;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, android.view.View
    public final void onDraw(Canvas canvas) {
        int curShowIndex;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getCurShowIndex() < getLyricsLineInfos().size() && getCurShowIndex() >= 0) {
            Function2<Boolean, Long, Unit> oneDrawCallback = getOneDrawCallback();
            if (oneDrawCallback != null) {
                oneDrawCallback.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
            }
            if (!this.q && getConfig().LJIIIIZZ.getAlpha() >= 10) {
                Function1<? super Paint, Unit> function1 = getConfig().LJIILL;
                if (function1 != null) {
                    function1.invoke(getConfig().LJIIIIZZ);
                }
            } else {
                getConfig().LJIIIIZZ.clearShadowLayer();
            }
            if (getLyricsLineInfos().get(getCurShowIndex()).LJIIIIZZ) {
                if (getLyricsLineInfos().size() > 0 && getCurShowIndex() >= getLyricsLineInfos().size() - 1 && (num = getLyricsLineInfos().get(getCurShowIndex()).LJIIL) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = getLyricsLineInfos().get(getCurShowIndex()).LIZJ;
                }
                if (getCurrMusicProcess() - iIntValue > 1000) {
                    int curShowIndex2 = getCurShowIndex() + 1;
                    if (curShowIndex2 < getLyricsLineInfos().size()) {
                        C652880PcR c652880PcR = getLyricsLineInfos().get(curShowIndex2);
                        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
                        C652880PcR c652880PcR2 = c652880PcR;
                        if (getCountDownEnable() && C652870PcQ.LIZ(c652880PcR2)) {
                            curShowIndex2 = getCurShowIndex() + 2;
                            C652880PcR c652880PcR3 = getLyricsLineInfos().get(curShowIndex2);
                            Intrinsics.checkNotNullExpressionValue(c652880PcR3, "get(...)");
                            c652880PcR2 = c652880PcR3;
                        }
                        if (c652880PcR2.LIZIZ < getCurrMusicProcess() + 3000) {
                            LJIIIIZZ(canvas, curShowIndex2, getLyricsLineInfos(), false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            LJIIIIZZ(canvas, getCurShowIndex(), getLyricsLineInfos(), true);
            if (getLyricsLineInfos().get(getCurShowIndex()).LJIIIIZZ) {
                if (getCurrMusicProcess() >= getLyricsLineInfos().get(getCurShowIndex()).LIZJ + 1000) {
                    getConfig().LJIIIIZZ.setAlpha(255);
                    LJIIIIZZ(canvas, getCurShowIndex() + 1, getLyricsLineInfos(), false);
                    return;
                }
                return;
            }
            if (this.q) {
                curShowIndex = getCurShowIndex() - 1;
            } else {
                curShowIndex = getCurShowIndex() + 1;
            }
            LJIIIIZZ(canvas, curShowIndex, getLyricsLineInfos(), false);
        }
    }

    public final ValueAnimator LJIIIZ(int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS200S0100000_15(this, 13));
        return valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C652900PcT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.I = "lyric";
        this.K = C668970Q5s.LJIIZILJ();
        this.L = getConfig().LJIIJ;
        this.M = new C652970Pca();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.C0PYO
    public final void addLyrics(List<C652880PcR> list, long j) {
        super.addLyrics(list, j);
        Iterator<C652880PcR> it = getLyricsLineInfos().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i - 1;
            if (i2 > 5 && getLyricsLineInfos().get(i).LIZIZ - getLyricsLineInfos().get(i2).LIZJ > this.K) {
                getLyricsLineInfos().get(i2).LJIIIIZZ = true;
                getLyricsLineInfos().get(i).LJIIIZ = true;
            }
            i++;
        }
        C652880PcR c652880PcR = (C652880PcR) CollectionsKt___CollectionsKt.lastOrNull((List) getLyricsLineInfos());
        if (c652880PcR != null) {
            c652880PcR.LJIIIIZZ = true;
            int[] iArr = c652880PcR.LJI;
            if (iArr != null) {
                int i3 = 0;
                for (int i4 : iArr) {
                    i3 += i4;
                }
                if (i3 > 0) {
                    c652880PcR.LJIIL = Integer.valueOf(i3 + c652880PcR.LIZIZ);
                }
            }
        }
    }

    public final void LJIIIIZZ(Canvas canvas, int i, ArrayList<C652880PcR> arrayList, boolean z) {
        float f;
        Paint paint;
        if (i < arrayList.size() && i >= 0) {
            String str = arrayList.get(i).LIZLLL;
            if (str == null) {
                str = "";
            }
            if (z) {
                f = this.F;
                paint = getConfig().LJIIJ;
            } else {
                f = this.G;
                paint = getConfig().LJIIIIZZ;
            }
            this.L = paint;
            int i2 = i % 2;
            if (i2 == 0) {
                paint.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(str, 0.0f, (canvas.getHeight() / 4.0f) + f, paint);
            } else {
                paint.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(str, canvas.getWidth(), ((canvas.getHeight() / 4) * 3.0f) + f, paint);
            }
            if (z && getConfig().LJIILIIL == 3) {
                canvas.save();
                canvas.clipRect(getDynamicRectF());
                if (getConfig().LJIILJJIL) {
                    this.L.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
                } else {
                    this.L.setStrokeWidth(0.0f);
                }
                if (i2 == 0) {
                    Paint paint2 = this.L;
                    paint2.setTextAlign(Paint.Align.LEFT);
                    canvas.drawText(str, 0.0f, (canvas.getHeight() / 4.0f) + f, paint2);
                } else {
                    Paint paint3 = this.L;
                    paint3.setTextAlign(Paint.Align.RIGHT);
                    canvas.drawText(str, canvas.getWidth(), ((canvas.getHeight() / 4) * 3.0f) + f, paint3);
                }
                this.L.setStrokeWidth(0.0f);
                if (i2 == 0) {
                    Paint paint4 = getConfig().LJIIJJI;
                    float f2 = this.H;
                    paint4.setTextAlign(Paint.Align.LEFT);
                    canvas.drawText(str, 0.0f, (canvas.getHeight() / 4.0f) + f2, paint4);
                } else {
                    Paint paint5 = getConfig().LJIIJJI;
                    float f3 = this.H;
                    paint5.setTextAlign(Paint.Align.RIGHT);
                    canvas.drawText(str, canvas.getWidth(), ((canvas.getHeight() / 4) * 3.0f) + f3, paint5);
                }
                canvas.restore();
            }
        }
    }
}
