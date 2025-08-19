package X;

import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.push.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0PcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652910PcU extends AbstractRunnableC657260PjV implements C0PYO, InterfaceC654430Pew {
    public float A;
    public float B;
    public volatile long C;
    public ValueAnimator D;
    public ValueAnimator E;
    public AnimatorSet F;
    public volatile boolean G;
    public final RectF H;
    public final C652970Pca I;

    /* renamed from: J, reason: collision with root package name */
    public Function2<? super Boolean, ? super Long, Unit> f1960J;
    public String K;
    public AsyncContext _async_context;
    public CallbackRunnable _d_p;
    public Paint.Align i;
    public boolean j;
    public C0PVZ k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1961m;
    public final int n;
    public final LyricsDisplayConfig o;
    public final ArrayList<C652880PcR> p;
    public List<C652880PcR> q;
    public final Map<String, Float> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public List<C652880PcR> f1962t;
    public Paint u;
    public final Rect v;
    public final Rect w;
    public int x;
    public volatile int y;
    public float z;

    @Override // X.C0PYO
    public final View asView() {
        return this;
    }

    @Override // X.InterfaceC650950PYk
    public final String name() {
        return "MvLyricSurfaceView";
    }

    @Override // X.C0PYO
    public final void updateDynamicPaintColor() {
    }

    @Override // X.C0PYO
    public int getCurrentIndex() {
        return this.y;
    }

    @Override // X.C0PYO
    public ArrayList<C652880PcR> getCurrentLyrics() {
        return this.p;
    }

    @Override // X.C0PYO
    public LyricsDisplayConfig getDisplayConfig() {
        return this.o;
    }

    @Override // X.InterfaceC654430Pew
    public Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.f1960J;
    }

    @Override // X.C0PYO
    public Paint.Align getTextAlign() {
        return Paint.Align.LEFT;
    }

    @Override // X.InterfaceC654460Pez
    public String getTypeName() {
        return this.K;
    }

    @Override // X.C0PYO
    public final void resetCurrMusicProcess() {
        this.C = 0L;
        this.y = 0;
    }

    @Override // X.C0PYO
    public final boolean isFinishDrawLastLine() {
        int i = this.y;
        ArrayList arrayList = new ArrayList(this.p);
        if (i <= 0 || i != arrayList.size() - 1 || ((C652880PcR) arrayList.get(i)).LJI == null) {
            return false;
        }
        int[] iArr = ((C652880PcR) arrayList.get(i)).LJI;
        Intrinsics.checkNotNull(iArr);
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        if (((C652880PcR) arrayList.get(i)).LIZIZ + i2 > this.C) {
            return false;
        }
        return true;
    }

    @Override // X.C0PYO
    public final void onConfigComplete() {
        LyricsDisplayConfig lyricsDisplayConfig = this.o;
        C652970Pca c652970Pca = this.I;
        lyricsDisplayConfig.getClass();
        Intrinsics.checkNotNullParameter(c652970Pca, "<set-?>");
        lyricsDisplayConfig.LJII = c652970Pca;
        Paint.FontMetrics fontMetrics = this.o.LJIIJ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
        float f = fontMetrics.descent;
        float f2 = 2;
        this.z = ((f - fontMetrics.ascent) / f2) - f;
        Paint.FontMetrics fontMetrics2 = this.o.LJIIIIZZ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics2, "getFontMetrics(...)");
        float f3 = fontMetrics2.descent;
        this.A = ((f3 - fontMetrics2.ascent) / f2) - f3;
        Paint.FontMetrics fontMetrics3 = this.o.LJIIJJI.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics3, "getFontMetrics(...)");
        float f4 = fontMetrics3.descent;
        this.B = ((f4 - fontMetrics3.ascent) / f2) - f4;
    }

    @Override // X.C0PYO
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C269880Ab9.LIZIZ());
        sb.append("-lyric-");
        sb.append("MvLyricSurfaceView");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(BuildConfig.BUILD_TYPE);
        sb2.append(", invoke class :");
        sb2.append(C652910PcU.class.getSimpleName());
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
        this.x = 0;
        this.C = 0L;
        this.y = 0;
        this.p.clear();
        this.k = null;
    }

    public void setHideFirstLineLyric(boolean z) {
        this.j = z;
    }

    @Override // X.InterfaceC654430Pew
    public void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.f1960J = function2;
    }

    @Override // X.C0PYO
    public final void updateCurrentState(C0PVZ c0pvz) {
        this.k = c0pvz;
    }

    public void setLyricAlignStyle(Paint.Align align) {
        Intrinsics.checkNotNullParameter(align, "align");
        this.i = align;
    }

    public void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.K = str;
    }

    @Override // X.C0PYO
    public void setLyricOneLineMaxWidth(float f) {
        if (f > 0.0f) {
            this.o.LJFF(f);
        }
    }

    @Override // X.C0PYO
    public void setLyricVisible(int i) {
        setBusinessVisible(i);
        if (getVisibility() != i) {
            setVisibility(i);
        }
    }

    public final float LJIIIZ(String str) {
        Float fValueOf;
        if (str != null) {
            if (((LinkedHashMap) this.r).get(str) != null) {
                fValueOf = (Float) ((LinkedHashMap) this.r).get(str);
            } else {
                float fMeasureText = this.o.LJIIJ.measureText(str);
                this.r.put(str, Float.valueOf(fMeasureText));
                fValueOf = Float.valueOf(fMeasureText);
            }
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 0.0f;
        }
        return 0.0f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.gl.MvLyricSurfaceView", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_gl_MvLyricSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(long j) {
        float fLJIIIZ;
        String str;
        this.I.LJI = this.y;
        int i = this.y;
        ArrayList arrayList = new ArrayList(this.p);
        if (i < arrayList.size() && i >= 0) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C652880PcR c652880PcR = (C652880PcR) obj;
            float fLJIIIZ2 = LJIIIZ(c652880PcR.LIZLLL);
            long j2 = j - c652880PcR.LIZIZ;
            StringBuilder sb = new StringBuilder();
            int[] iArr = c652880PcR.LJI;
            if (iArr != null) {
                int length = iArr.length;
                long j3 = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    long j4 = iArr[i2];
                    j3 += j4;
                    String[] strArr = c652880PcR.LJFF;
                    if (strArr == null || (str = strArr[i2]) == null) {
                        str = "";
                    }
                    if (j2 < j3) {
                        if (i2 > 0) {
                            j2 -= j3 - j4;
                        }
                        fLJIIIZ = (LJIIIZ(str) / iArr[i2]) * j2;
                    } else {
                        sb.append(str);
                    }
                }
                fLJIIIZ = 0.0f;
            } else {
                fLJIIIZ = 0.0f;
            }
            this.o.LJII.LIZ(this.H, getMeasuredHeight(), getMeasuredWidth(), fLJIIIZ2, fLJIIIZ + LJIIIZ(sb.toString()), true);
        }
    }

    public final int LJII(long j) {
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            if (this.p.get(i).LIZ != 1 || !this.l) {
                if (j < this.p.get(0).LIZIZ) {
                    break;
                }
                if (j < this.p.get(i).LIZIZ && i > 0) {
                    if (this.o.LJIILIIL == 3) {
                        LIZLLL(j);
                    }
                    int i2 = i - 1;
                    if (this.l) {
                        C652880PcR c652880PcR = this.p.get(i2);
                        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
                        if (C652870PcQ.LIZ(c652880PcR)) {
                            return i2 - 1;
                        }
                        return i2;
                    }
                    return i2;
                }
                if (i == this.p.size() - 1 && j >= this.p.get(i).LIZIZ) {
                    if (this.o.LJIILIIL == 3) {
                        LIZLLL(j);
                    }
                    return this.p.size() - 1;
                }
            }
        }
        return 0;
    }

    @Override // X.AbstractRunnableC657260PjV
    public final void LIZJ(Canvas canvas) {
        int i;
        int iIntValue;
        Integer num;
        if (this.y < this.p.size() && this.y >= 0) {
            if (this.j && KtvSettingHelper.LJIJ()) {
                if (this.k instanceof C0PWE) {
                    this.C = 1L;
                }
                if (this.y == 0 && this.C == 0 && !(this.k instanceof C0PWE)) {
                    return;
                }
            }
            if (!this.G && this.o.LJIIIIZZ.getAlpha() >= 10) {
                LyricsDisplayConfig lyricsDisplayConfig = this.o;
                Function1<? super Paint, Unit> function1 = lyricsDisplayConfig.LJIILL;
                if (function1 != null) {
                    function1.invoke(lyricsDisplayConfig.LJIIIIZZ);
                }
            } else {
                this.o.LJIIIIZZ.clearShadowLayer();
            }
            if (this.p.get(this.y).LJIIIIZZ) {
                if (this.p.size() > 0 && this.y >= this.p.size() - 1 && (num = this.p.get(this.y).LJIIL) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = this.p.get(this.y).LIZJ;
                }
                if (this.C - iIntValue > 1000) {
                    int i2 = this.y + 1;
                    if (i2 < this.p.size()) {
                        C652880PcR c652880PcR = this.p.get(i2);
                        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
                        C652880PcR c652880PcR2 = c652880PcR;
                        if (this.l && C652870PcQ.LIZ(c652880PcR2)) {
                            i2 = this.y + 2;
                            C652880PcR c652880PcR3 = this.p.get(i2);
                            Intrinsics.checkNotNullExpressionValue(c652880PcR3, "get(...)");
                            c652880PcR2 = c652880PcR3;
                        }
                        if (c652880PcR2.LIZIZ < this.C + 3000 && canvas != null) {
                            LJ(canvas, i2, this.p, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            if (canvas != null) {
                LJ(canvas, this.y, this.p, true);
            }
            if (this.p.get(this.y).LJIIIIZZ) {
                if (this.C < this.p.get(this.y).LIZJ + 1000) {
                    return;
                }
                this.o.LJIIIIZZ.setAlpha(255);
                if (canvas == null) {
                    return;
                }
                LJ(canvas, this.y + 1, this.p, false);
                return;
            }
            if (canvas == null) {
                return;
            }
            if (this.G) {
                i = this.y - 1;
            } else {
                i = this.y + 1;
            }
            LJ(canvas, i, this.p, false);
        }
    }

    @Override // X.C0PYO
    public final void renderLyricsByPlayTime(long j) {
        boolean z;
        if (this.p.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderLyricsByPlayTime  ;; lyricsLineInfos is empty ;; ");
            sb.append(this.C);
            sb.append(" ;; ");
            sb.append(j);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C269880Ab9.LIZIZ());
            sb2.append("-lyric-");
            sb2.append("MvLyricSurfaceView");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", invoke class :");
            sb3.append(C652910PcU.class.getSimpleName());
            ALogger.i(strRelease2, StringBuilderCache.release(sb3));
            return;
        }
        if (this.C > j) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("renderLyricsByPlayTime ;;  currMusicProcess > playTime ;; ");
            sb4.append(this.C);
            sb4.append(" ;; ");
            sb4.append(j);
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(C269880Ab9.LIZIZ());
            sb5.append("-lyric-");
            sb5.append("MvLyricSurfaceView");
            String strRelease4 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease3);
            sb6.append(", invoke class :");
            sb6.append(C652910PcU.class.getSimpleName());
            ALogger.i(strRelease4, StringBuilderCache.release(sb6));
            return;
        }
        this.C = j;
        final int iLJII = LJII(j);
        if (KtvSettingHelper.LJIJ()) {
            if (this.y >= iLJII) {
                return;
            }
        } else if (this.y == iLJII) {
            return;
        }
        AnimatorSet animatorSet = this.F;
        if (animatorSet != null && animatorSet.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AnimatorSet animatorSet2 = this.F;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.F;
            if (animatorSet3 != null) {
                animatorSet3.removeAllListeners();
            }
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.D;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            this.o.LJIIIIZZ.setAlpha(255);
        }
        this.F = new AnimatorSet();
        int alpha = this.o.LJIIIIZZ.getAlpha();
        AnimatorSet animatorSet4 = this.F;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0PcX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getClass();
                    int size = this.a.p.size();
                    int i = iLJII;
                    if (i % 2 == 0) {
                        C652910PcU c652910PcU = this.a;
                        if (c652910PcU.l && i >= 0 && i < size - 1 && c652910PcU.p.get(i).LJIIIIZZ) {
                            int size2 = this.a.p.size();
                            int i2 = iLJII;
                            if (i2 < size2 - 1) {
                                C652880PcR c652880PcR = new C652880PcR();
                                c652880PcR.LIZ = 1;
                                this.a.p.add(i2 + 1, c652880PcR);
                            }
                        }
                    }
                    this.a.y = iLJII;
                    C652910PcU c652910PcU2 = this.a;
                    if (c652910PcU2.l) {
                        c652910PcU2.getClass();
                    }
                }
            });
        }
        this.D = LJIIIIZZ(alpha, 0);
        this.E = LJIIIIZZ(0, 255);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0Pcf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getClass();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getClass();
            }
        };
        AnimatorSet animatorSet5 = this.F;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, animatorListenerAdapter);
        }
        ValueAnimator valueAnimator3 = this.D;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0Pce
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.G = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.G = true;
                }
            });
        }
        AnimatorSet animatorSet6 = this.F;
        if (animatorSet6 != null) {
            animatorSet6.playSequentially(this.D, this.E);
        }
        AnimatorSet animatorSet7 = this.F;
        if (animatorSet7 != null) {
            animatorSet7.setDuration(500L);
        }
        AnimatorSet animatorSet8 = this.F;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
    }

    public final ValueAnimator LJIIIIZZ(int i, int i2) {
        ValueAnimator valueAnimatorOfInt;
        if (KtvSettingHelper.LJIJJLI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfInt = LiveDegradeFpsAnimator.ofInt(i, i2);
            liveDegradeFpsAnimatorOfInt.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
            valueAnimatorOfInt = liveDegradeFpsAnimatorOfInt;
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        }
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS200S0100000_15(this, 12));
        return valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C652910PcU(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = Paint.Align.LEFT;
        this.j = true;
        this.l = C668970Q5s.LJIIJJI();
        this.f1961m = C668970Q5s.LJIJJ();
        this.n = C668970Q5s.LJIIZILJ();
        LyricsDisplayConfig lyricsDisplayConfig = new LyricsDisplayConfig();
        this.o = lyricsDisplayConfig;
        this.p = new ArrayList<>();
        this.r = new LinkedHashMap();
        this.u = lyricsDisplayConfig.LJIIJ;
        this.v = new Rect();
        this.w = new Rect();
        this.H = new RectF();
        this.I = new C652970Pca();
        this.K = "lyric";
    }

    @Override // X.C0PYO
    public final void addLyrics(List<C652880PcR> list, long j) {
        Integer numValueOf;
        this.q = list;
        if (this.o.LIZLLL <= 0.0f) {
            if (getWidth() > 0) {
                this.o.LJFF(getWidth());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C269880Ab9.LIZIZ());
                sb.append("-lyric-");
                sb.append("mv_lyric_glImpl");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addLyrics oneLineMaxWidth <= 0 return");
                sb2.append(", invoke class :");
                sb2.append(C652910PcU.class.getSimpleName());
                ALogger.i(strRelease, StringBuilderCache.release(sb2));
                this.f1962t = list;
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("addLyrics ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb3.append(numValueOf);
        String strRelease2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C269880Ab9.LIZIZ());
        sb4.append("-lyric-");
        sb4.append("mv_lyric_glImpl");
        String strRelease3 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease2);
        sb5.append(", invoke class :");
        sb5.append(C652910PcU.class.getSimpleName());
        ALogger.i(strRelease3, StringBuilderCache.release(sb5));
        this.p.clear();
        this.s = 0;
        this.v.setEmpty();
        this.H.setEmpty();
        this.w.setEmpty();
        ((LinkedHashMap) this.r).clear();
        this.y = 0;
        if (list != null) {
            for (C652880PcR c652880PcR : list) {
                if (!TextUtils.isEmpty(c652880PcR.LIZLLL)) {
                    adjustAddLyricsLine(c652880PcR, false);
                }
            }
        }
        if (this.C > 0) {
            j = this.C;
        }
        this.y = LJII(j);
        if (getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0) {
            measure(0, 0);
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i - 1;
                if (i2 > 5 && list.get(i).LIZIZ - list.get(i2).LIZJ > this.n) {
                    list.get(i2).LJIIIIZZ = true;
                    list.get(i).LJIIIZ = true;
                }
                i++;
            }
            C652880PcR c652880PcR2 = (C652880PcR) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (c652880PcR2 != null) {
                c652880PcR2.LJIIIIZZ = true;
                int[] iArr = c652880PcR2.LJI;
                if (iArr != null) {
                    int i3 = 0;
                    for (int i4 : iArr) {
                        i3 += i4;
                    }
                    if (i3 > 0) {
                        c652880PcR2.LJIIL = Integer.valueOf(i3 + c652880PcR2.LIZIZ);
                    }
                }
            }
        }
    }

    @Override // X.C0PYO
    public final void adjustAddLyricsLine(C652880PcR lyricsLineInfo, boolean z) {
        int size;
        Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
        float f = this.o.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustAddLyricsLine ");
        sb.append(lyricsLineInfo.LIZLLL);
        sb.append(" ;; width == ");
        sb.append(f);
        ALogger.i("MvLyricSurfaceView", StringBuilderCache.release(sb));
        String str = lyricsLineInfo.LIZLLL;
        Paint paint = this.o.LJIIJ;
        if (z) {
            size = this.p.size();
        } else {
            size = 0;
        }
        this.s = size;
        if (paint.measureText(str) <= f) {
            int i = this.x + 1;
            this.x = i;
            if (this.s < i) {
                this.p.add(lyricsLineInfo);
                return;
            }
            return;
        }
        int i2 = this.o.LJIILIIL;
        if (i2 == 2) {
            C652880PcR c652880PcR = new C652880PcR();
            C652880PcR c652880PcR2 = new C652880PcR();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            String str2 = lyricsLineInfo.LIZLLL;
            if (str2 != null) {
                int length = str2.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    sb2.append(cCharAt);
                    if (paint.measureText(sb2.toString()) > f) {
                        sb4.append(cCharAt);
                    } else {
                        sb3.append(cCharAt);
                    }
                }
                c652880PcR.LIZIZ = lyricsLineInfo.LIZIZ;
                c652880PcR.LIZLLL = sb3.toString();
                int i4 = this.x + 1;
                this.x = i4;
                if (this.s < i4) {
                    this.p.add(c652880PcR);
                }
                c652880PcR2.LIZIZ = lyricsLineInfo.LIZIZ + ReportExperiment.REPORT_RANDOM_MAX;
                c652880PcR2.LIZLLL = sb4.toString();
                int i5 = this.x + 1;
                this.x = i5;
                if (this.s < i5) {
                    this.p.add(c652880PcR2);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 3) {
            C652880PcR c652880PcR3 = new C652880PcR();
            C652880PcR c652880PcR4 = new C652880PcR();
            StringBuilder sb5 = new StringBuilder();
            String[] strArr = lyricsLineInfo.LJFF;
            if (strArr != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                StringBuilder sb6 = new StringBuilder();
                StringBuilder sb7 = new StringBuilder();
                ArrayList arrayList4 = new ArrayList();
                int i6 = lyricsLineInfo.LIZIZ;
                int length2 = strArr.length;
                for (int i7 = 0; i7 < length2; i7++) {
                    String str3 = strArr[i7];
                    sb5.append(str3);
                    if (paint.measureText(sb5.toString()) > f) {
                        arrayList3.add(str3);
                        sb7.append(str3);
                        int[] iArr = lyricsLineInfo.LJI;
                        if (iArr != null && i7 < iArr.length) {
                            arrayList4.add(Integer.valueOf(iArr[i7]));
                        }
                    } else {
                        arrayList.add(str3);
                        sb6.append(str3);
                        int[] iArr2 = lyricsLineInfo.LJI;
                        if (iArr2 != null && i7 < iArr2.length) {
                            arrayList2.add(Integer.valueOf(iArr2[i7]));
                            i6 += iArr2[i7];
                        }
                    }
                }
                c652880PcR3.LIZIZ = lyricsLineInfo.LIZIZ;
                c652880PcR3.LJFF = (String[]) arrayList.toArray(new String[0]);
                c652880PcR3.LJI = new int[arrayList2.size()];
                int size2 = arrayList2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    int[] iArr3 = c652880PcR3.LJI;
                    if (iArr3 != null) {
                        Object obj = arrayList2.get(i8);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        iArr3[i8] = ((Number) obj).intValue();
                    }
                }
                if (this.f1961m) {
                    String string = sb6.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c652880PcR3.LIZLLL = StringsKt__StringsKt.trim((CharSequence) string).toString();
                } else {
                    c652880PcR3.LIZLLL = sb6.toString();
                }
                int i9 = this.x + 1;
                this.x = i9;
                if (this.s < i9) {
                    this.p.add(c652880PcR3);
                }
                c652880PcR4.LIZIZ = i6;
                c652880PcR4.LJFF = (String[]) arrayList3.toArray(new String[0]);
                c652880PcR4.LJI = new int[arrayList4.size()];
                int size3 = arrayList4.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    int[] iArr4 = c652880PcR4.LJI;
                    if (iArr4 != null) {
                        Object obj2 = arrayList4.get(i10);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        iArr4[i10] = ((Number) obj2).intValue();
                    }
                }
                c652880PcR4.LIZLLL = sb7.toString();
                int i11 = this.x + 1;
                this.x = i11;
                if (this.s < i11) {
                    this.p.add(c652880PcR4);
                }
            }
        }
    }

    public final void LJI(Canvas canvas, Paint paint, String str, float f) {
        paint.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText(str, canvas.getWidth(), ((canvas.getHeight() / 4) * 3.0f) + f, paint);
    }

    @Override // X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Function2<Boolean, Long, Unit> oneDrawCallback = getOneDrawCallback();
        if (oneDrawCallback != null) {
            oneDrawCallback.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void LJFF(Canvas canvas, int i, String str, float f) {
        Paint.Align align = this.i;
        Paint.Align align2 = Paint.Align.RIGHT;
        if (align == align2) {
            if (i % 2 == 0) {
                Paint paint = this.u;
                paint.setTextAlign(align2);
                canvas.drawText(str, canvas.getWidth(), (canvas.getHeight() / 4.0f) + f, paint);
                return;
            }
            LJI(canvas, this.u, str, f);
            return;
        }
        if (i % 2 == 0) {
            Paint paint2 = this.u;
            paint2.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(str, 0.0f, (canvas.getHeight() / 4.0f) + f, paint2);
            return;
        }
        LJI(canvas, this.u, str, f);
    }

    public final void LJ(Canvas canvas, int i, ArrayList<C652880PcR> arrayList, boolean z) {
        float f;
        Paint paint;
        if (i < arrayList.size() && i >= 0) {
            String str = arrayList.get(i).LIZLLL;
            if (str == null) {
                str = "";
            }
            if (z) {
                f = this.z;
                paint = this.o.LJIIJ;
            } else {
                f = this.A;
                paint = this.o.LJIIIIZZ;
            }
            this.u = paint;
            LJFF(canvas, i, str, f);
            if (z && this.o.LJIILIIL == 3) {
                canvas.save();
                canvas.clipRect(this.H);
                if (this.o.LJIILJJIL) {
                    this.u.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
                } else {
                    this.u.setStrokeWidth(0.0f);
                }
                LJFF(canvas, i, str, f);
                this.u.setStrokeWidth(0.0f);
                Paint.Align align = this.i;
                Paint.Align align2 = Paint.Align.RIGHT;
                if (align == align2) {
                    if (i % 2 == 0) {
                        Paint paint2 = this.o.LJIIJJI;
                        float f2 = this.B;
                        paint2.setTextAlign(align2);
                        canvas.drawText(str, canvas.getWidth(), (canvas.getHeight() / 4.0f) + f2, paint2);
                    } else {
                        LJI(canvas, this.o.LJIIJJI, str, this.B);
                    }
                } else if (i % 2 == 0) {
                    Paint paint3 = this.o.LJIIJJI;
                    float f3 = this.B;
                    paint3.setTextAlign(Paint.Align.LEFT);
                    canvas.drawText(str, 0.0f, (canvas.getHeight() / 4.0f) + f3, paint3);
                } else {
                    LJI(canvas, this.o.LJIIJJI, str, this.B);
                }
                canvas.restore();
            }
        }
    }
}
