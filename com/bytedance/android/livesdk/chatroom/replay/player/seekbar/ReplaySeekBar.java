package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.C1621630sBy;
import X.C1827406yz;
import X.InterfaceC1828206z7;
import X.InterfaceC212618182j;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS191S0100000_3;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes34.dex */
public class ReplaySeekBar extends ViewGroup {
    public float A;
    public boolean B;
    public int C;
    public boolean C1;
    public boolean D;
    public boolean E;
    public C1827406yz F;
    public float G;
    public float H;
    public float H0;
    public boolean H1;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f6316J;
    public float K;
    public float L;
    public float L0;
    public boolean L1;
    public boolean M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public float f6317O;
    public float P;
    public float P0;
    public boolean P1;
    public float Q;
    public float R;
    public boolean S;
    public float T;
    public VelocityTracker T1;
    public final Paint U;
    public boolean V;
    public List<C1827406yz> V0;
    public String V1;
    public boolean W;
    public float a;
    public float b;
    public int b1;
    public HSImageView b2;
    public float c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int g1;
    public final Map<String, HSImageView> g2;
    public int h;
    public int i;
    public int j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6318m;
    public float n;
    public float o;
    public float p;
    public InterfaceC1828206z7 p1;
    public final List<Float> p2;
    public float q;
    public int r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6319t;
    public boolean u;
    public float u1;
    public float u2;
    public boolean v;
    public boolean v1;
    public final Lazy v2;
    public Bitmap w;
    public boolean x;
    public AnimatorSet x1;
    public float x2;
    public final boolean y;
    public final int y1;
    public float z;

    public final void setNeedDrawDebugClickAbleMarkScope(boolean z) {
    }

    public final float getMCurrentLeft() {
        return this.P;
    }

    public final float getMCurrentProgressLength() {
        return this.R;
    }

    public final float getMCurrentRight() {
        return this.Q;
    }

    public final boolean getMHideMarks() {
        return this.W;
    }

    public final float getMImageMarkSizePx() {
        return this.u2;
    }

    public final boolean getMIsFullScreen() {
        return this.V;
    }

    public final float getMLeft() {
        return this.G;
    }

    public final int getMMarkClickBufferDp() {
        return this.b1;
    }

    public final int getMMarkClickBufferInt() {
        return this.g1;
    }

    public final List<C1827406yz> getMMarkList() {
        return this.V0;
    }

    public final int getMProgressHeight() {
        return this.d;
    }

    public final float getMProgressLength() {
        return this.A;
    }

    public final float getMRight() {
        return this.H;
    }

    public final float getMStrokeWidth() {
        return this.u1;
    }

    public final int getMarkPassJudgeType() {
        return this.C;
    }

    public final int getProgressHeight() {
        return this.d;
    }

    public final float getThumbRadius() {
        return this.k;
    }

    public final int getProgress() {
        return MathKt__MathJVMKt.roundToInt(this.a);
    }

    public final int getSecondaryProgress() {
        return MathKt__MathJVMKt.roundToInt(this.b);
    }

    private final CompositeDisposable getMCd() {
        return (CompositeDisposable) this.v2.getValue();
    }

    public final void LJI() {
        HSImageView hSImageView;
        HSImageView hSImageView2 = this.b2;
        if ((hSImageView2 == null || hSImageView2.getVisibility() != 8) && (hSImageView = this.b2) != null) {
            hSImageView.setVisibility(8);
        }
    }

    public final void LJIIIZ() {
        this.x = true;
        int i = this.e;
        this.u1 = i;
        LJIILL(this.H0, this.L0, this.o, this.f6318m, this.p, this.n, this.d, i);
    }

    public final void LJIIJ() {
        this.x = false;
        int i = this.d;
        this.u1 = i;
        LJIILL(this.L0, this.H0, this.f6318m, this.o, this.n, this.p, this.e, i);
    }

    public final void LJIILJJIL() {
        HSImageView hSImageView;
        HSImageView hSImageView2 = this.b2;
        if ((hSImageView2 == null || hSImageView2.getVisibility() != 0) && (hSImageView = this.b2) != null) {
            hSImageView.setVisibility(0);
        }
    }

    public final void LIZ() {
        if (this.V1 == null) {
            return;
        }
        HSImageView hSImageView = new HSImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(48.0f), C1621630sBy.LIZJ(48.0f)));
        hSImageView.setVisibility(8);
        String str = this.V1;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        this.b2 = hSImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, hSImageView);
        addView(this.b2);
    }

    public final void setCircleMarkHeightAppend(float f) {
        this.c = f;
    }

    public final void setDraggingInMarkScope(boolean z) {
        this.D = z;
    }

    public final void setMCurrentLeft(float f) {
        this.P = f;
    }

    public final void setMCurrentProgressLength(float f) {
        this.R = f;
    }

    public final void setMCurrentRight(float f) {
        this.Q = f;
    }

    public final void setMImageMarkSizePx(float f) {
        this.u2 = f;
    }

    public final void setMLeft(float f) {
        this.G = f;
    }

    public final void setMMarkClickBufferDp(int i) {
        this.b1 = i;
    }

    public final void setMMarkClickBufferInt(int i) {
        this.g1 = i;
    }

    public final void setMProgressHeight(int i) {
        this.d = i;
    }

    public final void setMProgressLength(float f) {
        this.A = f;
    }

    public final void setMRight(float f) {
        this.H = f;
    }

    public final void setMStrokeWidth(float f) {
        this.u1 = f;
    }

    public final void setMarkPassJudgeType(int i) {
        this.C = i;
    }

    public final void setNeedDrawWave(boolean z) {
        this.v = z;
    }

    public final void setOnSSSeekBarChangeListener(InterfaceC1828206z7 interfaceC1828206z7) {
        this.p1 = interfaceC1828206z7;
    }

    public final void setProgressSlideHeight(int i) {
        this.e = i;
    }

    public final void setSlideStyleDiff(boolean z) {
        this.S = z;
    }

    public final void setThumbShow(boolean z) {
        this.P1 = z;
    }

    public final void setTouchAble(boolean z) {
        this.v1 = z;
    }

    public final void setUseCustomCoordinate(boolean z) {
        this.M = z;
    }

    public final void setBackgroundProgressColor(int i) {
        this.i = i;
        invalidate();
    }

    public final void setCustomLeft(float f) {
        this.N = f + this.T;
    }

    public final void setCustomRight(float f) {
        this.f6317O = f - this.T;
    }

    public final void setMHideMarks(boolean z) {
        this.W = z;
        postInvalidate();
    }

    public final void setMIsFullScreen(boolean z) {
        this.V = z;
        postInvalidate();
    }

    public final void setNeedDrawMarkPassedStyle(boolean z) {
        this.f6319t = z;
        invalidate();
    }

    public final void setNeedDrawProgress(boolean z) {
        this.u = z;
        invalidate();
    }

    public final void setProgressColor(int i) {
        this.f = i;
        invalidate();
    }

    public final void setProgressEndColor(int i) {
        this.g = i;
        invalidate();
    }

    public final void setSecondaryProgress(float f) {
        this.b = f;
        invalidate();
    }

    public final void setSecondaryProgressColor(int i) {
        this.h = i;
        invalidate();
    }

    public final void setThumbBitmapWithoutResizing(Bitmap bitmap) {
        this.w = bitmap;
        invalidate();
    }

    public final void setThumbColor(int i) {
        this.j = i;
        invalidate();
    }

    public final void setThumbStrokeColorOnDragging(int i) {
        this.r = i;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setProgressHeight(int i) {
        this.d = i;
        this.u1 = i;
        invalidate();
    }

    public final void setThumbRadiusOnDragging(float f) {
        this.q = f;
        float f2 = this.k;
        this.H0 = f2;
        this.L0 = f;
        this.P0 = f2;
        requestLayout();
    }

    public final void setProgressWebpUrl(String progressWebpUrl) {
        Intrinsics.checkNotNullParameter(progressWebpUrl, "progressWebpUrl");
        this.V1 = progressWebpUrl;
        if (getChildCount() < 1) {
            LIZ();
        }
    }

    public final void setSlideLeft(float f) {
        float f2;
        this.I = f;
        if (this.y) {
            f2 = this.q;
        } else {
            f2 = this.k;
        }
        this.T = f2;
        this.K = f + f2;
    }

    public final void setSlideRight(float f) {
        float f2;
        this.f6316J = f;
        if (this.y) {
            f2 = this.q;
        } else {
            f2 = this.k;
        }
        this.T = f2;
        this.L = f - f2;
    }

    public static void LJIILLIIL(ReplaySeekBar replaySeekBar) {
        float f;
        float f2;
        boolean z = replaySeekBar.x;
        if (z && replaySeekBar.S && replaySeekBar.I != Float.MAX_VALUE) {
            f = replaySeekBar.K;
        } else if (replaySeekBar.M) {
            f = replaySeekBar.N;
        } else {
            f = replaySeekBar.G;
        }
        replaySeekBar.P = f;
        if (z && replaySeekBar.S && replaySeekBar.f6316J != Float.MAX_VALUE) {
            f2 = replaySeekBar.L;
        } else if (replaySeekBar.M) {
            f2 = replaySeekBar.f6317O;
        } else {
            f2 = replaySeekBar.H;
        }
        replaySeekBar.Q = f2;
        replaySeekBar.R = f2 - f;
    }

    public final boolean LJIIIIZZ(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (isEnabled() && x >= getPaddingLeft() && x <= getMeasuredWidth() - getPaddingRight() && y >= 0.0f && y <= getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    public final void setMThumbRadius(final float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaySeekBar[");
        sb.append(hashCode());
        sb.append(']');
        ALogger.v(StringBuilderCache.release(sb), new InterfaceC212618182j() { // from class: X.06z5
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mThumbRadius set from [");
                sb2.append(this.LIZ.k);
                sb2.append("] to [");
                sb2.append(f);
                sb2.append(']');
                return StringBuilderCache.release(sb2);
            }
        });
        this.k = f;
    }

    public final void setThumbBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            this.w = null;
        } else {
            int iLIZJ = C1621630sBy.LIZJ(22.0f);
            float width = iLIZJ / bitmap.getWidth();
            Matrix matrix = new Matrix();
            matrix.postScale(width, width);
            this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLIZJ, Bitmap.Config.ARGB_4444);
            Bitmap bitmap2 = this.w;
            Intrinsics.checkNotNull(bitmap2);
            Canvas canvas = new Canvas(bitmap2);
            Paint paint = new Paint();
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawBitmap(bitmap, matrix, paint);
        }
        invalidate();
    }

    public final C1827406yz LJII(MotionEvent motionEvent) {
        List<C1827406yz> list = this.V0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1827406yz) obj).f1229m) {
                arrayList.add(obj);
            }
        }
        for (C1827406yz c1827406yz : CollectionsKt___CollectionsKt.reversed(arrayList)) {
            int i = c1827406yz.i;
            if (i != 2) {
                if (i != 3) {
                    float f = c1827406yz.n;
                    float f2 = c1827406yz.o;
                    float x = motionEvent.getX();
                    if (f <= x && x <= f2) {
                        return c1827406yz;
                    }
                } else {
                    float f3 = c1827406yz.n;
                    float f4 = this.g1 + f3;
                    float x2 = motionEvent.getX();
                    if (f3 <= x2 && x2 <= f4) {
                        return c1827406yz;
                    }
                }
            } else {
                float f5 = c1827406yz.n;
                float f6 = this.g1 + f5;
                float x3 = motionEvent.getX();
                if (f5 <= x3 && x3 <= f6) {
                    return c1827406yz;
                }
            }
        }
        return null;
    }

    public final void setMMarkList(List<C1827406yz> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        final List<C1827406yz> listSorted = CollectionsKt___CollectionsKt.sorted(value);
        this.V0 = listSorted;
        Iterator<T> it = listSorted.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1827406yz) next).i == 3) {
                if (next != null) {
                    RxUtilKt.LIZIZ(Observable.create(new ObservableOnSubscribe() { // from class: X.06ys
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<Object> it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            List<C1827406yz> list = listSorted;
                            ArrayList arrayList = new ArrayList();
                            for (T t2 : list) {
                                if (((C1827406yz) t2).i == 3) {
                                    arrayList.add(t2);
                                }
                            }
                            ReplaySeekBar replaySeekBar = this;
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                C1827406yz c1827406yz = (C1827406yz) it3.next();
                                linkedHashMap.put(c1827406yz.a, Boolean.TRUE);
                                if (!replaySeekBar.g2.containsKey(c1827406yz.a)) {
                                    HSImageView hSImageView = new HSImageView(replaySeekBar.getContext());
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new ViewGroup.LayoutParams((int) replaySeekBar.getMImageMarkSizePx(), (int) replaySeekBar.getMImageMarkSizePx()));
                                    hSImageView.setVisibility(8);
                                    replaySeekBar.g2.put(c1827406yz.a, hSImageView);
                                    if (c1827406yz.g != null) {
                                        ImageUtil.LJFF(hSImageView, c1827406yz.g, (int) replaySeekBar.getMImageMarkSizePx(), (int) replaySeekBar.getMImageMarkSizePx(), true, 0, ImageView.ScaleType.FIT_CENTER, null);
                                    }
                                }
                            }
                            Map<String, HSImageView> map = this.g2;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                if (!Intrinsics.areEqual(linkedHashMap.get(entry.getKey()), Boolean.TRUE)) {
                                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                                }
                            }
                            ReplaySeekBar replaySeekBar2 = this;
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                Object key = entry2.getKey();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(replaySeekBar2, (View) entry2.getValue());
                                replaySeekBar2.g2.remove(key);
                            }
                            ((ArrayList) this.p2).clear();
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).subscribe(new Consumer() { // from class: X.04Yg
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                        }
                    }, new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(207), 183)), getMCd());
                }
            }
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00fd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0179  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJIIL(float f, float f2) {
        if (f > 0.0f) {
            this.f6318m = f;
        }
        if (f2 > 0.0f) {
            this.n = f2;
        }
    }

    public static void LJIILIIL(ReplaySeekBar replaySeekBar, float f) {
        replaySeekBar.setMThumbRadius(f);
        float f2 = replaySeekBar.k;
        float f3 = 2 * f2;
        replaySeekBar.l = f3;
        replaySeekBar.p = f3;
        replaySeekBar.o = f2;
        replaySeekBar.H0 = f2;
        replaySeekBar.L0 = replaySeekBar.q;
        replaySeekBar.P0 = f2;
        replaySeekBar.invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        if (this.y) {
            f = this.q;
        } else {
            f = this.k;
        }
        this.T = f;
        int iResolveSize = ViewGroup.resolveSize(getSuggestedMinimumHeight(), i2);
        int paddingTop = (((int) this.T) * 2) + getPaddingTop() + getPaddingBottom();
        if (iResolveSize < paddingTop) {
            iResolveSize = paddingTop;
        }
        setMeasuredDimension(ViewGroup.resolveSize(getSuggestedMinimumWidth(), i), iResolveSize);
        this.G = getPaddingLeft() + this.T;
        float measuredWidth = (getMeasuredWidth() - getPaddingRight()) - this.T;
        this.H = measuredWidth;
        this.A = measuredWidth - this.G;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaySeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.u = true;
        this.v = true;
        this.y = true;
        this.C = 1;
        this.I = Float.MAX_VALUE;
        this.f6316J = Float.MAX_VALUE;
        this.V0 = CollectionsKt__CollectionsKt.emptyList();
        this.b1 = 10;
        this.g1 = UtilityKotlinExtentionsKt.LIZJ(10);
        this.v1 = true;
        this.y1 = 100;
        this.L1 = true;
        this.P1 = true;
        this.g2 = new LinkedHashMap();
        this.p2 = new ArrayList();
        this.u2 = UtilityKotlinExtentionsKt.LIZIZ(8.0f);
        this.v2 = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(143));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e4b, R.attr.__res_0x7f040e8c, R.attr.__res_0x7f040e96, R.attr.__res_0x7f040e97, R.attr.__res_0x7f040ea7, R.attr.__res_0x7f040ea9, R.attr.__res_0x7f040eb8, R.attr.__res_0x7f040eb9, R.attr.__res_0x7f040eba, R.attr.__res_0x7f040ebb, R.attr.__res_0x7f040ebc, R.attr.__res_0x7f040ebd, R.attr.__res_0x7f040ebe}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.j = typedArrayObtainStyledAttributes.getColor(6, C1621630sBy.LJ(R.color.__res_0x7f060919));
        setMThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 15));
        float f = this.k;
        this.f6318m = f;
        this.o = f;
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        this.l = dimensionPixelSize;
        if (dimensionPixelSize < 0.0f) {
            this.l = this.k * 2;
        }
        float f2 = this.l;
        this.n = f2;
        this.p = f2;
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 20);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) UIUtils.dip2Px(context, 1.0f));
        this.d = dimensionPixelSize2;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize2);
        this.f = typedArrayObtainStyledAttributes.getColor(11, C1621630sBy.LJ(R.color.__res_0x7f062214));
        this.g = typedArrayObtainStyledAttributes.getColor(12, 0);
        this.r = typedArrayObtainStyledAttributes.getColor(8, 0);
        this.h = typedArrayObtainStyledAttributes.getColor(5, C1621630sBy.LJ(R.color.__res_0x7f060919));
        this.i = typedArrayObtainStyledAttributes.getColor(0, C1621630sBy.LJ(R.color.__res_0x7f060919));
        this.s = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.y = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.U = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.u1 = this.d;
        float f3 = this.k;
        this.H0 = f3;
        this.L0 = this.q;
        this.P0 = f3;
        LIZ();
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0110, code lost:
    
        if (r24.x == false) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f1  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.graphics.Canvas r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar.LIZIZ(android.graphics.Canvas, boolean):void");
    }

    public static int LJFF(float f, int i, int i2) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        int iAlpha = Color.alpha(i);
        int iRed = Color.red(i);
        int iBlue = Color.blue(i);
        int iGreen = Color.green(i);
        int iAlpha2 = Color.alpha(i2);
        int iRed2 = Color.red(i2);
        return Color.argb((int) (iAlpha + ((iAlpha2 - iAlpha) * f)), (int) (iRed + ((iRed2 - iRed) * f)), (int) (iGreen + (f * (Color.green(i2) - iGreen))), (int) (iBlue + ((Color.blue(i2) - iBlue) * f)));
    }

    public static final void LIZJ(ReplaySeekBar replaySeekBar, int i, float f, float f2) {
        if (((ArrayList) replaySeekBar.p2).size() < (i + 1) * 2) {
            ((ArrayList) replaySeekBar.p2).add(Float.valueOf(f));
            ((ArrayList) replaySeekBar.p2).add(Float.valueOf(f2));
            return;
        }
        int i2 = i * 2;
        ((ArrayList) replaySeekBar.p2).set(i2, Float.valueOf(f));
        ((ArrayList) replaySeekBar.p2).set(i2 + 1, Float.valueOf(f2));
    }

    public final void LJ(Canvas canvas, float f, float f2, float f3) {
        float f4 = f3 / 2;
        this.U.setStrokeWidth(0.0f);
        canvas.drawArc(new RectF(f - f4, f2 - f4, f + f4, f2 + f4), 90.0f, 180.0f, true, this.U);
        this.U.setStrokeWidth(f3);
    }

    public final void LIZLLL(Canvas canvas, float f, float f2, float f3, float f4) {
        float f5 = f4 / 2;
        this.U.setStrokeWidth(0.0f);
        float f6 = f3 - f5;
        float f7 = f3 + f5;
        canvas.drawArc(new RectF(f - f5, f6, f + f5, f7), 90.0f, 180.0f, true, this.U);
        canvas.drawArc(new RectF(f2 - f5, f6, f2 + f5, f7), -90.0f, 180.0f, true, this.U);
        this.U.setStrokeWidth(f4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() < 1) {
            return;
        }
        HSImageView hSImageView = this.b2;
        float f = 2;
        float paddingTop = (getPaddingTop() / f) + (getMeasuredHeight() / f);
        int iLIZJ = C1621630sBy.LIZJ(24.0f);
        if (hSImageView != null) {
            float f2 = this.z;
            float f3 = iLIZJ;
            hSImageView.layout((int) (f2 - f3), (int) (paddingTop - f3), (int) (f2 + f3), (int) (paddingTop + f3));
        }
    }

    public static void LJIIJJI(ReplaySeekBar replaySeekBar, long j, long j2, boolean z, boolean z2, int i) {
        float f;
        boolean z3 = z;
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        int i2 = replaySeekBar.y1;
        if (i2 != 100) {
            f = j;
        } else if (j2 > 0) {
            f = (((j - 0) * 1.0f) / (j2 - 0)) * 100;
        } else {
            f = 0.0f;
        }
        if (replaySeekBar.a != f) {
            float f2 = i2;
            if (f > f2) {
                f = f2;
            }
            if (f < 0.0f) {
                f = 0.0f;
            }
            replaySeekBar.a = f;
            InterfaceC1828206z7 interfaceC1828206z7 = replaySeekBar.p1;
            if (interfaceC1828206z7 != null) {
                interfaceC1828206z7.LIZJ(replaySeekBar, f, z3, 0.0f);
            }
            if (z3 && !replaySeekBar.B) {
                List<C1827406yz> list = replaySeekBar.V0;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C1827406yz) obj).j) {
                        arrayList.add(obj);
                    }
                }
                List<C1827406yz> listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
                if (!listReversed.isEmpty()) {
                    C1827406yz c1827406yz = null;
                    for (C1827406yz c1827406yz2 : listReversed) {
                        long j3 = c1827406yz2.c;
                        long j4 = c1827406yz2.d;
                        if (Math.abs(j3 - j4) < 20000) {
                            j4 += 20000;
                        }
                        if (j3 <= j && j <= j4) {
                            c1827406yz = c1827406yz2;
                        }
                    }
                    if (c1827406yz != null) {
                        if (!replaySeekBar.D) {
                            replaySeekBar.D = true;
                            InterfaceC1828206z7 interfaceC1828206z72 = replaySeekBar.p1;
                            if (interfaceC1828206z72 != null) {
                                interfaceC1828206z72.LIZ(replaySeekBar, true, c1827406yz);
                            }
                        }
                    } else if (replaySeekBar.D) {
                        replaySeekBar.D = false;
                        InterfaceC1828206z7 interfaceC1828206z73 = replaySeekBar.p1;
                        if (interfaceC1828206z73 != null) {
                            interfaceC1828206z73.LIZ(replaySeekBar, false, c1827406yz);
                        }
                    }
                }
            }
            if (z2) {
                replaySeekBar.invalidate();
            }
        }
    }

    public final void LJIILL(float f, float f2, float f3, float f4, float f5, float f6, int i, int i2) {
        AnimatorSet duration;
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (this.v) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 23));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            arrayList.add(valueAnimatorOfFloat);
        }
        if (this.S) {
            if (f3 != f4) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f3, f4);
                valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(this, 24));
                Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                arrayList.add(valueAnimatorOfFloat2);
            }
            if (f5 != f6) {
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f5, f6);
                valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS191S0100000_3(this, 25));
                Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                arrayList.add(valueAnimatorOfFloat3);
            }
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(i, i2);
            valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS191S0100000_3(this, 26));
            Intrinsics.checkNotNull(valueAnimatorOfFloat4);
            arrayList.add(valueAnimatorOfFloat4);
        }
        AnimatorSet animatorSet2 = this.x1;
        if (animatorSet2 != null && (duration = animatorSet2.setDuration(200L)) != null) {
            duration.playTogether(arrayList);
        }
        AnimatorSet animatorSet3 = this.x1;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }
}
