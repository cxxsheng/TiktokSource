package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.AbstractC652810PcK;
import X.AbstractC652820PcL;
import X.C0PYQ;
import X.C0XNL;
import X.C269880Ab9;
import X.C652170PbI;
import X.C652210PbM;
import X.C652870PcQ;
import X.C652880PcR;
import X.C668970Q5s;
import Y.AUListenerS165S0300000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.push.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class CommonLyricDisplayView extends AbstractC652810PcK {
    public List<C652880PcR> A;
    public float B;
    public List<C652880PcR> C;
    public long D;
    public boolean E;
    public boolean c;
    public long d;
    public long e;
    public int f;
    public float g;
    public final ArrayList<C652880PcR> h;
    public final RectF i;
    public Float j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public int f6696m;
    public int n;
    public ValueAnimator o;
    public boolean p;
    public boolean q;
    public final boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f6697t;
    public final float u;
    public final Map<String, Float> v;
    public final Map<String, Rect> w;
    public final Map<String, Rect> x;
    public final boolean y;
    public int z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonLyricDisplayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0PYO
    public final View asView() {
        return this;
    }

    @Override // X.C0PYO
    public final void updateDynamicPaintColor() {
    }

    public final int getAddedLines() {
        return this.z;
    }

    public final int getAnimationY() {
        return this.n;
    }

    public final boolean getCountDownEnable() {
        return this.y;
    }

    public final float getCurLinePorgress() {
        return this.g;
    }

    public final int getCurShowIndex() {
        return this.f6696m;
    }

    public final int getCurToAddLineIndex() {
        return this.f;
    }

    public final long getCurrMusicProcess() {
        return this.d;
    }

    @Override // X.AbstractC652810PcK, X.C0PYO
    public int getCurrentIndex() {
        return this.f6696m;
    }

    @Override // X.AbstractC652810PcK, X.C0PYO
    public ArrayList<C652880PcR> getCurrentLyrics() {
        return this.h;
    }

    public final boolean getDrawOptEnable() {
        return this.s;
    }

    public final RectF getDynamicRectF() {
        return this.i;
    }

    public final boolean getInScroll() {
        return this.c;
    }

    public final long getLastMusicProcess() {
        return this.e;
    }

    public final ArrayList<C652880PcR> getLyricsLineInfos() {
        return this.h;
    }

    public final Rect getLyricsRect() {
        return this.k;
    }

    public final ValueAnimator getScrollAnimator() {
        return this.o;
    }

    @Override // X.AbstractC652810PcK, X.C0PYO
    public Paint.Align getTextAlign() {
        return Paint.Align.CENTER;
    }

    public final int getlyricsLineCount() {
        return this.h.size();
    }

    public void onConfigComplete() {
        ValueAnimator valueAnimator = this.f6697t;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        this.f6697t = ValueAnimator.ofFloat(this.u, getConfig().LIZJ);
    }

    @Override // X.C0PYO
    public final boolean isFinishDrawLastLine() {
        int i = this.f6696m;
        if (i <= 0 || i != this.h.size() - 1 || this.h.get(this.f6696m).LJI == null) {
            return false;
        }
        int[] iArr = this.h.get(this.f6696m).LJI;
        Intrinsics.checkNotNull(iArr);
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        if (this.h.get(this.f6696m).LIZIZ + i2 > this.d) {
            return false;
        }
        return true;
    }

    public void release() {
        this.f = 0;
        this.d = 0L;
        this.f6696m = 0;
        this.h.clear();
        this.C = null;
        this.i.setEmpty();
        invalidate();
        this.j = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C269880Ab9.LIZIZ());
        sb.append("-lyric");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(BuildConfig.BUILD_TYPE);
        sb2.append(", invoke class :");
        sb2.append(CommonLyricDisplayView.class.getSimpleName());
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
    }

    public final void setAddedLines(int i) {
        this.z = i;
    }

    public final void setAnimating(boolean z) {
        this.p = z;
    }

    public final void setAnimatingHide(boolean z) {
        this.q = z;
    }

    public final void setAnimationY(int i) {
        this.n = i;
    }

    public final void setCurLinePorgress(float f) {
        this.g = f;
    }

    public final void setCurShowIndex(int i) {
        this.f6696m = i;
    }

    public final void setCurToAddLineIndex(int i) {
        this.f = i;
    }

    public final void setCurrMusicProcess(long j) {
        this.d = j;
    }

    public final void setDrawOptEnable(boolean z) {
        this.s = z;
    }

    public final void setInScroll(boolean z) {
        this.c = z;
    }

    public final void setLastMusicProcess(long j) {
        this.e = j;
    }

    public final void setScrollAnimator(ValueAnimator valueAnimator) {
        this.o = valueAnimator;
    }

    public void renderLyricsByPlayTime(long j) {
        this.d = j;
        int iLJ = LJ(j);
        this.e = j;
        if (this.f6696m != iLJ && !this.p) {
            LJII(iLJ);
        }
        invalidate();
    }

    private final float LJI(String str) {
        Float fValueOf;
        if (str != null) {
            if (((LinkedHashMap) this.v).get(str) != null) {
                fValueOf = (Float) ((LinkedHashMap) this.v).get(str);
            } else {
                float fMeasureText = getConfig().LJIIJ.measureText(str);
                this.v.put(str, Float.valueOf(fMeasureText));
                fValueOf = Float.valueOf(fMeasureText);
            }
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final Rect LJFF(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (((LinkedHashMap) this.w).get(text) != null) {
            Rect rect = (Rect) ((LinkedHashMap) this.w).get(text);
            if (rect == null) {
                return new Rect();
            }
            return rect;
        }
        Rect rect2 = new Rect();
        getConfig().LJIIJ.getTextBounds(text, 0, text.length(), rect2);
        this.w.put(text, rect2);
        return rect2;
    }

    @Override // X.AbstractC652810PcK, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.CommonLyricDisplayView", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_CommonLyricDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZIZ(List<C652880PcR> list) {
        if (this.E && list != null && list.size() > 0 && list.get(0).LIZIZ > 3000) {
            this.f = 1;
            if (this.z < 1) {
                C652880PcR c652880PcR = new C652880PcR();
                c652880PcR.LJII = true;
                c652880PcR.LIZIZ = list.get(0).LIZIZ - 3000;
                c652880PcR.LIZLLL = "...";
                c652880PcR.LJFF = new String[]{".", ".", "."};
                c652880PcR.LJI = new int[]{1000, 1000, 1000};
                this.h.add(c652880PcR);
            }
        }
    }

    public void LIZJ(long j) {
        float fLJI;
        String str;
        if (this.f6696m >= this.h.size()) {
            return;
        }
        C652880PcR c652880PcR = this.h.get(this.f6696m);
        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
        C652880PcR c652880PcR2 = c652880PcR;
        float fLJI2 = LJI(c652880PcR2.LIZLLL);
        long j2 = j - c652880PcR2.LIZIZ;
        StringBuilder sb = new StringBuilder();
        Integer num = c652880PcR2.LJIILIIL;
        if (num != null && num.intValue() > 0) {
            float fIntValue = j2 / num.intValue();
            this.g = fIntValue;
            if (fIntValue > 1.0f) {
                this.g = 1.0f;
            }
            if (Intrinsics.areEqual(this.j, this.g)) {
                return;
            }
            this.j = Float.valueOf(this.g);
            getConfig().LJII.LIZ(this.i, getMeasuredHeight(), getMeasuredWidth(), fLJI2, fLJI2 * this.g, true);
            return;
        }
        int[] iArr = c652880PcR2.LJI;
        if (iArr != null) {
            int length = iArr.length;
            long j3 = 0;
            for (int i = 0; i < length; i++) {
                long j4 = iArr[i];
                j3 += j4;
                String[] strArr = c652880PcR2.LJFF;
                if (strArr == null || (str = strArr[i]) == null) {
                    str = "";
                }
                if (j2 < j3) {
                    if (i > 0) {
                        j2 -= j3 - j4;
                    }
                    fLJI = (LJI(str) / iArr[i]) * j2;
                } else {
                    sb.append(str);
                }
            }
            fLJI = 0.0f;
        } else {
            fLJI = 0.0f;
        }
        getConfig().LJII.LIZ(this.i, getMeasuredHeight(), getMeasuredWidth(), fLJI2, fLJI + LJI(sb.toString()), true);
    }

    public final int LJ(long j) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            if (this.h.get(i).LIZ != 1 || !this.y) {
                if (j < this.h.get(0).LIZIZ) {
                    break;
                }
                if (j < this.h.get(i).LIZIZ && i > 0) {
                    if (getConfig().LJIILIIL == 3) {
                        LIZJ(j);
                    }
                    int i2 = i - 1;
                    if (this.y) {
                        C652880PcR c652880PcR = this.h.get(i2);
                        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
                        if (C652870PcQ.LIZ(c652880PcR)) {
                            return i2 - 1;
                        }
                        return i2;
                    }
                    return i2;
                }
                if (i == this.h.size() - 1 && j >= this.h.get(i).LIZIZ) {
                    if (getConfig().LJIILIIL == 3) {
                        LIZJ(j);
                    }
                    return this.h.size() - 1;
                }
            }
        }
        return 0;
    }

    public void LJII(final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currMusicProcess:");
        sb.append(this.d);
        sb.append(",nextShowIndex:");
        sb.append(i);
        sb.append(',');
        sb.append(this.h.get(i));
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(CommonLyricDisplayView.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.o;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimator3 = this.o;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator4 = this.o;
            if (valueAnimator4 != null) {
                valueAnimator4.removeAllListeners();
            }
            this.n = 0;
        }
        this.p = true;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.k.height());
        this.o = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(230L);
        }
        ValueAnimator valueAnimator5 = this.o;
        if (valueAnimator5 != null) {
            valueAnimator5.addUpdateListener(new AUListenerS165S0300000_15(this, intRef2, intRef, 0));
        }
        ValueAnimator valueAnimator6 = this.o;
        if (valueAnimator6 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator6, new AnimatorListenerAdapter() { // from class: X.0PcN
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.setAnimationY(0);
                    this.setAnimating(false);
                    this.setCurShowIndex(i);
                    this.setInScroll(false);
                    this.getDynamicRectF().left = 0.0f;
                    this.invalidate();
                }
            });
        }
        ValueAnimator valueAnimator7 = this.o;
        if (valueAnimator7 != null) {
            valueAnimator7.start();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C652880PcR c652880PcR;
        boolean z;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        int iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
        if (this.f6696m < this.h.size() && (c652880PcR = this.h.get(this.f6696m)) != null) {
            String str = c652880PcR.LIZLLL;
            if (str == null) {
                str = "";
            }
            this.k.set(LJFF(str));
            AbstractC652820PcL abstractC652820PcL = getConfig().LJII;
            int measuredWidth = getMeasuredWidth();
            getMeasuredHeight();
            float fLIZJ = abstractC652820PcL.LIZJ(measuredWidth);
            AbstractC652820PcL abstractC652820PcL2 = getConfig().LJII;
            getMeasuredWidth();
            float fLIZLLL = abstractC652820PcL2.LIZLLL(this.k, getMeasuredHeight(), this.n);
            if (c652880PcR.LJII) {
                ArrayList<Float> arrayListLJ = getConfig().LJII.LJ(fLIZJ);
                if (arrayListLJ == null) {
                    arrayListLJ = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(fLIZJ), Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
                }
                if (this.h.size() >= 2) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((int) (this.h.get(1).LIZIZ - this.d)) / 1000, 3);
                    for (int i = 0; i < iCoerceAtMost; i++) {
                        Float f = arrayListLJ.get(i);
                        Intrinsics.checkNotNullExpressionValue(f, "get(...)");
                        canvas2.drawCircle(f.floatValue(), C652210PbM.LIZ(getConfig().LIZIZ) + fLIZLLL, getConfig().LJII.LIZLLL, getConfig().LJIIL);
                    }
                }
                z = true;
            } else {
                canvas2.drawText(str, fLIZJ, fLIZLLL, getConfig().LJIIJJI);
                z = false;
            }
            int i2 = getConfig().LJI + 1;
            for (int i3 = 1; i3 < i2; i3++) {
                canvas2 = canvas2;
                LIZLLL(canvas2, i3, fLIZJ, fLIZLLL, z);
            }
            canvas2.restoreToCount(iSaveLayer);
            if (getConfig().LJIILIIL == 3 && !c652880PcR.LJII) {
                canvas2.clipRect(this.i);
                canvas2.drawText(str, fLIZJ, fLIZLLL, getConfig().LJIIJ);
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        C0PYQ.LIZ(new ALambdaS119S0101000_15(i, this, 9));
    }

    public void addLyrics(List<C652880PcR> list, long j) {
        if (list != null && !list.isEmpty()) {
            this.C = list;
            if (getConfig().LIZLLL <= 0.0f) {
                if (getWidth() > 0) {
                    getConfig().LJFF(getWidth());
                } else {
                    this.A = list;
                    return;
                }
            }
            this.D = j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addLyrics ");
            sb.append(list.size());
            ALogger.i("mv_lyric", StringBuilderCache.release(sb));
            this.h.clear();
            this.z = 0;
            this.k.setEmpty();
            this.i.setEmpty();
            this.l.setEmpty();
            ((LinkedHashMap) this.v).clear();
            ((LinkedHashMap) this.w).clear();
            ((LinkedHashMap) this.x).clear();
            this.f6696m = 0;
            this.p = false;
            LIZIZ(list);
            for (C652880PcR c652880PcR : list) {
                if (!TextUtils.isEmpty(c652880PcR.LIZLLL)) {
                    adjustAddLyricsLine(c652880PcR, false);
                }
            }
            long j2 = this.d;
            if (j2 > 0) {
                j = j2;
            }
            this.f6696m = LJ(j);
        }
    }

    @Override // X.C0PYO
    public final void adjustAddLyricsLine(C652880PcR lyricsLineInfo, boolean z) {
        int size;
        Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
        float f = getConfig().LIZLLL;
        String str = lyricsLineInfo.LIZLLL;
        Paint paint = getConfig().LJIIJ;
        if (z) {
            size = this.h.size();
        } else {
            size = 0;
        }
        this.z = size;
        this.B = f;
        if (paint.measureText(str) <= f) {
            int i = this.f + 1;
            this.f = i;
            if (this.z < i) {
                if (this.s) {
                    C652170PbI.LIZ(lyricsLineInfo);
                }
                this.h.add(lyricsLineInfo);
                return;
            }
            return;
        }
        if (getConfig().LJIILIIL == 2) {
            C652880PcR c652880PcR = new C652880PcR();
            C652880PcR c652880PcR2 = new C652880PcR();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            String str2 = lyricsLineInfo.LIZLLL;
            if (str2 != null) {
                int length = str2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = str2.charAt(i2);
                    sb.append(cCharAt);
                    if (paint.measureText(sb.toString()) > f) {
                        sb3.append(cCharAt);
                    } else {
                        sb2.append(cCharAt);
                    }
                }
                c652880PcR.LIZIZ = lyricsLineInfo.LIZIZ;
                c652880PcR.LIZLLL = sb2.toString();
                int i3 = this.f + 1;
                this.f = i3;
                if (this.z < i3) {
                    this.h.add(c652880PcR);
                }
                c652880PcR2.LIZIZ = lyricsLineInfo.LIZIZ + ReportExperiment.REPORT_RANDOM_MAX;
                c652880PcR2.LIZLLL = sb3.toString();
                int i4 = this.f + 1;
                this.f = i4;
                if (this.z < i4) {
                    this.h.add(c652880PcR2);
                    return;
                }
                return;
            }
            return;
        }
        if (getConfig().LJIILIIL == 3) {
            C652880PcR c652880PcR3 = new C652880PcR();
            C652880PcR c652880PcR4 = new C652880PcR();
            StringBuilder sb4 = new StringBuilder();
            String[] strArr = lyricsLineInfo.LJFF;
            if (strArr != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                StringBuilder sb5 = new StringBuilder();
                StringBuilder sb6 = new StringBuilder();
                ArrayList arrayList4 = new ArrayList();
                int i5 = lyricsLineInfo.LIZIZ;
                int length2 = strArr.length;
                for (int i6 = 0; i6 < length2; i6++) {
                    String str3 = strArr[i6];
                    sb4.append(str3);
                    if (paint.measureText(sb4.toString()) > f) {
                        arrayList3.add(str3);
                        sb6.append(str3);
                        int[] iArr = lyricsLineInfo.LJI;
                        if (iArr != null && i6 < iArr.length) {
                            arrayList4.add(Integer.valueOf(iArr[i6]));
                        }
                    } else {
                        arrayList.add(str3);
                        sb5.append(str3);
                        int[] iArr2 = lyricsLineInfo.LJI;
                        if (iArr2 != null && i6 < iArr2.length) {
                            arrayList2.add(Integer.valueOf(iArr2[i6]));
                            i5 += iArr2[i6];
                        }
                    }
                }
                c652880PcR3.LIZIZ = lyricsLineInfo.LIZIZ;
                c652880PcR3.LJFF = (String[]) arrayList.toArray(new String[0]);
                c652880PcR3.LJI = new int[arrayList2.size()];
                int size2 = arrayList2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    int[] iArr3 = c652880PcR3.LJI;
                    if (iArr3 != null) {
                        Object obj = arrayList2.get(i7);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        iArr3[i7] = ((Number) obj).intValue();
                    }
                }
                if (this.r) {
                    String string = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c652880PcR3.LIZLLL = StringsKt__StringsKt.trim((CharSequence) string).toString();
                } else {
                    c652880PcR3.LIZLLL = sb5.toString();
                }
                int i8 = this.f + 1;
                this.f = i8;
                if (this.z < i8) {
                    this.h.add(c652880PcR3);
                }
                c652880PcR4.LIZIZ = i5;
                c652880PcR4.LJFF = (String[]) arrayList3.toArray(new String[0]);
                c652880PcR4.LJI = new int[arrayList4.size()];
                int size3 = arrayList4.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    int[] iArr4 = c652880PcR4.LJI;
                    if (iArr4 != null) {
                        Object obj2 = arrayList4.get(i9);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        iArr4[i9] = ((Number) obj2).intValue();
                    }
                }
                c652880PcR4.LIZLLL = sb6.toString();
                int i10 = this.f + 1;
                this.f = i10;
                if (this.z < i10) {
                    this.h.add(c652880PcR4);
                }
                if (this.s) {
                    C652170PbI.LIZ(c652880PcR4);
                    C652170PbI.LIZ(c652880PcR3);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLyricDisplayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ArrayList<>();
        this.i = new RectF();
        this.k = new Rect();
        this.l = new Rect();
        KtvUtilsKt.LIZLLL(20.0f);
        this.r = C668970Q5s.LJIJJ();
        this.s = C668970Q5s.LJJJJZ();
        this.u = 1.0f;
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.y = C668970Q5s.LJIIJJI();
        this.E = true;
    }

    @Override // X.AbstractC652810PcK, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        List<C652880PcR> list;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && ((int) this.B) != i) {
            z = true;
        } else {
            z = false;
        }
        getConfig().LJFF(i);
        if (z && (list = this.C) != null && list.size() > 0) {
            addLyrics(this.C, this.D);
        }
    }

    public final void LIZLLL(Canvas canvas, int i, float f, float f2, boolean z) {
        C652880PcR c652880PcR;
        Rect rect;
        float f3;
        if (this.f6696m + i < this.h.size() && (c652880PcR = this.h.get(this.f6696m + i)) != null) {
            String str = c652880PcR.LIZLLL;
            if (str == null) {
                str = "";
            }
            Rect rect2 = this.l;
            if (((LinkedHashMap) this.x).get(str) != null) {
                rect = (Rect) ((LinkedHashMap) this.x).get(str);
                if (rect == null) {
                    rect = new Rect();
                }
            } else {
                rect = new Rect();
                getConfig().LJIIIIZZ.getTextBounds(str, 0, str.length(), rect);
                this.x.put(str, rect);
            }
            rect2.set(rect);
            if (z) {
                f3 = getConfig().LIZIZ;
            } else {
                f3 = 0.0f;
            }
            if (canvas != null) {
                canvas.drawText(str, f, f2 + (this.l.height() * i) + (C652210PbM.LIZ(getConfig().LIZ) * i) + C652210PbM.LIZ(f3), getConfig().LJIIIIZZ);
            }
        }
    }
}
