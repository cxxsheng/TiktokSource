package com.bytedance.android.livesdk.chatroom.progressbar.ui;

import X.C1621630sBy;
import X.C1827406yz;
import X.InterfaceC1828106z6;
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
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes34.dex */
public class PlayerSeekBar extends ViewGroup {
    public final boolean A;
    public float B;
    public float C;
    public InterfaceC1828106z6 C1;
    public final List<Float> C2;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public float G2;
    public C1827406yz H;
    public boolean H0;
    public float H1;
    public final Lazy H2;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f6280J;
    public float K;
    public float L;
    public boolean L0;
    public boolean L1;
    public float M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6281O;
    public float P;
    public float P0;
    public AnimatorSet P1;
    public float P2;
    public float Q;
    public float R;
    public float S;
    public float T;
    public final int T1;
    public boolean U;
    public float V;
    public float V0;
    public boolean V1;
    public final Paint W;
    public float a;
    public float b;
    public float b1;
    public boolean b2;
    public float c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public List<C1827406yz> g1;
    public boolean g2;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f6282m;
    public float n;
    public float o;
    public float p;
    public Function0<Unit> p1;
    public boolean p2;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f6283t;
    public final boolean u;
    public int u1;
    public VelocityTracker u2;
    public boolean v;
    public int v1;
    public String v2;
    public boolean w;
    public boolean x;
    public boolean x1;
    public HSImageView x2;
    public Bitmap y;
    public int y1;
    public final Map<String, HSImageView> y2;
    public boolean z;

    public final void setNeedDrawDebugClickAbleMarkScope(boolean z) {
    }

    public final float getMCurrentProgressLength() {
        return this.T;
    }

    public final boolean getMHideMarks() {
        return this.L0;
    }

    public final float getMImageMarkSizePx() {
        return this.G2;
    }

    public final boolean getMIsFullScreen() {
        return this.H0;
    }

    public final float getMLeft() {
        return this.I;
    }

    public final int getMMarkClickBufferDp() {
        return this.u1;
    }

    public final int getMMarkClickBufferInt() {
        return this.v1;
    }

    public final List<C1827406yz> getMMarkList() {
        return this.g1;
    }

    public final int getMProgressHeight() {
        return this.d;
    }

    public final float getMProgressLength() {
        return this.C;
    }

    public final float getMRight() {
        return this.f6280J;
    }

    public final float getMStrokeWidth() {
        return this.H1;
    }

    public final int getMarkPassJudgeType() {
        return this.E;
    }

    public final Function0<Unit> getOnDrawOver() {
        return this.p1;
    }

    public final int getProgressHeight() {
        return this.d;
    }

    public final float getThumbRadius() {
        return this.f6282m;
    }

    public final int getProgress() {
        return MathKt__MathJVMKt.roundToInt(this.a);
    }

    public final int getSecondaryProgress() {
        return MathKt__MathJVMKt.roundToInt(this.b);
    }

    private final CompositeDisposable getMCd() {
        return (CompositeDisposable) this.H2.getValue();
    }

    public final void LJI() {
        HSImageView hSImageView;
        HSImageView hSImageView2 = this.x2;
        if ((hSImageView2 == null || hSImageView2.getVisibility() != 8) && (hSImageView = this.x2) != null) {
            hSImageView.setVisibility(8);
        }
    }

    public final void LJIIIZ() {
        Bitmap bitmap = this.y;
        if (bitmap != null) {
            bitmap.recycle();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((LinkedHashMap) this.y2).clear();
        getMCd().clear();
    }

    public final void LJIIJ() {
        this.z = false;
        int i = this.d;
        this.H1 = i;
        LJIILL(this.V0, this.P0, this.o, this.q, this.p, this.r, this.e, i);
    }

    public final void LJIILJJIL() {
        HSImageView hSImageView;
        HSImageView hSImageView2 = this.x2;
        if ((hSImageView2 == null || hSImageView2.getVisibility() != 0) && (hSImageView = this.x2) != null) {
            hSImageView.setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.i) {
            if (getVisibility() == 0 && getAlpha() != 0.0f) {
                super.invalidate();
                return;
            }
            return;
        }
        super.invalidate();
    }

    public final int getMarkCount() {
        List<C1827406yz> list = this.g1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1827406yz) obj).q) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public final void LIZ() {
        if (this.v2 == null) {
            return;
        }
        HSImageView hSImageView = new HSImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(48.0f), C1621630sBy.LIZJ(48.0f)));
        hSImageView.setVisibility(8);
        String str = this.v2;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        this.x2 = hSImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, hSImageView);
        addView(this.x2);
    }

    public final void setCircleMarkHeightAppend(float f) {
        this.c = f;
    }

    public final void setCustomMarkNeedExpand(boolean z) {
        this.x1 = z;
    }

    public final void setDraggingInMarkScope(boolean z) {
        this.F = z;
    }

    public final void setMCurrentProgressLength(float f) {
        this.T = f;
    }

    public final void setMImageMarkSizePx(float f) {
        this.G2 = f;
    }

    public final void setMLeft(float f) {
        this.I = f;
    }

    public final void setMMarkClickBufferDp(int i) {
        this.u1 = i;
    }

    public final void setMMarkClickBufferInt(int i) {
        this.v1 = i;
    }

    public final void setMProgressHeight(int i) {
        this.d = i;
    }

    public final void setMProgressLength(float f) {
        this.C = f;
    }

    public final void setMRight(float f) {
        this.f6280J = f;
    }

    public final void setMStrokeWidth(float f) {
        this.H1 = f;
    }

    public final void setMarkPassJudgeType(int i) {
        this.E = i;
    }

    public final void setNeedDrawWave(boolean z) {
        this.x = z;
    }

    public final void setOnDrawOver(Function0<Unit> function0) {
        this.p1 = function0;
    }

    public final void setOnSSSeekBarChangeListener(InterfaceC1828106z6 interfaceC1828106z6) {
        this.C1 = interfaceC1828106z6;
    }

    public final void setProgressSlideHeight(int i) {
        this.e = i;
    }

    public final void setSlideStyleDiff(boolean z) {
        this.U = z;
    }

    public final void setSlidingMarkRadius(int i) {
        this.y1 = i;
    }

    public final void setThumbShow(boolean z) {
        this.p2 = z;
    }

    public final void setTouchAble(boolean z) {
        this.L1 = z;
    }

    public final void setUseCustomCoordinate(boolean z) {
        this.f6281O = z;
    }

    public final void setBackgroundProgressColor(int i) {
        this.k = i;
        invalidate();
    }

    public final void setCustomLeft(float f) {
        this.P = f + this.V;
    }

    public final void setCustomRight(float f) {
        this.Q = f - this.V;
    }

    public final void setMHideMarks(boolean z) {
        this.L0 = z;
        postInvalidate();
    }

    public final void setMIsFullScreen(boolean z) {
        this.H0 = z;
        postInvalidate();
    }

    public final void setNeedDrawMarkPassedStyle(boolean z) {
        this.v = z;
        invalidate();
    }

    public final void setNeedDrawProgress(boolean z) {
        this.w = z;
        invalidate();
    }

    public final void setProgressColor(int i) {
        this.f = i;
        invalidate();
    }

    public final void setProgressEndColor(int i) {
        this.h = i;
        invalidate();
    }

    public final void setSecondaryProgress(float f) {
        this.b = f;
        invalidate();
    }

    public final void setSecondaryProgressColor(int i) {
        this.j = i;
        invalidate();
    }

    public final void setThumbBitmapWithoutResizing(Bitmap bitmap) {
        this.y = bitmap;
        invalidate();
    }

    public final void setThumbColor(int i) {
        this.l = i;
        invalidate();
    }

    public final void setThumbStrokeColorOnDragging(int i) {
        this.f6283t = i;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setProgressHeight(int i) {
        this.d = i;
        this.H1 = i;
        invalidate();
    }

    public final void setThumbRadiusOnDragging(float f) {
        this.s = f;
        float f2 = this.f6282m;
        this.P0 = f2;
        this.V0 = f;
        this.b1 = f2;
        requestLayout();
    }

    public final void setProgressWebpUrl(String progressWebpUrl) {
        Intrinsics.checkNotNullParameter(progressWebpUrl, "progressWebpUrl");
        this.v2 = progressWebpUrl;
        if (getChildCount() < 1) {
            LIZ();
        }
    }

    public final void setSlideLeft(float f) {
        float f2;
        this.K = f;
        if (this.A) {
            f2 = this.s;
        } else {
            f2 = this.f6282m;
        }
        this.V = f2;
        this.M = f + f2;
    }

    public final void setSlideRight(float f) {
        float f2;
        this.L = f;
        if (this.A) {
            f2 = this.s;
        } else {
            f2 = this.f6282m;
        }
        this.V = f2;
        this.N = f - f2;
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
        sb.append("VSSeekBar[");
        sb.append(hashCode());
        sb.append(']');
        ALogger.v(StringBuilderCache.release(sb), new InterfaceC212618182j() { // from class: X.06z4
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mThumbRadius set from [");
                sb2.append(this.LIZ.f6282m);
                sb2.append("] to [");
                sb2.append(f);
                sb2.append(']');
                return StringBuilderCache.release(sb2);
            }
        });
        this.f6282m = f;
    }

    public final void setThumbBitmap(Bitmap bitmap) {
        Canvas canvas = null;
        if (bitmap == null) {
            this.y = null;
        } else {
            int iLIZJ = C1621630sBy.LIZJ(22.0f);
            float width = iLIZJ / bitmap.getWidth();
            Matrix matrix = new Matrix();
            matrix.postScale(width, width);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLIZJ, Bitmap.Config.ARGB_4444);
            this.y = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
            Paint paint = new Paint();
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            if (canvas != null) {
                canvas.drawBitmap(bitmap, matrix, paint);
            }
        }
        invalidate();
    }

    public static void LJIILLIIL(PlayerSeekBar playerSeekBar) {
        float f;
        float f2;
        boolean z = playerSeekBar.z;
        if (z && playerSeekBar.U) {
            if (playerSeekBar.K == Float.MAX_VALUE) {
                f = playerSeekBar.I + (playerSeekBar.e / 2);
            } else {
                f = playerSeekBar.M;
            }
        } else if (playerSeekBar.f6281O) {
            f = playerSeekBar.P;
        } else {
            f = playerSeekBar.I;
        }
        playerSeekBar.R = f;
        if (z && playerSeekBar.U) {
            if (playerSeekBar.L == Float.MAX_VALUE) {
                f2 = playerSeekBar.f6280J - (playerSeekBar.e / 2);
            } else {
                f2 = playerSeekBar.N;
            }
        } else if (playerSeekBar.f6281O) {
            f2 = playerSeekBar.Q;
        } else {
            f2 = playerSeekBar.f6280J;
        }
        playerSeekBar.S = f2;
        playerSeekBar.T = f2 - f;
    }

    public final C1827406yz LJII(MotionEvent motionEvent) {
        List<C1827406yz> list = this.g1;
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
                    float f4 = this.v1 + f3;
                    float x2 = motionEvent.getX();
                    if (f3 <= x2 && x2 <= f4) {
                        return c1827406yz;
                    }
                }
            } else {
                float f5 = c1827406yz.n;
                float f6 = this.v1 + f5;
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
        this.g1 = listSorted;
        Iterator<T> it = listSorted.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1827406yz) next).i == 3) {
                if (next != null) {
                    RxUtilKt.LIZIZ(Observable.create(new ObservableOnSubscribe() { // from class: X.06yt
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
                            PlayerSeekBar playerSeekBar = this;
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                C1827406yz c1827406yz = (C1827406yz) it3.next();
                                linkedHashMap.put(c1827406yz.a, Boolean.TRUE);
                                if (!playerSeekBar.y2.containsKey(c1827406yz.a)) {
                                    HSImageView hSImageView = new HSImageView(playerSeekBar.getContext());
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new ViewGroup.LayoutParams((int) playerSeekBar.getMImageMarkSizePx(), (int) playerSeekBar.getMImageMarkSizePx()));
                                    hSImageView.setVisibility(8);
                                    playerSeekBar.y2.put(c1827406yz.a, hSImageView);
                                    if (c1827406yz.g != null) {
                                        ImageUtil.LJFF(hSImageView, c1827406yz.g, (int) playerSeekBar.getMImageMarkSizePx(), (int) playerSeekBar.getMImageMarkSizePx(), true, 0, ImageView.ScaleType.FIT_CENTER, null);
                                    }
                                }
                            }
                            Map<String, HSImageView> map = this.y2;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                if (!Intrinsics.areEqual(linkedHashMap.get(entry.getKey()), Boolean.TRUE)) {
                                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                                }
                            }
                            PlayerSeekBar playerSeekBar2 = this;
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                Object key = entry2.getKey();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(playerSeekBar2, (View) entry2.getValue());
                                playerSeekBar2.y2.remove(key);
                            }
                            ((ArrayList) this.C2).clear();
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).subscribe(new Consumer() { // from class: X.04Yh
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                        }
                    }, new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(169), 137)), getMCd());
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
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJIILIIL(float f, float f2) {
        setMThumbRadius(f);
        this.n = f2;
        if (f2 < 0.0f) {
            this.n = this.f6282m * 2;
        }
        this.r = this.n;
        float f3 = this.f6282m;
        this.q = f3;
        this.P0 = f3;
        this.V0 = this.s;
        this.b1 = f3;
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        if (this.A) {
            f = this.s;
        } else {
            f = this.f6282m;
        }
        this.V = f;
        int iResolveSize = ViewGroup.resolveSize(getSuggestedMinimumHeight(), i2);
        int paddingTop = (((int) this.V) * 2) + getPaddingTop() + getPaddingBottom();
        if (iResolveSize < paddingTop) {
            iResolveSize = paddingTop;
        }
        setMeasuredDimension(ViewGroup.resolveSize(getSuggestedMinimumWidth(), i), iResolveSize);
        this.I = getPaddingLeft() + this.V;
        float measuredWidth = (getMeasuredWidth() - getPaddingRight()) - this.V;
        this.f6280J = measuredWidth;
        this.C = measuredWidth - this.I;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = true;
        this.x = true;
        this.A = true;
        this.E = 1;
        this.K = Float.MAX_VALUE;
        this.L = Float.MAX_VALUE;
        this.g1 = CollectionsKt__CollectionsKt.emptyList();
        this.u1 = 10;
        this.v1 = UtilityKotlinExtentionsKt.LJIIJ(10);
        this.x1 = true;
        this.L1 = true;
        this.T1 = 100;
        this.g2 = true;
        this.p2 = true;
        this.y2 = new LinkedHashMap();
        this.C2 = new ArrayList();
        this.G2 = UtilityKotlinExtentionsKt.LJIIIZ(8.0f);
        this.H2 = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(92));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e4b, R.attr.__res_0x7f040e8c, R.attr.__res_0x7f040e96, R.attr.__res_0x7f040e97, R.attr.__res_0x7f040ea7, R.attr.__res_0x7f040ea9, R.attr.__res_0x7f040eb8, R.attr.__res_0x7f040eb9, R.attr.__res_0x7f040eba, R.attr.__res_0x7f040ebb, R.attr.__res_0x7f040ebc, R.attr.__res_0x7f040ebd, R.attr.__res_0x7f040ebe, R.attr.__res_0x7f040ebf}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.l = typedArrayObtainStyledAttributes.getColor(6, C1621630sBy.LJ(R.color.__res_0x7f060919));
        setMThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 15));
        float f = this.f6282m;
        this.o = f;
        this.q = f;
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        this.n = dimensionPixelSize;
        if (dimensionPixelSize < 0.0f) {
            this.n = this.f6282m * 2;
        }
        float f2 = this.n;
        this.p = f2;
        this.r = f2;
        this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 20);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) UIUtils.dip2Px(context, 1.0f));
        this.d = dimensionPixelSize2;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize2);
        int color = typedArrayObtainStyledAttributes.getColor(11, C1621630sBy.LJ(R.color.__res_0x7f061d0e));
        this.f = color;
        this.g = typedArrayObtainStyledAttributes.getColor(13, color);
        this.h = typedArrayObtainStyledAttributes.getColor(12, 0);
        this.f6283t = typedArrayObtainStyledAttributes.getColor(8, 0);
        this.j = typedArrayObtainStyledAttributes.getColor(5, C1621630sBy.LJ(R.color.__res_0x7f060919));
        this.k = typedArrayObtainStyledAttributes.getColor(0, C1621630sBy.LJ(R.color.__res_0x7f060919));
        this.u = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.A = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.W = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.H1 = this.d;
        float f3 = this.f6282m;
        this.P0 = f3;
        this.V0 = this.s;
        this.b1 = f3;
        LIZ();
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0110, code lost:
    
        if (r24.z == false) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.graphics.Canvas r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar.LIZIZ(android.graphics.Canvas, boolean):void");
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

    public static final void LIZJ(PlayerSeekBar playerSeekBar, int i, float f, float f2) {
        if (((ArrayList) playerSeekBar.C2).size() < (i + 1) * 2) {
            ((ArrayList) playerSeekBar.C2).add(Float.valueOf(f));
            ((ArrayList) playerSeekBar.C2).add(Float.valueOf(f2));
            return;
        }
        int i2 = i * 2;
        ((ArrayList) playerSeekBar.C2).set(i2, Float.valueOf(f));
        ((ArrayList) playerSeekBar.C2).set(i2 + 1, Float.valueOf(f2));
    }

    public final void LJ(Canvas canvas, float f, float f2, float f3) {
        float f4 = f3 / 2;
        this.W.setStrokeWidth(0.0f);
        canvas.drawArc(new RectF(f - f4, f2 - f4, f + f4, f2 + f4), 90.0f, 180.0f, true, this.W);
        this.W.setStrokeWidth(f3);
    }

    public final void LIZLLL(Canvas canvas, float f, float f2, float f3, float f4) {
        float f5 = f4 / 2;
        this.W.setStrokeWidth(0.0f);
        float f6 = f3 - f5;
        float f7 = f3 + f5;
        canvas.drawArc(new RectF(f - f5, f6, f + f5, f7), 90.0f, 180.0f, true, this.W);
        canvas.drawArc(new RectF(f2 - f5, f6, f2 + f5, f7), -90.0f, 180.0f, true, this.W);
        this.W.setStrokeWidth(f4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() < 1) {
            return;
        }
        HSImageView hSImageView = this.x2;
        float f = 2;
        float paddingTop = (getPaddingTop() / f) + (getMeasuredHeight() / f);
        int iLIZJ = C1621630sBy.LIZJ(24.0f);
        if (hSImageView != null) {
            float f2 = this.B;
            float f3 = iLIZJ;
            hSImageView.layout((int) (f2 - f3), (int) (paddingTop - f3), (int) (f2 + f3), (int) (paddingTop + f3));
        }
    }

    public final void LJIIJJI(long j, long j2, boolean z, long j3, boolean z2) {
        float f;
        int i = this.T1;
        if (i != 100) {
            f = j;
        } else if (j2 > 0) {
            f = (((j - j3) * 1.0f) / (j2 - j3)) * 100;
        } else {
            f = 0.0f;
        }
        if (this.a == f) {
            return;
        }
        float f2 = i;
        if (f > f2) {
            f = f2;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.a = f;
        InterfaceC1828106z6 interfaceC1828106z6 = this.C1;
        if (interfaceC1828106z6 != null) {
            interfaceC1828106z6.P0(this, f, z, 0.0f);
        }
        if (z && !this.D) {
            List<C1827406yz> list = this.g1;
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
                    long j4 = c1827406yz2.c;
                    long j5 = c1827406yz2.d;
                    if (Math.abs(j4 - j5) < 20000) {
                        j5 += 20000;
                    }
                    if (j4 <= j && j <= j5) {
                        c1827406yz = c1827406yz2;
                    }
                }
                if (c1827406yz != null) {
                    if (!this.F) {
                        this.F = true;
                        InterfaceC1828106z6 interfaceC1828106z62 = this.C1;
                        if (interfaceC1828106z62 != null) {
                            interfaceC1828106z62.sc(this, true, c1827406yz);
                        }
                    }
                } else if (this.F) {
                    this.F = false;
                    InterfaceC1828106z6 interfaceC1828106z63 = this.C1;
                    if (interfaceC1828106z63 != null) {
                        interfaceC1828106z63.sc(this, false, c1827406yz);
                    }
                }
            }
        }
        if (z2) {
            invalidate();
        }
    }

    public final void LJIILL(float f, float f2, float f3, float f4, float f5, float f6, int i, int i2) {
        AnimatorSet duration;
        AnimatorSet animatorSet = this.P1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.P1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (this.x) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 9));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            arrayList.add(valueAnimatorOfFloat);
        }
        if (this.U) {
            if (f3 != f4) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f3, f4);
                valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(this, 10));
                Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                arrayList.add(valueAnimatorOfFloat2);
            }
            if (f5 != f6) {
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f5, f6);
                valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.5f));
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS191S0100000_3(this, 11));
                Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                arrayList.add(valueAnimatorOfFloat3);
            }
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(i, i2);
            valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS191S0100000_3(this, 12));
            Intrinsics.checkNotNull(valueAnimatorOfFloat4);
            arrayList.add(valueAnimatorOfFloat4);
        }
        AnimatorSet animatorSet2 = this.P1;
        if (animatorSet2 != null && (duration = animatorSet2.setDuration(200L)) != null) {
            duration.playTogether(arrayList);
        }
        AnimatorSet animatorSet3 = this.P1;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }
}
