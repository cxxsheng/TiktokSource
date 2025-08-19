package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.AbstractC652820PcL;
import X.C0XNL;
import X.C1621630sBy;
import X.C1752906my;
import X.C652210PbM;
import X.C652780PcH;
import X.C652880PcR;
import X.C652980Pcb;
import X.C668970Q5s;
import Y.AUListenerS200S0100000_15;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes8.dex */
public class KtvAnchorLyricsDisplayView extends View {
    public float A;
    public final Map<String, Float> B;
    public final Map<String, Rect> C;
    public final Map<String, Rect> D;
    public float E;
    public float F;
    public AbstractC652820PcL G;
    public final boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C652780PcH f6704J;
    public final Map<String, Function1<Long, Unit>> a;
    public long b;
    public int c;
    public boolean d;
    public final ArrayList<C652880PcR> e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final RectF i;
    public final Paint j;
    public final Paint k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public int f6705m;
    public int n;
    public final Rect o;
    public final Rect p;
    public int q;
    public ValueAnimator r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f6706t;
    public float u;
    public Paint.Align v;
    public int w;
    public boolean x;
    public boolean y;
    public ValueAnimator z;

    public int getAddedLyricsLineByLine() {
        return 0;
    }

    public final C652780PcH getConfig() {
        return this.f6704J;
    }

    public final int getCurShowIndex() {
        return this.n;
    }

    public final int getCurToAddLineIndex() {
        return this.c;
    }

    public final boolean getForbidPendingLine() {
        return this.x;
    }

    public final boolean getHasAddedFullLyrics() {
        return this.d;
    }

    public final ArrayList<C652880PcR> getLyricsLineInfos() {
        return this.e;
    }

    public final float getOneLineMaxWidth() {
        return this.u;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ((LinkedHashMap) this.a).clear();
        super.onDetachedFromWindow();
    }

    public final void setCurShowIndex(int i) {
        this.n = i;
    }

    public final void setCurToAddLineIndex(int i) {
        this.c = i;
    }

    public final void setHasAddedFullLyrics(boolean z) {
        this.d = z;
    }

    public final void setOneLineMaxWidth(float f) {
        this.u = f;
    }

    public final void setForbidPendingLine(boolean z) {
        invalidate();
        this.x = z;
    }

    public final void LIZ(Function1 onProgress) {
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        this.a.put("KtvComponentFeedView", onProgress);
    }

    public final float LIZLLL(String str) {
        Float fValueOf;
        if (KtvSettingHelper.LJIIJJI()) {
            if (str != null) {
                if (((LinkedHashMap) this.B).get(str) != null) {
                    fValueOf = (Float) ((LinkedHashMap) this.B).get(str);
                } else {
                    float fMeasureText = this.f.measureText(str);
                    this.B.put(str, Float.valueOf(fMeasureText));
                    fValueOf = Float.valueOf(fMeasureText);
                }
                if (fValueOf != null) {
                    return fValueOf.floatValue();
                }
                return 0.0f;
            }
            return 0.0f;
        }
        return this.f.measureText(str);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.v.KtvAnchorLyricsDisplayView", "com_bytedance_android_livesdk_ktvimpl_base_view_KtvAnchorLyricsDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLyricTextAlign(Paint.Align align) {
        Intrinsics.checkNotNullParameter(align, "align");
        this.v = align;
        this.G = C652980Pcb.LIZ(align, this.f6704J.LJI);
        Paint.Align align2 = this.v;
        this.v = align2;
        this.f.setTextAlign(align2);
        this.g.setTextAlign(this.v);
        this.h.setTextAlign(this.v);
        this.j.setTextAlign(this.v);
    }

    public final void LIZIZ(long j) {
        String str;
        if (this.n >= this.e.size()) {
            return;
        }
        C652880PcR c652880PcR = this.e.get(this.n);
        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
        C652880PcR c652880PcR2 = c652880PcR;
        float fLIZLLL = LIZLLL(c652880PcR2.LIZLLL);
        long j2 = j - c652880PcR2.LIZIZ;
        long j3 = 0;
        if (j2 < 0) {
            j2 = 0;
        }
        StringBuilder sb = new StringBuilder();
        int[] iArr = c652880PcR2.LJI;
        float fLIZLLL2 = 0.0f;
        if (iArr != null) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                int i2 = iArr[i];
                j3 += i2;
                String[] strArr = c652880PcR2.LJFF;
                if (strArr == null || (str = strArr[i]) == null) {
                    str = "";
                }
                if (j2 < j3) {
                    if (i > 0) {
                        j2 -= j3 - i2;
                    }
                    fLIZLLL2 = (LIZLLL(str) / iArr[i]) * j2;
                } else {
                    sb.append(str);
                    i++;
                }
            }
        }
        float fLIZLLL3 = fLIZLLL2 + LIZLLL(sb.toString());
        AbstractC652820PcL abstractC652820PcL = this.G;
        if (abstractC652820PcL != null) {
            abstractC652820PcL.LIZ(this.i, getMeasuredHeight(), getMeasuredWidth(), fLIZLLL, fLIZLLL3, this.y);
        }
    }

    public final void LIZJ(Function1<? super C652780PcH, Unit> configFun) {
        Intrinsics.checkNotNullParameter(configFun, "configFun");
        C652780PcH c652780PcH = this.f6704J;
        configFun.invoke(c652780PcH);
        ((LinkedHashMap) this.B).clear();
        ((LinkedHashMap) this.C).clear();
        ((LinkedHashMap) this.D).clear();
        this.f.setTextSize(KtvUtilsKt.LIZLLL(c652780PcH.LIZ));
        this.f.setStyle(Paint.Style.FILL_AND_STROKE);
        this.g.setTextSize(KtvUtilsKt.LIZLLL(c652780PcH.LIZ));
        this.h.setTextSize(KtvUtilsKt.LIZLLL(c652780PcH.LIZ));
        this.j.setTextSize(KtvUtilsKt.LIZLLL(c652780PcH.LIZIZ));
        this.f6706t = c652780PcH.LIZJ;
        this.F = c652780PcH.LIZLLL;
        setOneLineMaxWidth(C1752906my.LIZ(getContext(), c652780PcH.LJ));
        this.w = c652780PcH.LJI;
        setLyricTextAlign(c652780PcH.LJFF);
        Integer num = c652780PcH.LJIIJ;
        if (num != null) {
            this.f.setColor(num.intValue());
        }
        Integer num2 = c652780PcH.LJIIJJI;
        if (num2 != null) {
            this.g.setColor(num2.intValue());
        }
        Integer num3 = c652780PcH.LJIIL;
        if (num3 != null) {
            this.j.setColor(num3.intValue());
        }
        if (c652780PcH.LJII) {
            this.f.setFakeBoldText(true);
            this.g.setFakeBoldText(true);
            this.h.setFakeBoldText(true);
            this.j.setFakeBoldText(true);
        }
        if (c652780PcH.LJIIIIZZ) {
            this.f.setShadowLayer(2.0f, 0.0f, 1.0f, C1621630sBy.LJ(R.color.__res_0x7f062034));
            this.h.setShadowLayer(2.0f, 0.0f, 1.0f, C1621630sBy.LJ(R.color.__res_0x7f062034));
            this.j.setShadowLayer(2.0f, 0.0f, 1.0f, C1621630sBy.LJ(R.color.__res_0x7f062034));
        }
        if (c652780PcH.LJIIIZ) {
            this.f.setLetterSpacing(0.05f);
            this.g.setLetterSpacing(0.05f);
            this.j.setLetterSpacing(0.05f);
        }
        this.y = c652780PcH.LJIILIIL;
        int i = c652780PcH.LJIILJJIL;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                this.E = 1.0f;
                            }
                        } else {
                            this.E = 1.33f;
                        }
                    } else {
                        this.E = 1.286f;
                    }
                } else {
                    this.E = 1.2f;
                }
            } else {
                Integer num4 = c652780PcH.LJIIJ;
                if (num4 != null) {
                    this.g.setColor(num4.intValue());
                }
                this.E = 1.0f;
            }
        } else {
            this.E = 1.2f;
        }
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.A, this.E);
        this.z = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(this, 15));
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(300L);
        }
        if (getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this, 400));
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        r5 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(long r9) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.view.KtvAnchorLyricsDisplayView.LJ(long):void");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C652880PcR c652880PcR;
        float fLIZJ;
        float fLIZLLL;
        Paint paint;
        boolean z;
        int i;
        int i2;
        C652880PcR c652880PcR2;
        float f;
        Rect rect;
        ArrayList<Float> arrayListArrayListOf;
        float f2;
        Rect rect2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
        if (this.n < this.e.size() && (c652880PcR = this.e.get(this.n)) != null) {
            String str = c652880PcR.LIZLLL;
            if (str == null) {
                str = "";
            }
            if (KtvSettingHelper.LJIIJJI()) {
                Rect rect3 = this.o;
                if (((LinkedHashMap) this.C).get(str) != null) {
                    rect2 = (Rect) ((LinkedHashMap) this.C).get(str);
                    if (rect2 == null) {
                        rect2 = new Rect();
                    }
                } else {
                    rect2 = new Rect();
                    this.f.getTextBounds(str, 0, str.length(), rect2);
                    this.C.put(str, rect2);
                }
                rect3.set(rect2);
            } else {
                this.f.getTextBounds(str, 0, str.length(), this.o);
            }
            AbstractC652820PcL abstractC652820PcL = this.G;
            if (abstractC652820PcL != null) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                fLIZJ = abstractC652820PcL.LIZJ(measuredWidth);
            } else {
                fLIZJ = 0.0f;
            }
            AbstractC652820PcL abstractC652820PcL2 = this.G;
            if (abstractC652820PcL2 != null) {
                getMeasuredWidth();
                fLIZLLL = abstractC652820PcL2.LIZLLL(this.o, getMeasuredHeight(), this.q);
            } else {
                fLIZLLL = 0.0f;
            }
            if (c652880PcR.LJII) {
                AbstractC652820PcL abstractC652820PcL3 = this.G;
                if (abstractC652820PcL3 == null || (arrayListArrayListOf = abstractC652820PcL3.LJ(fLIZJ)) == null) {
                    arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(fLIZJ), Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
                }
                if (this.e.size() >= 2) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((int) (this.e.get(1).LIZIZ - this.b)) / 1000, 3);
                    for (int i3 = 0; i3 < iCoerceAtMost; i3++) {
                        Float f3 = arrayListArrayListOf.get(i3);
                        Intrinsics.checkNotNullExpressionValue(f3, "get(...)");
                        float fFloatValue = f3.floatValue();
                        float fLIZ = C652210PbM.LIZ(this.F) + fLIZLLL;
                        AbstractC652820PcL abstractC652820PcL4 = this.G;
                        if (abstractC652820PcL4 != null) {
                            f2 = abstractC652820PcL4.LIZLLL;
                        } else {
                            f2 = 10.0f;
                        }
                        canvas.drawCircle(fFloatValue, fLIZ, f2, this.h);
                    }
                }
                z = true;
            } else {
                if (this.y && this.f6704J.LJIILJJIL != 0) {
                    canvas.drawText(str, fLIZJ, fLIZLLL, this.g);
                } else {
                    if (this.f6705m == 3) {
                        paint = this.f;
                    } else {
                        paint = this.g;
                    }
                    canvas.drawText(str, fLIZJ, fLIZLLL, paint);
                }
                z = false;
            }
            if (this.I) {
                i = 1;
                i2 = this.w + 1;
            } else {
                i = 1;
                i2 = this.w;
            }
            if (!this.x) {
                while (i < i2) {
                    if (this.n + i < this.e.size() && (c652880PcR2 = this.e.get(this.n + i)) != null) {
                        String str2 = c652880PcR2.LIZLLL;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (KtvSettingHelper.LJIIJJI()) {
                            Rect rect4 = this.p;
                            if (((LinkedHashMap) this.D).get(str2) != null) {
                                rect = (Rect) ((LinkedHashMap) this.D).get(str2);
                                if (rect == null) {
                                    rect = new Rect();
                                }
                            } else {
                                rect = new Rect();
                                this.j.getTextBounds(str2, 0, str2.length(), rect);
                                this.D.put(str2, rect);
                            }
                            rect4.set(rect);
                        } else {
                            this.j.getTextBounds(str2, 0, str2.length(), this.p);
                        }
                        if (z) {
                            f = this.F;
                        } else {
                            f = 0.0f;
                        }
                        canvas.drawText(str2, fLIZJ, (this.p.height() * i) + fLIZLLL + (C652210PbM.LIZ(this.f6706t) * i) + C652210PbM.LIZ(f), this.j);
                    }
                    i++;
                }
            }
            this.f6704J.getClass();
            canvas.restoreToCount(iSaveLayer);
            if (this.f6705m == 3 && !c652880PcR.LJII && this.f6704J.LJIILJJIL != 0) {
                canvas.clipRect(this.i);
                if (this.y) {
                    canvas.drawText(str, fLIZJ, fLIZLLL, this.f);
                    return;
                }
                this.f.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
                canvas.drawText(str, fLIZJ, fLIZLLL, this.f);
                this.f.setStrokeWidth(0.0f);
                canvas.drawText(str, fLIZJ, fLIZLLL, this.g);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvAnchorLyricsDisplayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvAnchorLyricsDisplayView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.e = new ArrayList<>();
        Paint paint = new Paint();
        this.f = paint;
        Paint paint2 = new Paint();
        this.g = paint2;
        Paint paint3 = new Paint();
        this.h = paint3;
        this.i = new RectF();
        Paint paint4 = new Paint();
        this.j = paint4;
        Paint paint5 = new Paint();
        this.k = paint5;
        this.l = KtvUtilsKt.LIZLLL(20.0f);
        this.f6705m = 2;
        this.o = new Rect();
        this.p = new Rect();
        this.f6706t = 9.0f;
        this.v = Paint.Align.CENTER;
        this.w = 3;
        this.A = 1.0f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.B = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.C = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        this.D = linkedHashMap3;
        this.E = 1.0f;
        this.H = C668970Q5s.LJIJJ();
        this.f6704J = new C652780PcH();
        paint.setTextSize(KtvUtilsKt.LIZLLL(20.0f));
        Resources resources = context.getResources();
        if (resources != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062033);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
        }
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint2.setTextSize(KtvUtilsKt.LIZLLL(20.0f));
        paint2.setColor(C1621630sBy.LJ(R.color.__res_0x7f062035));
        paint2.setDither(true);
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint3.setTextSize(KtvUtilsKt.LIZLLL(20.0f));
        paint3.setColor(C1621630sBy.LJ(R.color.__res_0x7f062035));
        paint3.setDither(true);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint4.setTextSize(KtvUtilsKt.LIZLLL(16.0f));
        Resources resources2 = context.getResources();
        paint4.setColor(resources2 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.__res_0x7f062033) : -1);
        paint4.setDither(true);
        paint4.setAntiAlias(true);
        paint4.setTextAlign(Paint.Align.CENTER);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        linkedHashMap.clear();
        linkedHashMap2.clear();
        linkedHashMap3.clear();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k.setShader(new LinearGradient(0.0f, getMeasuredHeight() - this.l, 0.0f, getMeasuredHeight(), 0, -1, Shader.TileMode.CLAMP));
        setOneLineMaxWidth(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged(on size changed):");
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append(',');
        sb.append(i3);
        sb.append(',');
        sb.append(i4);
        sb.append(".properties:");
        sb.append(getWidth());
        sb.append(',');
        sb.append(getHeight());
        sb.append(',');
        sb.append(getMeasuredWidth());
        sb.append(',');
        sb.append(getMeasuredHeight());
        ALogger.i("KtvLyricsView", StringBuilderCache.release(sb));
    }
}
