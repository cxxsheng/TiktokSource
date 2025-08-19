package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.AbstractC652820PcL;
import X.C0PYX;
import X.C0XNL;
import X.C269880Ab9;
import X.C281560Atz;
import X.C652210PbM;
import X.C652880PcR;
import X.C668970Q5s;
import Y.AUListenerS165S0300000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvSingAndListenerLyricViewV2 extends C281560Atz {
    public int F;
    public final int G;
    public final RectF H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6700J;
    public final int K;
    public final List<C0PYX> L;
    public boolean M;

    public final boolean getForbidPendingLine() {
        return this.M;
    }

    public final RectF getLastDynamicRectF() {
        return this.H;
    }

    public final int getPenddingLine() {
        return this.F;
    }

    public final void setPenddingLine(int i) {
        this.F = i;
    }

    public final void setForbidPendingLine(boolean z) {
        invalidate();
        this.M = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && !this.I && (!getLyricsLineInfos().isEmpty())) {
            this.I = true;
        }
    }

    @Override // X.C281560Atz, com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.AbstractC652810PcK, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.KtvSingAndListenerLyricViewV2", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_KtvSingAndListenerLyricViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView
    public final void LJII(final int i) {
        ValueAnimator scrollAnimator = getScrollAnimator();
        if (scrollAnimator != null && scrollAnimator.isRunning()) {
            ValueAnimator scrollAnimator2 = getScrollAnimator();
            if (scrollAnimator2 != null) {
                scrollAnimator2.cancel();
            }
            ValueAnimator scrollAnimator3 = getScrollAnimator();
            if (scrollAnimator3 != null) {
                scrollAnimator3.removeAllUpdateListeners();
            }
            ValueAnimator scrollAnimator4 = getScrollAnimator();
            if (scrollAnimator4 != null) {
                scrollAnimator4.removeAllListeners();
            }
            setAnimationY(0);
        }
        setAnimating(true);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        setScrollAnimator(ValueAnimator.ofInt(0, getLyricsRect().height()));
        ValueAnimator scrollAnimator5 = getScrollAnimator();
        if (scrollAnimator5 != null) {
            scrollAnimator5.setDuration(230L);
        }
        ValueAnimator scrollAnimator6 = getScrollAnimator();
        if (scrollAnimator6 != null) {
            scrollAnimator6.addUpdateListener(new AUListenerS165S0300000_15(this, intRef2, intRef, 1));
        }
        ValueAnimator scrollAnimator7 = getScrollAnimator();
        if (scrollAnimator7 != null) {
            TimonTransmit.android_animation_Animator_addListener(scrollAnimator7, new AnimatorListenerAdapter() { // from class: X.0PcM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setInScroll(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setAnimationY(0);
                    this.a.setAnimating(false);
                    this.a.setCurShowIndex(i);
                    this.a.setInScroll(false);
                    this.a.getDynamicRectF().left = 0.0f;
                    this.a.invalidate();
                }
            });
        }
        ValueAnimator scrollAnimator8 = getScrollAnimator();
        if (scrollAnimator8 != null) {
            scrollAnimator8.start();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.C0PYO
    public final void renderLyricsByPlayTime(long j) {
        setCurrMusicProcess(j);
        int iLJ = LJ(j);
        setLastMusicProcess(j);
        if (getCurShowIndex() != iLJ && !this.p) {
            if (iLJ > 0 && iLJ < getCurShowIndex() && Math.abs(iLJ - getCurShowIndex()) < this.K) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findCurrentIndex error:");
                sb.append(iLJ);
                sb.append(", current:");
                sb.append(getCurShowIndex());
                sb.append("---playTime:");
                sb.append(j);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C269880Ab9.LIZIZ());
                sb2.append("-lyric");
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(", invoke class :");
                sb3.append("KtvSingAndListenerLyricViewV2");
                ALogger.i(strRelease2, StringBuilderCache.release(sb3));
            } else {
                LJII(iLJ);
            }
        } else if (this.f6700J) {
            invalidate();
            this.f6700J = false;
        }
        if (!Intrinsics.areEqual(getDynamicRectF(), this.H) && !getInScroll()) {
            invalidate();
            this.H.set(getDynamicRectF());
        }
        long currMusicProcess = getCurrMusicProcess();
        Iterator it = ((ArrayList) this.L).iterator();
        while (it.hasNext()) {
            ((C0PYX) it.next()).LIZ(currMusicProcess);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, android.view.View
    public final void onDraw(Canvas canvas) {
        C652880PcR c652880PcR;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getCurrMusicProcess() >= 0 && getCurShowIndex() < getLyricsLineInfos().size() && (c652880PcR = getLyricsLineInfos().get(getCurShowIndex())) != null) {
            String str = c652880PcR.LIZLLL;
            if (str == null) {
                str = "";
            }
            getLyricsRect().set(LJFF(str));
            AbstractC652820PcL abstractC652820PcL = getConfig().LJII;
            int measuredWidth = getMeasuredWidth();
            getMeasuredHeight();
            float fLIZJ = abstractC652820PcL.LIZJ(measuredWidth);
            AbstractC652820PcL abstractC652820PcL2 = getConfig().LJII;
            getMeasuredWidth();
            float fLIZLLL = abstractC652820PcL2.LIZLLL(getLyricsRect(), getMeasuredHeight(), getAnimationY());
            if (getInScroll()) {
                this.F = getConfig().LJI + 1;
            } else {
                this.F = getConfig().LJI;
            }
            if (this.M) {
                this.F = 0;
            }
            int i = this.F;
            for (int i2 = 1; i2 < i; i2++) {
                LIZLLL(canvas, i2, fLIZJ, fLIZLLL, c652880PcR.LJII);
            }
            if (c652880PcR.LJII) {
                ArrayList<Float> arrayListLJ = getConfig().LJII.LJ(fLIZJ);
                if (arrayListLJ == null) {
                    arrayListLJ = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(fLIZJ), Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
                }
                if (getLyricsLineInfos().size() >= 2) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((int) (getLyricsLineInfos().get(1).LIZIZ - getCurrMusicProcess())) / 1000, 3);
                    for (int i3 = 0; i3 < iCoerceAtMost; i3++) {
                        Float f = arrayListLJ.get(i3);
                        Intrinsics.checkNotNullExpressionValue(f, "get(...)");
                        canvas.drawCircle(f.floatValue(), C652210PbM.LIZ(getConfig().LIZIZ) + fLIZLLL, getConfig().LJII.LIZLLL, getConfig().LJIIL);
                    }
                }
            } else {
                canvas.save();
                if (getConfig().LJIILIIL == 3) {
                    canvas.clipRect(0.0f, 0.0f, getDynamicRectF().left, getDynamicRectF().bottom);
                }
                if (getConfig().LJIIIZ != null) {
                    Paint paint = getConfig().LJIIJ;
                    Float f2 = getConfig().LJIIIZ;
                    if (f2 != null) {
                        fFloatValue = f2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    paint.setStrokeWidth(fFloatValue);
                    canvas.drawText(str, fLIZJ, fLIZLLL, getConfig().LJIIJ);
                    getConfig().LJIIJ.setStrokeWidth(0.0f);
                }
                canvas.drawText(str, fLIZJ, fLIZLLL, getConfig().LJIIJJI);
                canvas.restore();
                if (getConfig().LJIILIIL == 3) {
                    canvas.clipRect(getDynamicRectF());
                    canvas.drawText(str, fLIZJ, fLIZLLL, getConfig().LJIIJ);
                }
            }
            if (getVisibility() == 0 && !this.I) {
                this.I = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvSingAndListenerLyricViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.F = 2;
        this.G = 4;
        this.H = new RectF();
        this.K = ((Number) C668970Q5s.LLLIIL.getValue(null, C668970Q5s.LIZ[168])).intValue();
        this.L = new ArrayList();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView, X.C0PYO
    public final void addLyrics(List<C652880PcR> list, long j) {
        super.addLyrics(list, j);
        getConfig().LJII.LIZ(getDynamicRectF(), getMeasuredHeight(), getMeasuredWidth(), getMeasuredWidth(), 0.0f, true);
        this.f6700J = true;
    }
}
