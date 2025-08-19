package com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl;

import X.AbstractC657380Pjh;
import X.C0PVZ;
import X.C0PYO;
import X.C0XNL;
import X.C1H1F;
import X.C1H1H;
import X.C652870PcQ;
import X.C652880PcR;
import X.C656440PiB;
import X.C662550Ps2;
import X.C668970Q5s;
import X.InterfaceC654430Pew;
import X.InterfaceC656450PiC;
import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl.MvLyricGLView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MvLyricGLView extends AbstractC657380Pjh implements C0PYO, InterfaceC654430Pew {
    public AsyncContext _async_context;
    public int addedLines;
    public AnimatorSet alphaAnimSet;
    public ValueAnimator alphaHide;
    public ValueAnimator alphaShow;
    public LyricsDisplayConfig config;
    public final boolean countDownEnable;
    public volatile int curShowIndex;
    public int curToAddLineIndex;
    public long currMusicProcess;
    public final C662550Ps2 dynamicCropFilter;
    public final C662550Ps2 dynamicCropFilterForWhiteTxt;
    public float dynamicDistance;
    public final int interlude_gap;
    public volatile boolean isAnimating;
    public volatile boolean isAnimatingHide;
    public float lastAdjustLyricWidth;
    public List<C652880PcR> lastLyric;
    public List<C652880PcR> lastLyricsLineInfoList;
    public long lastOffset;
    public long lastoffset;
    public final KtvMvLyricsBitmapCache lyricsBitmapCache;
    public final ArrayList<C652880PcR> lyricsLineInfos;
    public final Rect lyricsRect;
    public final boolean lyricsTrimEnable;
    public float middleBaseDynamicPaint;
    public float middleBaseOtherPaint;
    public float middleBaseShowPaint;
    public Paint normalLyricPaint;
    public Function2<? super Boolean, ? super Long, Unit> oneDrawCallback;
    public volatile int otherLineAlpha;
    public final Rect pendingLyricsRect;
    public final Map<String, Float> textMeasuredLengthMap;
    public String typeName;

    @Override // X.C0PYO
    public View asView() {
        return this;
    }

    public boolean com_bytedance_android_livesdk_ktvimpl_base_lyrics_gl_MvLyricGLView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.InterfaceC650950PYk
    public String name() {
        return "MvLyricGLView";
    }

    @Override // X.AbstractC657380Pjh, X.AbstractC657390Pji, X.AbstractC657490Pjs, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdk_ktvimpl_base_lyrics_gl_MvLyricGLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // X.C0PYO
    public void resetCurrMusicProcess() {
    }

    public void setHideFirstLineLyric(boolean z) {
    }

    @Override // X.C0PYO
    public void setLyricOneLineMaxWidth(float f) {
    }

    @Override // X.C0PYO
    public void setLyricVisible(int i) {
    }

    @Override // X.C0PYO
    public void updateCurrentState(C0PVZ c0pvz) {
    }

    @Override // X.AbstractC657490Pjs
    public boolean useGLChoreographer() {
        return false;
    }

    @Override // X.C0PYO
    public int getCurrentIndex() {
        return this.curShowIndex;
    }

    @Override // X.C0PYO
    public ArrayList<C652880PcR> getCurrentLyrics() {
        return this.lyricsLineInfos;
    }

    @Override // X.C0PYO
    public LyricsDisplayConfig getDisplayConfig() {
        return this.config;
    }

    @Override // X.InterfaceC654430Pew
    public Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.oneDrawCallback;
    }

    @Override // X.C0PYO
    public Paint.Align getTextAlign() {
        return Paint.Align.LEFT;
    }

    @Override // X.InterfaceC654460Pez
    public String getTypeName() {
        return this.typeName;
    }

    @Override // X.C0PYO
    public void updateDynamicPaintColor() {
        this.lyricsBitmapCache.LIZIZ();
        this.lyricsBitmapCache.LIZ(this.curShowIndex, this.lyricsLineInfos);
    }

    private final void dynamicPreload() {
        this.lyricsBitmapCache.LIZJ(this.lyricsLineInfos, this.curShowIndex, getMeasuredWidth(), getMeasuredHeight(), this.middleBaseShowPaint, this.middleBaseDynamicPaint, this.middleBaseOtherPaint);
    }

    @Override // X.C0PYO
    public void release() {
        this.curToAddLineIndex = 0;
        this.currMusicProcess = 0L;
        this.curShowIndex = 0;
        this.lyricsLineInfos.clear();
        this.lastLyricsLineInfoList = null;
        this.lyricsBitmapCache.LIZIZ();
    }

    public boolean isDrawLastLine() {
        int i = this.curShowIndex;
        ArrayList arrayList = new ArrayList(this.lyricsLineInfos);
        if (i > 0 && i == arrayList.size() - 1 && ((C652880PcR) arrayList.get(i)).LIZJ <= this.currMusicProcess) {
            return true;
        }
        return false;
    }

    @Override // X.C0PYO
    public boolean isFinishDrawLastLine() {
        int i = this.curShowIndex;
        ArrayList arrayList = new ArrayList(this.lyricsLineInfos);
        if (i <= 0 || i != arrayList.size() - 1 || ((C652880PcR) arrayList.get(i)).LJI == null) {
            return false;
        }
        int[] iArr = ((C652880PcR) arrayList.get(i)).LJI;
        Intrinsics.checkNotNull(iArr);
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        if (((C652880PcR) arrayList.get(i)).LIZIZ + i2 > this.currMusicProcess) {
            return false;
        }
        return true;
    }

    @Override // X.C0PYO
    public void onConfigComplete() {
        KtvMvLyricsBitmapCache ktvMvLyricsBitmapCache = this.lyricsBitmapCache;
        LyricsDisplayConfig config = this.config;
        ktvMvLyricsBitmapCache.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        ktvMvLyricsBitmapCache.LIZJ = config;
        Paint.FontMetrics fontMetrics = this.config.LJIIJ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
        this.middleBaseShowPaint = getMiddleLine(fontMetrics);
        Paint.FontMetrics fontMetrics2 = this.config.LJIIIIZZ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics2, "getFontMetrics(...)");
        this.middleBaseOtherPaint = getMiddleLine(fontMetrics2);
        Paint.FontMetrics fontMetrics3 = this.config.LJIIJJI.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics3, "getFontMetrics(...)");
        this.middleBaseDynamicPaint = getMiddleLine(fontMetrics3);
    }

    @Override // X.InterfaceC654430Pew
    public void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.oneDrawCallback = function2;
    }

    public void setLyricAlignStyle(Paint.Align align) {
        Intrinsics.checkNotNullParameter(align, "align");
    }

    public void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.typeName = str;
    }

    private final float getMiddleLine(Paint.FontMetrics fontMetrics) {
        float f = fontMetrics.descent;
        return ((f - fontMetrics.ascent) / 2) - f;
    }

    @Override // X.C0PYO
    public void renderLyricsByPlayTime(long j) {
        if (this.lyricsLineInfos.isEmpty()) {
            return;
        }
        this.currMusicProcess = j;
        int iFindCurrentIndex = findCurrentIndex(j);
        this.lyricsBitmapCache.LIZ(iFindCurrentIndex, this.lyricsLineInfos);
        if (this.curShowIndex != iFindCurrentIndex) {
            startAlphaAnimation(iFindCurrentIndex);
        }
    }

    private final float measureShowText(String str) {
        Float fValueOf;
        if (str != null) {
            if (this.textMeasuredLengthMap.get(str) != null) {
                fValueOf = this.textMeasuredLengthMap.get(str);
            } else {
                float fMeasureText = this.config.LJIIJ.measureText(str);
                this.textMeasuredLengthMap.put(str, Float.valueOf(fMeasureText));
                fValueOf = Float.valueOf(fMeasureText);
            }
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 0.0f;
        }
        return 0.0f;
    }

    private final void calculateLineProgress(long j) {
        String str;
        int i = this.curShowIndex;
        ArrayList arrayList = new ArrayList(this.lyricsLineInfos);
        if (i < arrayList.size() && i >= 0) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C652880PcR c652880PcR = (C652880PcR) obj;
            float fMeasureShowText = measureShowText(c652880PcR.LIZLLL);
            long j2 = j - c652880PcR.LIZIZ;
            StringBuilder sb = new StringBuilder();
            int[] iArr = c652880PcR.LJI;
            float fMeasureShowText2 = 0.0f;
            if (iArr != null) {
                int length = iArr.length;
                long j3 = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    int i3 = iArr[i2];
                    j3 += i3;
                    String[] strArr = c652880PcR.LJFF;
                    if (strArr == null || (str = strArr[i2]) == null) {
                        str = "";
                    }
                    if (j2 < j3) {
                        if (i2 > 0) {
                            j2 -= j3 - i3;
                        }
                        fMeasureShowText2 = (measureShowText(str) / iArr[i2]) * j2;
                    } else {
                        sb.append(str);
                        i2++;
                    }
                }
            }
            this.dynamicDistance = (fMeasureShowText2 + measureShowText(sb.toString())) / fMeasureShowText;
        }
    }

    public MvLyricGLView(Context context) {
        super(context);
        this.countDownEnable = C668970Q5s.LJIIJJI();
        this.lyricsTrimEnable = C668970Q5s.LJIJJ();
        this.interlude_gap = C668970Q5s.LJIIZILJ();
        this.config = new LyricsDisplayConfig();
        this.lyricsBitmapCache = new KtvMvLyricsBitmapCache();
        this.lyricsLineInfos = new ArrayList<>();
        this.dynamicCropFilter = new C662550Ps2();
        this.dynamicCropFilterForWhiteTxt = new C662550Ps2();
        this.textMeasuredLengthMap = new LinkedHashMap();
        this.normalLyricPaint = this.config.LJIIJ;
        this.lyricsRect = new Rect();
        this.pendingLyricsRect = new Rect();
        this.otherLineAlpha = 255;
        this.typeName = "lyric";
    }

    private final int findCurrentIndex(long j) {
        int size = this.lyricsLineInfos.size();
        for (int i = 0; i < size; i++) {
            if (this.lyricsLineInfos.get(i).LIZ != 1 || !this.countDownEnable) {
                if (j < this.lyricsLineInfos.get(0).LIZIZ) {
                    break;
                }
                if (j < this.lyricsLineInfos.get(i).LIZIZ && i > 0) {
                    if (this.config.LJIILIIL == 3) {
                        calculateLineProgress(j);
                    }
                    int i2 = i - 1;
                    if (this.countDownEnable) {
                        C652880PcR c652880PcR = this.lyricsLineInfos.get(i2);
                        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
                        if (C652870PcQ.LIZ(c652880PcR)) {
                            return i2 - 1;
                        }
                        return i2;
                    }
                    return i2;
                }
                if (i == this.lyricsLineInfos.size() - 1 && j >= this.lyricsLineInfos.get(i).LIZIZ) {
                    if (this.config.LJIILIIL == 3) {
                        calculateLineProgress(j);
                    }
                    return this.lyricsLineInfos.size() - 1;
                }
            }
        }
        return 0;
    }

    private final void startAlphaAnimation(final int i) {
        boolean z;
        AnimatorSet animatorSet = this.alphaAnimSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AnimatorSet animatorSet2 = this.alphaAnimSet;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.alphaAnimSet;
            if (animatorSet3 != null) {
                animatorSet3.removeAllListeners();
            }
            ValueAnimator valueAnimator = this.alphaShow;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.alphaHide;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            this.otherLineAlpha = 255;
        }
        this.alphaAnimSet = new AnimatorSet();
        int i2 = this.otherLineAlpha;
        AnimatorSet animatorSet4 = this.alphaAnimSet;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0Pi8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.isAnimating = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.isAnimating = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.isAnimating = true;
                    int size = this.a.lyricsLineInfos.size();
                    int i3 = i;
                    if (i3 % 2 == 0) {
                        MvLyricGLView mvLyricGLView = this.a;
                        if (mvLyricGLView.countDownEnable && i3 >= 0 && i3 < size - 1 && mvLyricGLView.lyricsLineInfos.get(i3).LJIIIIZZ) {
                            int size2 = this.a.lyricsLineInfos.size();
                            int i4 = i;
                            if (i4 < size2 - 1) {
                                C652880PcR c652880PcR = new C652880PcR();
                                c652880PcR.LIZ = 1;
                                this.a.lyricsLineInfos.add(i4 + 1, c652880PcR);
                            }
                        }
                    }
                    this.a.curShowIndex = i;
                    MvLyricGLView mvLyricGLView2 = this.a;
                    if (mvLyricGLView2.countDownEnable) {
                        mvLyricGLView2.dynamicDistance = 0.0f;
                    }
                }
            });
        }
        this.alphaHide = getAlphaAnim(i2, 0);
        this.alphaShow = getAlphaAnim(0, 255);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0PiA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.isAnimating = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.isAnimating = false;
            }
        };
        AnimatorSet animatorSet5 = this.alphaAnimSet;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, animatorListenerAdapter);
        }
        ValueAnimator valueAnimator3 = this.alphaHide;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0Pi9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.isAnimatingHide = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.isAnimatingHide = true;
                }
            });
        }
        AnimatorSet animatorSet6 = this.alphaAnimSet;
        if (animatorSet6 != null) {
            animatorSet6.playSequentially(this.alphaHide, this.alphaShow);
        }
        AnimatorSet animatorSet7 = this.alphaAnimSet;
        if (animatorSet7 != null) {
            animatorSet7.setDuration(500L);
        }
        AnimatorSet animatorSet8 = this.alphaAnimSet;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
    }

    @Override // X.AbstractC657390Pji, X.AbstractC657490Pjs
    public void onGLDraw(InterfaceC656450PiC interfaceC656450PiC) {
        int i;
        int iIntValue;
        Integer num;
        int i2 = this.curShowIndex;
        ArrayList arrayList = new ArrayList(this.lyricsLineInfos);
        if (i2 < arrayList.size() && i2 >= 0) {
            Function2<Boolean, Long, Unit> oneDrawCallback = getOneDrawCallback();
            if (oneDrawCallback != null) {
                oneDrawCallback.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
            }
            if (((C652880PcR) arrayList.get(i2)).LJIIIIZZ) {
                if (arrayList.size() > 0 && i2 >= arrayList.size() - 1 && (num = ((C652880PcR) arrayList.get(i2)).LJIIL) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = ((C652880PcR) arrayList.get(i2)).LIZJ;
                }
                if (this.currMusicProcess - iIntValue > 1000) {
                    int i3 = i2 + 1;
                    if (i3 < arrayList.size()) {
                        Object obj = arrayList.get(i3);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        C652880PcR c652880PcR = (C652880PcR) obj;
                        if (this.countDownEnable && C652870PcQ.LIZ(c652880PcR)) {
                            i3 = i2 + 2;
                            Object obj2 = arrayList.get(i3);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            c652880PcR = (C652880PcR) obj2;
                        }
                        if (c652880PcR.LIZIZ < this.currMusicProcess + 3000 && interfaceC656450PiC != null) {
                            drawLyric(interfaceC656450PiC, i3, arrayList, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            if (interfaceC656450PiC != null) {
                drawLyric(interfaceC656450PiC, i2, arrayList, true);
            }
            if (((C652880PcR) arrayList.get(i2)).LJIIIIZZ) {
                if (this.currMusicProcess >= ((C652880PcR) arrayList.get(i2)).LIZJ + 1000) {
                    this.otherLineAlpha = 255;
                    if (interfaceC656450PiC != null) {
                        drawLyric(interfaceC656450PiC, i2 + 1, arrayList, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (interfaceC656450PiC != null) {
                if (this.isAnimatingHide) {
                    i = i2 - 1;
                } else {
                    i = i2 + 1;
                }
                drawLyric(interfaceC656450PiC, i, arrayList, false);
            }
        }
    }

    public static boolean com_bytedance_android_livesdk_ktvimpl_base_lyrics_gl_MvLyricGLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MvLyricGLView mvLyricGLView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(mvLyricGLView.com_bytedance_android_livesdk_ktvimpl_base_lyrics_gl_MvLyricGLView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, mvLyricGLView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.gl.MvLyricGLView", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_gl_MvLyricGLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final ValueAnimator getAlphaAnim(int i, int i2) {
        ValueAnimator valueAnimatorOfInt;
        if (KtvSettingHelper.LJIJJLI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfInt = LiveDegradeFpsAnimator.ofInt(i, i2);
            liveDegradeFpsAnimatorOfInt.setFpsConfig(KtvSettingHelper.LJIIIIZZ());
            valueAnimatorOfInt = liveDegradeFpsAnimatorOfInt;
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        }
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS200S0100000_15(this, 11));
        return valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvLyricGLView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.countDownEnable = C668970Q5s.LJIIJJI();
        this.lyricsTrimEnable = C668970Q5s.LJIJJ();
        this.interlude_gap = C668970Q5s.LJIIZILJ();
        this.config = new LyricsDisplayConfig();
        this.lyricsBitmapCache = new KtvMvLyricsBitmapCache();
        this.lyricsLineInfos = new ArrayList<>();
        this.dynamicCropFilter = new C662550Ps2();
        this.dynamicCropFilterForWhiteTxt = new C662550Ps2();
        this.textMeasuredLengthMap = new LinkedHashMap();
        this.normalLyricPaint = this.config.LJIIJ;
        this.lyricsRect = new Rect();
        this.pendingLyricsRect = new Rect();
        this.otherLineAlpha = 255;
        this.typeName = "lyric";
    }

    @Override // X.C0PYO
    public void addLyrics(List<C652880PcR> list, long j) {
        Integer numValueOf;
        long j2 = j;
        this.lastLyricsLineInfoList = list;
        if (this.config.LIZLLL <= 0.0f) {
            if (getWidth() > 0) {
                this.config.LJFF(getWidth());
            } else {
                this.lastLyric = list;
                this.lastoffset = j2;
                return;
            }
        }
        this.lastOffset = j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLyrics ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("mv_lyric_glImpl", StringBuilderCache.release(sb));
        this.lyricsLineInfos.clear();
        this.addedLines = 0;
        this.dynamicDistance = 0.0f;
        this.lyricsRect.setEmpty();
        this.pendingLyricsRect.setEmpty();
        this.textMeasuredLengthMap.clear();
        this.curShowIndex = 0;
        if (list != null) {
            for (C652880PcR c652880PcR : list) {
                if (!TextUtils.isEmpty(c652880PcR.LIZLLL)) {
                    adjustAddLyricsLine(c652880PcR, false);
                }
            }
        }
        long j3 = this.currMusicProcess;
        if (j3 > 0) {
            j2 = j3;
        }
        this.curShowIndex = findCurrentIndex(j2);
        if (getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0) {
            measure(0, 0);
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i - 1;
                if (i2 > 5 && list.get(i).LIZIZ - list.get(i2).LIZJ > this.interlude_gap) {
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
        this.lyricsBitmapCache.LIZJ(list, this.curShowIndex, getMeasuredWidth(), getMeasuredHeight(), this.middleBaseShowPaint, this.middleBaseDynamicPaint, this.middleBaseOtherPaint);
    }

    @Override // X.C0PYO
    public void adjustAddLyricsLine(C652880PcR lyricsLineInfo, boolean z) {
        int size;
        Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
        LyricsDisplayConfig lyricsDisplayConfig = this.config;
        float f = lyricsDisplayConfig.LIZLLL;
        String str = lyricsLineInfo.LIZLLL;
        Paint paint = lyricsDisplayConfig.LJIIJ;
        if (z) {
            size = this.lyricsLineInfos.size();
        } else {
            size = 0;
        }
        this.addedLines = size;
        this.lastAdjustLyricWidth = f;
        if (paint.measureText(str) <= f) {
            int i = this.curToAddLineIndex + 1;
            this.curToAddLineIndex = i;
            if (this.addedLines < i) {
                this.lyricsLineInfos.add(lyricsLineInfo);
            }
            if (z) {
                dynamicPreload();
                return;
            }
            return;
        }
        int i2 = this.config.LJIILIIL;
        if (i2 == 2) {
            C652880PcR c652880PcR = new C652880PcR();
            C652880PcR c652880PcR2 = new C652880PcR();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            String str2 = lyricsLineInfo.LIZLLL;
            if (str2 != null) {
                int length = str2.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    sb.append(cCharAt);
                    if (paint.measureText(sb.toString()) > f) {
                        sb3.append(cCharAt);
                    } else {
                        sb2.append(cCharAt);
                    }
                }
                c652880PcR.LIZIZ = lyricsLineInfo.LIZIZ;
                c652880PcR.LIZLLL = sb2.toString();
                int i4 = this.curToAddLineIndex + 1;
                this.curToAddLineIndex = i4;
                if (this.addedLines < i4) {
                    this.lyricsLineInfos.add(c652880PcR);
                }
                c652880PcR2.LIZIZ = lyricsLineInfo.LIZIZ + ReportExperiment.REPORT_RANDOM_MAX;
                c652880PcR2.LIZLLL = sb3.toString();
                int i5 = this.curToAddLineIndex + 1;
                this.curToAddLineIndex = i5;
                if (this.addedLines < i5) {
                    this.lyricsLineInfos.add(c652880PcR2);
                }
            }
        } else if (i2 == 3) {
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
                int i6 = lyricsLineInfo.LIZIZ;
                int length2 = strArr.length;
                for (int i7 = 0; i7 < length2; i7++) {
                    String str3 = strArr[i7];
                    sb4.append(str3);
                    if (paint.measureText(sb4.toString()) > f) {
                        arrayList3.add(str3);
                        sb6.append(str3);
                        int[] iArr = lyricsLineInfo.LJI;
                        if (iArr != null && i7 < iArr.length) {
                            arrayList4.add(Integer.valueOf(iArr[i7]));
                        }
                    } else {
                        arrayList.add(str3);
                        sb5.append(str3);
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
                if (this.lyricsTrimEnable) {
                    String string = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c652880PcR3.LIZLLL = StringsKt__StringsKt.trim((CharSequence) string).toString();
                } else {
                    c652880PcR3.LIZLLL = sb5.toString();
                }
                int i9 = this.curToAddLineIndex + 1;
                this.curToAddLineIndex = i9;
                if (this.addedLines < i9) {
                    this.lyricsLineInfos.add(c652880PcR3);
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
                c652880PcR4.LIZLLL = sb6.toString();
                int i11 = this.curToAddLineIndex + 1;
                this.curToAddLineIndex = i11;
                if (this.addedLines < i11) {
                    this.lyricsLineInfos.add(c652880PcR4);
                }
            }
        }
        if (z) {
            dynamicPreload();
        }
    }

    private final void drawLeftLyric(InterfaceC656450PiC interfaceC656450PiC, Bitmap bitmap, float f, C662550Ps2 c662550Ps2) {
        if (bitmap.isRecycled()) {
            return;
        }
        if (c662550Ps2 != null) {
            ((C1H1H) interfaceC656450PiC).LIZJ(bitmap, 0, 0, c662550Ps2);
        } else {
            ((C1H1H) interfaceC656450PiC).LIZIZ(0, 0, bitmap);
        }
    }

    private final void drawOtherLineLyric(InterfaceC656450PiC interfaceC656450PiC, int i, String str, float f) {
        Bitmap bitmap;
        C656440PiB c656440PiB = (C656440PiB) ((LinkedHashMap) this.lyricsBitmapCache.LIZLLL).get(str);
        if (c656440PiB != null && (bitmap = c656440PiB.LIZJ) != null) {
            if (i % 2 == 0) {
                drawLeftLyric(interfaceC656450PiC, bitmap, f, null);
            } else {
                drawRightLyric(interfaceC656450PiC, bitmap, f, null);
            }
        }
    }

    private final void drawRightLyric(InterfaceC656450PiC interfaceC656450PiC, Bitmap bitmap, float f, C662550Ps2 c662550Ps2) {
        if (bitmap.isRecycled()) {
            return;
        }
        int width = bitmap.getWidth();
        int measuredWidth = ((C1H1H) interfaceC656450PiC).LIZLLL;
        C1H1H c1h1h = (C1H1H) interfaceC656450PiC;
        int measuredHeight = c1h1h.LJ;
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            measure(0, 0);
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        int i = measuredWidth - width;
        int i2 = (int) (measuredHeight / 2.0f);
        if (c662550Ps2 != null) {
            c1h1h.LIZJ(bitmap, i, i2, c662550Ps2);
        } else {
            c1h1h.LIZIZ(i, i2, bitmap);
        }
    }

    private final void drawCurrentLineLyric(InterfaceC656450PiC interfaceC656450PiC, int i, String str, float f) {
        Bitmap bitmap;
        Bitmap bitmap2;
        C656440PiB c656440PiB = (C656440PiB) ((LinkedHashMap) this.lyricsBitmapCache.LIZLLL).get(str);
        if (c656440PiB != null && (bitmap2 = c656440PiB.LIZ) != null) {
            float f2 = this.dynamicDistance;
            if (f2 < 1.0f) {
                C662550Ps2 c662550Ps2 = this.dynamicCropFilterForWhiteTxt;
                c662550Ps2.LIZIZ = 1.0f;
                c662550Ps2.LIZ = f2;
                if (i % 2 == 0) {
                    drawLeftLyric(interfaceC656450PiC, bitmap2, f, c662550Ps2);
                } else {
                    drawRightLyric(interfaceC656450PiC, bitmap2, f, c662550Ps2);
                }
            }
        }
        C656440PiB c656440PiB2 = (C656440PiB) ((LinkedHashMap) this.lyricsBitmapCache.LIZLLL).get(str);
        if (c656440PiB2 != null && (bitmap = c656440PiB2.LIZIZ) != null) {
            float f3 = this.dynamicDistance;
            if (f3 > 0.0f) {
                C662550Ps2 c662550Ps22 = this.dynamicCropFilter;
                c662550Ps22.LIZIZ = f3;
                if (i % 2 == 0) {
                    drawLeftLyric(interfaceC656450PiC, bitmap, f, c662550Ps22);
                } else {
                    drawRightLyric(interfaceC656450PiC, bitmap, f, c662550Ps22);
                }
            }
        }
    }

    private final void drawLyric(InterfaceC656450PiC interfaceC656450PiC, int i, List<C652880PcR> list, boolean z) {
        int i2;
        float f;
        Paint paint;
        if (i < list.size() && i >= 0) {
            String str = list.get(i).LIZLLL;
            if (str == null) {
                str = "";
            }
            if (z) {
                f = this.middleBaseShowPaint;
                paint = this.config.LJIIJ;
                i2 = 255;
            } else {
                i2 = this.otherLineAlpha;
                f = this.middleBaseOtherPaint;
                paint = this.config.LJIIIIZZ;
            }
            this.normalLyricPaint = paint;
            if (!z) {
                C1H1H c1h1h = (C1H1H) interfaceC656450PiC;
                C1H1F c1h1f = (C1H1F) c1h1h.LIZIZ;
                c1h1f.LJ[c1h1f.LJII] = i2 / 255.0f;
                drawOtherLineLyric(c1h1h, i, str, f);
                C1H1F c1h1f2 = (C1H1F) c1h1h.LIZIZ;
                c1h1f2.LJ[c1h1f2.LJII] = 255 / 255.0f;
                return;
            }
            drawCurrentLineLyric(interfaceC656450PiC, i, str, this.middleBaseDynamicPaint);
        }
    }
}
