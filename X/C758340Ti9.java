package X;

import Y.AActionS582S0100000_18;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.PublishCoverDefaultConfig;
import com.ss.android.ugc.aweme.shortvideo.experiment.FixVideoPublishANR;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniCoverCompiler;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.ALambdaS4S2110000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Subscription;

/* renamed from: X.0Ti9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C758340Ti9 extends AbstractC758270Ti2 {
    public final CreationData LIZJ;
    public final List<InfiniPackData> LIZLLL;
    public final C758330Ti8 LJ;
    public final boolean LJFF;
    public final String LJI;
    public Subscription LJII;
    public InfiniCoverCompiler LJIIIIZZ;
    public final ReentrantLock LJIIIZ;
    public final C758370TiC LJIIJ;
    public Float LJIIJJI;
    public Boolean LJIIL;
    public final float LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;

    @Override // X.AbstractC758270Ti2
    public final C758340Ti9 LIZ() {
        if (((Boolean) FixVideoPublishANR.LIZ.getValue()).booleanValue()) {
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS849S0100000_18(this, 296), 31, null);
            return this;
        }
        this.LJIIIZ.lock();
        Subscription subscription = this.LJII;
        if (subscription != null) {
            subscription.cancel();
        }
        this.LJIIIZ.unlock();
        return this;
    }

    public final void LIZJ() {
        this.LJIIIZ.lock();
        FlowableCreate flowableCreateLJI = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0Ti5
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:134:0x0139 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:141:0x0171 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x016f A[PHI: r0
              0x016f: PHI (r0v15 java.lang.String) = (r0v14 java.lang.String), (r0v27 java.lang.String) binds: [B:77:0x0121, B:93:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC544290LGe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(io.reactivex.FlowableEmitter<com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData> r15) {
                /*
                    Method dump skipped, instructions count: 500
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C758300Ti5.LIZ(io.reactivex.FlowableEmitter):void");
            }
        }, BackpressureStrategy.BUFFER);
        AActionS582S0100000_18 aActionS582S0100000_18 = new AActionS582S0100000_18(this, 0);
        C925940a5t c925940a5t = Functions.LIZLLL;
        C1632180sSz c1632180sSz = Functions.LJI;
        ObjectHelper.requireNonNull(c925940a5t, "onSubscribe is null");
        ObjectHelper.requireNonNull(c1632180sSz, "onRequest is null");
        ObjectHelper.requireNonNull(aActionS582S0100000_18, "onCancel is null");
        Flowable flowableObserveOn = new C1632200sT1(flowableCreateLJI, c925940a5t, aActionS582S0100000_18).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.io());
        Intrinsics.checkNotNull(flowableObserveOn);
        flowableObserveOn.LJJIJIL(new InterfaceC1630820sQn<InfiniPackData>() { // from class: X.0Thw
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:170:0x0375  */
            /* JADX WARN: Removed duplicated region for block: B:196:0x0429  */
            /* JADX WARN: Removed duplicated region for block: B:218:0x0494  */
            /* JADX WARN: Removed duplicated region for block: B:264:0x05af  */
            /* JADX WARN: Removed duplicated region for block: B:325:0x0777  */
            /* JADX WARN: Removed duplicated region for block: B:328:0x0787  */
            /* JADX WARN: Removed duplicated region for block: B:331:0x07b0  */
            /* JADX WARN: Removed duplicated region for block: B:354:0x082b  */
            /* JADX WARN: Removed duplicated region for block: B:359:0x0834 A[PHI: r9 r10
              0x0834: PHI (r9v5 kotlin.Pair) = (r9v4 kotlin.Pair), (r9v7 kotlin.Pair) binds: [B:357:0x0830, B:324:0x0775] A[DONT_GENERATE, DONT_INLINE]
              0x0834: PHI (r10v2 int) = (r10v1 int), (r10v4 int) binds: [B:357:0x0830, B:324:0x0775] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:363:0x0843  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0176  */
            /* JADX WARN: Type inference failed for: r2v145, types: [T, java.util.concurrent.CountDownLatch] */
            @Override // X.InterfaceC1631510sRu
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(java.lang.Object r29) throws java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 2582
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C758210Thw.onNext(java.lang.Object):void");
            }

            @Override // X.InterfaceC1631510sRu
            public final void onComplete() {
                InterfaceC758280Ti3 interfaceC758280Ti3 = this.a.LIZ;
                if (interfaceC758280Ti3 != null) {
                    interfaceC758280Ti3.onComplete();
                }
            }

            @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
            public final void onSubscribe(Subscription s) {
                Intrinsics.checkNotNullParameter(s, "s");
                C758340Ti9 c758340Ti9 = this.a;
                c758340Ti9.LJII = s;
                if (c758340Ti9.LIZIZ.LIZ) {
                    s.request(1L);
                }
            }

            @Override // X.InterfaceC1631510sRu
            public final void onError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C758340Ti9 c758340Ti9 = this.a;
                String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(t2);
                c758340Ti9.getClass();
                CreativeMonitorExperiment.LJII("publish_page_cover_load_result", new ALambdaS4S2110000_18((InfiniPackData) null, "error", false, strStackTraceToString, 3));
                InterfaceC758280Ti3 interfaceC758280Ti3 = this.a.LIZ;
                if (interfaceC758280Ti3 != null) {
                    interfaceC758280Ti3.failed(t2);
                }
                C758340Ti9 c758340Ti92 = this.a;
                if (c758340Ti92.LIZIZ.LIZIZ) {
                    c758340Ti92.LIZ();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x007b A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:11:0x007c A[RETURN] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static android.graphics.Bitmap LIZ(android.graphics.Bitmap r12, java.util.List r13) {
                /*
                    r7 = 0
                    java.lang.Object r0 = r13.get(r7)     // Catch: java.lang.Throwable -> L65
                    java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L65
                    float r11 = r0.floatValue()     // Catch: java.lang.Throwable -> L65
                    r0 = 1
                    java.lang.Object r0 = r13.get(r0)     // Catch: java.lang.Throwable -> L65
                    java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L65
                    float r10 = r0.floatValue()     // Catch: java.lang.Throwable -> L65
                    r0 = 2
                    java.lang.Object r0 = r13.get(r0)     // Catch: java.lang.Throwable -> L65
                    java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L65
                    float r9 = r0.floatValue()     // Catch: java.lang.Throwable -> L65
                    r0 = 3
                    java.lang.Object r0 = r13.get(r0)     // Catch: java.lang.Throwable -> L65
                    java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L65
                    float r8 = r0.floatValue()     // Catch: java.lang.Throwable -> L65
                    int r6 = r12.getWidth()     // Catch: java.lang.Throwable -> L65
                    int r5 = r12.getHeight()     // Catch: java.lang.Throwable -> L65
                    float r1 = (float) r6     // Catch: java.lang.Throwable -> L65
                    float r0 = r11 * r1
                    int r4 = (int) r0     // Catch: java.lang.Throwable -> L65
                    float r3 = (float) r5     // Catch: java.lang.Throwable -> L65
                    float r0 = r10 * r3
                    int r2 = (int) r0     // Catch: java.lang.Throwable -> L65
                    float r9 = r9 - r11
                    float r9 = r9 * r1
                    int r1 = (int) r9     // Catch: java.lang.Throwable -> L65
                    float r8 = r8 - r10
                    float r8 = r8 * r3
                    int r0 = (int) r8     // Catch: java.lang.Throwable -> L65
                    int r3 = kotlin.ranges.RangesKt.coerceIn(r4, r7, r6)     // Catch: java.lang.Throwable -> L65
                    int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r7, r5)     // Catch: java.lang.Throwable -> L65
                    int r6 = r6 - r3
                    int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r7, r6)     // Catch: java.lang.Throwable -> L65
                    int r5 = r5 - r2
                    int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r7, r5)     // Catch: java.lang.Throwable -> L65
                    android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r12, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L65
                    java.lang.String r0 = "createBitmap(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Throwable -> L65
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L63
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L63
                    goto L79
                L63:
                    r4 = move-exception
                    goto L67
                L65:
                    r4 = move-exception
                    r5 = r12
                L67:
                    java.lang.String r3 = "c.s.a.u.aw.sho.ui.com.ut.cov.InfiniPublishCoverProducer$createSubscriber$1"
                    java.lang.String r2 = "cropBitmapForCoverFusion"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                L79:
                    if (r5 == 0) goto L7c
                    return r5
                L7c:
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C758210Thw.LIZ(android.graphics.Bitmap, java.util.List):android.graphics.Bitmap");
            }
        });
        this.LJIIIZ.unlock();
    }

    public /* synthetic */ C758340Ti9(CreationData creationData, List list) {
        this(creationData, list, null, false);
    }

    public final void LIZIZ(C758330Ti8 c758330Ti8, Bitmap bitmap, String str) {
        String str2 = null;
        if (StringUtilsKt.isNonNullOrEmpty(c758330Ti8.LIZIZ)) {
            Bitmap bitmapLJII = C2293861Ejl.LJII(bitmap.getWidth(), bitmap.getHeight(), c758330Ti8.LIZIZ);
            if (bitmapLJII != null) {
                int width = bitmapLJII.getWidth();
                int height = bitmap.getHeight() - bitmapLJII.getHeight();
                int width2 = (bitmap.getWidth() - width) / 2;
                int i = height / 2;
                if (!C2293861Ejl.LJIIIZ(bitmap)) {
                    Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
                    if (!C2293861Ejl.LJIIIZ(bitmapLJII)) {
                        Paint paint = new Paint(1);
                        Canvas canvas = new Canvas(bitmapCopy);
                        paint.setAlpha(255);
                        Intrinsics.checkNotNull(bitmapLJII);
                        canvas.drawBitmap(bitmapLJII, width2, i, paint);
                    }
                    if (bitmapCopy != null) {
                        bitmap = bitmapCopy;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(this.LJI));
                sb.append(UUID.randomUUID());
                String strRelease = StringBuilderCache.release(sb);
                if (C1120920fAN.LIZLLL(60, Bitmap.CompressFormat.JPEG, bitmap, new File(strRelease))) {
                    str2 = strRelease;
                }
                bitmap.recycle();
                bitmapLJII.recycle();
            }
        }
        InterfaceC758280Ti3 interfaceC758280Ti3 = this.LIZ;
        if (interfaceC758280Ti3 != null) {
            if (str2 != null) {
                str = str2;
            }
            interfaceC758280Ti3.LIZ(str);
        }
    }

    public C758340Ti9(CreationData creationData, List<InfiniPackData> packDataList, C758330Ti8 c758330Ti8, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packDataList, "packDataList");
        this.LIZJ = creationData;
        this.LIZLLL = packDataList;
        this.LJ = c758330Ti8;
        this.LJFF = z;
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        this.LJI = creationId;
        this.LJIIIZ = new ReentrantLock();
        C1783510wP4 c1783510wP4 = C758640Tid.LIZ;
        this.LJIIJ = new C758370TiC("CoverProducer");
        this.LJIILIIL = PublishCoverDefaultConfig.LIZ();
        this.LJIILJJIL = "";
        this.LJIILL = "";
    }
}
