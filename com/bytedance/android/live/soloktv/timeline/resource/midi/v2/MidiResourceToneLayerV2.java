package com.bytedance.android.live.soloktv.timeline.resource.midi.v2;

import O.O;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C442650HHg;
import X.C656340Pi1;
import X.C660920PpP;
import X.C661980Pr7;
import X.C662020PrB;
import X.C662030PrC;
import X.C668970Q5s;
import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiResourceToneLayerV2 {
    public final C660920PpP LIZ;
    public final String LIZIZ;
    public C656340Pi1 LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final Bitmap LJIIIIZZ;
    public final Paint LJIIIZ;
    public final Paint LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;
    public final Bitmap LJIILIIL;
    public final Paint LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public final int LJIJ;
    public final Rect LJIJI;
    public final Rect LJIJJ;
    public final Rect LJIJJLI;
    public final Rect LJIL;
    public int LJJ;
    public boolean LJJI;
    public Disposable LJJIFFI;
    public float LJJII;
    public boolean LJJIII;
    public Bitmap LJJIIJ;
    public final Paint LJJIIJZLJL;
    public final Rect LJJIIZ;
    public final Rect LJJIIZI;
    public boolean LJJIJ;
    public Bitmap LJJIJIIJI;
    public final Paint LJJIJIIJIL;
    public float LJJIJIL;
    public final Rect LJJIJL;
    public final Rect LJJIJLIJ;
    public Disposable LJJIL;
    public Disposable LJJIZ;
    public Bitmap LJJJ;
    public Bitmap LJJJI;
    public Bitmap LJJJIL;
    public Bitmap LJJJJ;
    public Bitmap LJJJJI;
    public Disposable LJJJJIZL;
    public final Interpolator LJJJJJ;
    public final Interpolator LJJJJJL;
    public final C662030PrC LJJJJL;
    public final float LJJJJLI;
    public final float LJJJJLL;
    public final Rect LJJJJZ;
    public final Rect LJJJJZI;
    public final Paint LJJJLIIL;
    public final float LJJJLL;
    public final Rect LJJJLZIJ;
    public final float LJJJZ;
    public final TextPaint LJJL;
    public final Paint LJJLI;
    public final float LJJLIIIIJ;
    public final Interpolator LJJLIIIJ;
    public final Interpolator LJJLIIIJILLIZJL;
    public final Interpolator LJJLIIIJJI;
    public final Interpolator LJJLIIIJJIZ;
    public final Interpolator LJJLIIIJL;
    public final Interpolator LJJLIIIJLJLI;
    public final Interpolator LJJLIIIJLLLLLLLZ;
    public int LJJLIIJ;
    public long LJJLIL;
    public final List<Bitmap> LJJLJ;
    public final List<Bitmap> LJJLJLI;
    public final List<Bitmap> LJJLL;
    public final List<Bitmap> LJJZ;
    public final List<Pair<Integer, Integer>> LJJZZI;
    public final Random LJJZZIII;
    public final int LJL;
    public final int LJLI;
    public final int LJLIIIL;
    public final int LJLIIL;
    public final int LJLIL;
    public long LJLILLLLZI;
    public final float LJLJI;
    public float LJLJJI;
    public final CopyOnWriteArrayList<C662020PrB> LJLJJL;
    public final CompositeDisposable LJLJJLL;
    public Disposable LJLJL;
    public Disposable LJLJLJ;
    public int LJLJLLL;

    public final void LIZLLL() {
        this.LJLJJLL.add(Observable.interval(33L, TimeUnit.MILLISECONDS).doOnSubscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 358), 158)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(500L, this, 11), 158)));
    }

    public MidiResourceToneLayerV2(C660920PpP helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = helper;
        this.LIZIZ = "MidiResourceToneLayerV2";
        this.LIZLLL = C668970Q5s.LJJIJ();
        this.LJ = C668970Q5s.LJJIJIIJIL();
        this.LJFF = UtilityKotlinExtentionsKt.LJIIIZ(94);
        float f = 10;
        this.LJI = UtilityKotlinExtentionsKt.LJIIIZ(f);
        this.LJII = UtilityKotlinExtentionsKt.LJIIIZ(f);
        this.LJIIJJI = UtilityKotlinExtentionsKt.LJIIIZ(36);
        this.LJIIL = UtilityKotlinExtentionsKt.LJIIIZ(5);
        this.LJIJ = C1621630sBy.LIZJ(5.0f);
        this.LJIJI = new Rect();
        this.LJIJJ = new Rect();
        this.LJIJJLI = new Rect();
        this.LJIL = new Rect();
        this.LJJIIZ = new Rect();
        this.LJJIIZI = new Rect();
        this.LJJIJL = new Rect();
        this.LJJIJLIJ = new Rect();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJJJJJ = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        this.LJJJJJL = interpolatorCreate2;
        this.LJJJJL = new C662030PrC();
        this.LJJJJLI = UtilityKotlinExtentionsKt.LJIIIZ(150);
        this.LJJJJLL = UtilityKotlinExtentionsKt.LJIIIZ(8);
        this.LJJJJZ = new Rect();
        this.LJJJJZI = new Rect();
        this.LJJJLIIL = new Paint();
        this.LJJJLL = UtilityKotlinExtentionsKt.LJIIIZ(f);
        this.LJJJLZIJ = new Rect();
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(18);
        this.LJJJZ = fLJIIIZ;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(fLJIIIZ);
        Typeface typefaceCreate = Typeface.create(Typeface.createFromAsset(C442650HHg.LIZ().getAssets(), "font/ttlive_ktv_midi_combo_font.ttf"), 3);
        textPaint.setColor(-1);
        textPaint.setTypeface(typefaceCreate);
        this.LJJL = textPaint;
        this.LJJLI = new Paint();
        this.LJJLIIIIJ = UtilityKotlinExtentionsKt.LJIIIZ(30);
        Interpolator interpolatorCreate3 = PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate3, "create(...)");
        this.LJJLIIIJ = interpolatorCreate3;
        Interpolator interpolatorCreate4 = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate4, "create(...)");
        this.LJJLIIIJILLIZJL = interpolatorCreate4;
        Interpolator interpolatorCreate5 = PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate5, "create(...)");
        this.LJJLIIIJJI = interpolatorCreate5;
        this.LJJLIIIJJIZ = interpolatorCreate3;
        this.LJJLIIIJL = interpolatorCreate5;
        Interpolator interpolatorCreate6 = PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate6, "create(...)");
        this.LJJLIIIJLJLI = interpolatorCreate6;
        Interpolator interpolatorCreate7 = PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate7, "create(...)");
        this.LJJLIIIJLLLLLLLZ = interpolatorCreate7;
        this.LJJLIIJ = -1;
        this.LJJZZIII = new Random();
        this.LJL = C1621630sBy.LIZJ(2.0f);
        this.LJLI = C1621630sBy.LIZJ(70.0f);
        this.LJLIIIL = C1621630sBy.LIZJ(30.0f);
        this.LJLIIL = C1621630sBy.LIZJ(80.0f);
        this.LJLIL = C1621630sBy.LIZJ(40.0f);
        this.LJLILLLLZI = 2000L;
        this.LJLJI = C1621630sBy.LIZJ(92.0f);
        this.LJLJJL = new CopyOnWriteArrayList<>();
        this.LJLJJLL = new CompositeDisposable();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de5);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.LJIIIIZZ = bitmapDecodeResource;
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de6);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.LJIILIIL = bitmapDecodeResource2;
        this.LJIIIZ = new Paint();
        this.LJIILJJIL = new Paint();
        Paint paint = new Paint();
        this.LJIIJ = paint;
        this.LJJIIJZLJL = new Paint();
        this.LJJIJIIJIL = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33ffffff"));
        paint.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(0.5f));
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0);
        Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de1);
        Bitmap bitmapDecodeResource5 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de2);
        Bitmap bitmapDecodeResource6 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de3);
        Bitmap bitmapDecodeResource7 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de4);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(bitmapDecodeResource3);
        arrayList.add(bitmapDecodeResource3);
        this.LJJLJ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bitmapDecodeResource3);
        this.LJJZ = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(bitmapDecodeResource3);
        Intrinsics.checkNotNull(bitmapDecodeResource4);
        arrayList3.add(bitmapDecodeResource4);
        Intrinsics.checkNotNull(bitmapDecodeResource5);
        arrayList3.add(bitmapDecodeResource5);
        this.LJJLL = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(bitmapDecodeResource3);
        arrayList4.add(bitmapDecodeResource4);
        arrayList4.add(bitmapDecodeResource5);
        Intrinsics.checkNotNull(bitmapDecodeResource6);
        arrayList4.add(bitmapDecodeResource6);
        Intrinsics.checkNotNull(bitmapDecodeResource7);
        arrayList4.add(bitmapDecodeResource7);
        arrayList4.add(bitmapDecodeResource6);
        arrayList4.add(bitmapDecodeResource7);
        arrayList4.add(bitmapDecodeResource6);
        arrayList4.add(bitmapDecodeResource7);
        this.LJJLJLI = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new Pair(Integer.valueOf(C1621630sBy.LIZJ(12.0f)), Integer.valueOf(C1621630sBy.LIZJ(12.0f))));
        this.LJJZZI = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new LinearInterpolator());
        arrayList6.add(new AccelerateInterpolator());
        arrayList6.add(new DecelerateInterpolator());
        arrayList6.add(new AccelerateDecelerateInterpolator());
        ImageLoader.LJIJ(C661980Pr7.LIZLLL, new BaseBitmapDataSubscriber() { // from class: X.0PrH
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJIIJ = bitmapCopy;
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LIZIZ, new BaseBitmapDataSubscriber() { // from class: X.0PrI
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJIJIIJI = bitmapCopy;
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LJ, new BaseBitmapDataSubscriber() { // from class: X.0PrJ
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJJ = bitmapCopy;
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LJFF, new BaseBitmapDataSubscriber() { // from class: X.0PrD
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJJI = bitmapCopy;
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LIZJ, new BaseBitmapDataSubscriber() { // from class: X.0PrE
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJJIL = bitmapCopy;
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LIZ, new BaseBitmapDataSubscriber() { // from class: X.0PrF
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJJJ = bitmapCopy;
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LJI, new BaseBitmapDataSubscriber() { // from class: X.0PrG
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    this.LIZ.LJJJJI = bitmapCopy;
                }
            }
        });
    }

    public final void LIZJ(Bitmap bitmap, final float f) {
        final float f2 = 1.0f;
        Disposable disposable = this.LJJJJIZL;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        final long j = 200;
        final long j2 = 1500;
        final float f3 = 0.0f;
        this.LJJJJL.LIZLLL = bitmap;
        final long j3 = 1700;
        this.LJLJJLL.add(Observable.interval(33L, TimeUnit.MILLISECONDS).doOnSubscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 351), 158)).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.soloktv.timeline.resource.midi.v2.MidiResourceToneLayerV2$showRightImageHit$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                try {
                    long jLongValue = l.longValue() * 33;
                    if (jLongValue >= j3) {
                        MidiResourceToneLayerV2 midiResourceToneLayerV2 = this;
                        midiResourceToneLayerV2.LJJJJL.LIZLLL = null;
                        Disposable disposable2 = midiResourceToneLayerV2.LJJJJIZL;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                    } else {
                        long j4 = j;
                        if (jLongValue < j4) {
                            float f4 = jLongValue / j4;
                            float interpolation = this.LJJJJJ.getInterpolation(f4);
                            float interpolation2 = this.LJJJJJL.getInterpolation(f4);
                            C662030PrC c662030PrC = this.LJJJJL;
                            c662030PrC.LJII = (f2 - f3) * interpolation;
                            float f5 = f;
                            float f6 = f5 + ((f2 - f5) * interpolation2);
                            c662030PrC.LJFF = f6;
                            c662030PrC.LJI = f6;
                        } else if (jLongValue <= j2) {
                            C662030PrC c662030PrC2 = this.LJJJJL;
                            float f7 = f2;
                            c662030PrC2.LJFF = f7;
                            c662030PrC2.LJI = f7;
                            c662030PrC2.LJII = f2;
                        } else {
                            this.LJJJJL.LJII = 1 - ((jLongValue - j2) / j);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.mid1.v2.MidiResourceToneLayerV2$showRightImageHit$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    String str = this.LIZIZ;
                    String strC = O.C("showRightImageHit exception=", Log.getStackTraceString(e));
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    new StringBuilder();
                    ALogger.e(strLIZIZ, O.C(str, " :", strC, ", invoke class :", MidiResourceToneLayerV2.class.getSimpleName()));
                }
                return Unit.INSTANCE;
            }
        }, 158)));
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x07ce A[PHI: r10
      0x07ce: PHI (r10v2 int) = (r10v1 int), (r10v12 int), (r10v12 int) binds: [B:18:0x0117, B:20:0x0123, B:22:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0384  */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.graphics.Canvas r62, int r63, boolean r64) {
        /*
            Method dump skipped, instructions count: 2026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.timeline.resource.midi.v2.MidiResourceToneLayerV2.LIZ(android.graphics.Canvas, int, boolean):void");
    }

    public final void LIZIZ(float f, float f2, int i, Canvas canvas) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('x');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        this.LJJL.setAlpha((int) (f * 255));
        this.LJJL.setTextSize(this.LJJJZ * f2);
        float fMeasureText = this.LJJL.measureText(strRelease);
        Rect rect = this.LJJJLZIJ;
        int i2 = (int) (rect.right - fMeasureText);
        rect.left = i2;
        int i3 = (int) (this.LJJJJZ.bottom - this.LJJJLL);
        rect.bottom = i3;
        canvas.drawText(strRelease, i2, i3, this.LJJL);
    }
}
