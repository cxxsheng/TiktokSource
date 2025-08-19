package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.net.Uri;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fresco.heif.HeifDecoder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0LAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542850LAq {
    public static final void LJIIIZ(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static final int[] LJFF(String str) {
        if (!FileUtils.LIZJ(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        FileAdapterUtils.LIZLLL(str, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    public static final Canvas LJI(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Canvas canvas = new Canvas(bitmap);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        return canvas;
    }

    public static final int[] LJ(String str) {
        int[] iArrLJFF = LJFF(str);
        if (iArrLJFF == null) {
            return null;
        }
        if (ArraysKt___ArraysKt.contains(new Integer[]{90, 270}, Integer.valueOf(FileMetaInfoQueryManager.LJ(6, str)))) {
            return new int[]{iArrLJFF[1], iArrLJFF[0]};
        }
        return iArrLJFF;
    }

    public static final String LJII(String stuff) {
        Intrinsics.checkNotNullParameter(stuff, "stuff");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append(stuff);
        return StringBuilderCache.release(sb);
    }

    public static final Bitmap LJIIIIZZ(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        LJIIIZ(bitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static final Bitmap LIZIZ(String str, int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        FileAdapterUtils.LIZLLL(str, options);
        if (i != 0 && i2 != 0) {
            int i4 = options.outWidth;
            int i5 = options.outHeight;
            if (i4 > i || i5 > i2) {
                int i6 = i4 >> 1;
                int i7 = i5 >> 1;
                while (i6 / i3 > i && i7 / i3 > i2) {
                    i3 <<= 1;
                }
            }
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = config;
        return FileAdapterUtils.LIZLLL(str, options);
    }

    public static final Bitmap LJIILJJIL(Bitmap bitmap, int i, int i2, Bitmap.Config config) {
        float f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f2 = 0.0f;
        if (i > i2) {
            float f3 = (i * 1.0f) / i2;
            float f4 = width / f3;
            if (height > f4) {
                f = (height - f4) / 2;
                height = f4;
            } else {
                float f5 = f3 * height;
                f = 0.0f;
                f2 = (width - f5) / 2;
                width = f5;
            }
        } else if (i < i2) {
            float f6 = (i2 * 1.0f) / i;
            float f7 = height / f6;
            if (width > f7) {
                f2 = (width - f7) / 2;
                width = f7;
                f = 0.0f;
            } else {
                float f8 = f6 * width;
                f = (height - f8) / 2;
                height = f8;
            }
        } else if (width > height) {
            f = 0.0f;
            f2 = (width - height) / 2;
            width = height;
        } else {
            f = (height - width) / 2;
            height = width;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Rect rect = new Rect((int) f2, (int) f, (int) (f2 + width), (int) (f + height));
        Rect rect2 = new Rect(0, 0, i, i2);
        Canvas canvasLJI = LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvasLJI.drawBitmap(bitmap, rect, rect2, paint);
        LJIIIZ(bitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static final Bitmap LJIILLIIL(Bitmap bitmap, int i, int i2, Bitmap.Config config) {
        Rect rect;
        Rect rect2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
            float f = height * ((i * 1.0f) / width);
            if (i2 >= f) {
                int i3 = (i2 - ((int) f)) / 2;
                rect = new Rect(0, 0, width, height);
                rect2 = new Rect(0, i3, i, (int) (i3 + f));
            } else {
                int i4 = (((int) f) - i2) / 2;
                rect = new Rect(0, i4, width, i4 + i2);
                rect2 = new Rect(0, 0, i, i2);
            }
            Canvas canvasLJI = LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            canvasLJI.drawBitmap(bitmap, rect, rect2, paint);
            LJIIIZ(bitmap);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    public static final boolean LJIIJ(int i, Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return false;
        }
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateImageToPreview saveImageBitmap start, bitmap: ");
        sb.append(bitmap.getWidth());
        sb.append(' ');
        sb.append(bitmap.getHeight());
        C1G59.LJIILJJIL(c1dwt, "aigc_unify", StringBuilderCache.release(sb));
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        Throwable th = null;
        try {
            Intrinsics.checkNotNull(compressFormat);
            bitmap.compress(compressFormat, i, bufferedOutputStream);
            bufferedOutputStream.flush();
            CloseableKt.closeFinally(bufferedOutputStream, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("animateImageToPreview saveImageBitmap end, bitmap: ");
            sb2.append(bitmap.getWidth());
            sb2.append(' ');
            sb2.append(bitmap.getHeight());
            C1G59.LJIILJJIL(c1dwt, "aigc_unify", StringBuilderCache.release(sb2));
            return true;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.res23.mvb", "saimbit", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(bufferedOutputStream, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r6 < r4) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r6 < r4) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LJIILL(android.graphics.Bitmap r12, int r13, int r14, android.graphics.Bitmap.Config r15) {
        /*
            java.lang.String r0 = "bm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            int r8 = r12.getWidth()
            int r7 = r12.getHeight()
            if (r8 <= 0) goto L86
            if (r7 <= 0) goto L86
            float r6 = (float) r13
            r11 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 * r11
            float r5 = (float) r8
            float r6 = r6 / r5
            float r4 = (float) r14
            float r4 = r4 * r11
            float r3 = (float) r7
            float r4 = r4 / r3
            int r10 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            r2 = 1
            r1 = 0
            if (r10 <= 0) goto L68
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 <= 0) goto L68
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L77
        L2e:
            r4 = 1
        L2f:
            android.graphics.Bitmap r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r13, r14, r15)
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r9.eraseColor(r0)
            float r3 = r3 * r6
            int r3 = (int) r3
            float r5 = r5 * r6
            int r0 = (int) r5
            if (r4 == 0) goto L62
            int r0 = r14 - r3
            int r5 = r0 / 2
            r0 = 0
        L43:
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>(r1, r1, r8, r7)
            android.graphics.Rect r3 = new android.graphics.Rect
            int r13 = r13 - r0
            int r14 = r14 - r5
            r3.<init>(r0, r5, r13, r14)
            android.graphics.Canvas r1 = LJI(r9)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r0.setAntiAlias(r2)
            r1.drawBitmap(r12, r4, r3, r0)
            LJIIIZ(r12)
            return r9
        L62:
            int r0 = r13 - r0
            int r0 = r0 / 2
            r5 = 0
            goto L43
        L68:
            int r9 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r9 > 0) goto L71
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 < 0) goto L71
            goto L2e
        L71:
            if (r10 < 0) goto L7b
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 > 0) goto L7b
        L77:
            r11 = r4
        L78:
            r6 = r11
            r4 = 0
            goto L2f
        L7b:
            if (r9 >= 0) goto L78
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 >= 0) goto L78
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L77
            goto L2e
        L86:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C542850LAq.LJIILL(android.graphics.Bitmap, int, int, android.graphics.Bitmap$Config):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0LAr] */
    public static final Bitmap LIZ(final String str, Bitmap.Config config, boolean z, int i, int i2) throws InterruptedException {
        UrlModel urlModel;
        ResizeOptions resizeOptions;
        Intrinsics.checkNotNullParameter(config, "config");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Uri uriLJII = FileAdapterUtils.LJII(str);
        if (uriLJII == null) {
            urlModel = null;
        } else {
            urlModel = new UrlModel();
            ArrayList arrayList = new ArrayList();
            String string = uriLJII.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
            urlModel.setUrlList(arrayList);
        }
        if (!z) {
            config = Bitmap.Config.RGB_565;
        }
        final ?? r6 = new Consumer() { // from class: X.0LAr
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                objectRef.element = obj;
                if (obj == 0) {
                    C433190Gry c433190Gry = C433190Gry.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MvBitmapUtils#decodeBitmap bitmap is null, path is ");
                    sb.append(str);
                    C1G59.LJI(c433190Gry, StringBuilderCache.release(sb));
                    Throwable th = new Throwable();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MvBitmapUtils#decodeBitmap bitmap is null, path is ");
                    sb2.append(str);
                    String strRelease = StringBuilderCache.release(sb2);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, strRelease);
                }
                countDownLatch.countDown();
            }
        };
        Intrinsics.checkNotNullParameter(config, "config");
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        ImageRequest[] imageRequestArrCreateImageRequests = AVFrescoHelper.createImageRequests(urlModel, resizeOptions, Priority.MEDIUM, null, config);
        Intrinsics.checkNotNull(imageRequestArrCreateImageRequests);
        if (imageRequestArrCreateImageRequests.length != 0) {
            imagePipeline.fetchDecodedImage(imageRequestArrCreateImageRequests[0], null).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqd
                public final /* synthetic */ boolean LIZ = false;

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    dataSource.close();
                    r6.accept(null);
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    CloseableReference<Bitmap> previewBitmap;
                    Bitmap underlyingBitmap;
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    if (dataSource.isFinished()) {
                        CloseableReference<CloseableImage> result = dataSource.getResult();
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                        if (result != null) {
                            if (result.get() instanceof CloseableBitmap) {
                                if (result.get() instanceof HeifDecoder.HeifBitmap) {
                                    CloseableImage closeableImage = result.get();
                                    Intrinsics.checkNotNull(closeableImage, "null cannot be cast to non-null type com.bytedance.fresco.heif.HeifDecoder.HeifBitmap");
                                    CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) closeableImage;
                                    Bitmap underlyingBitmap2 = closeableStaticBitmap.getUnderlyingBitmap();
                                    Bitmap bitmapCopy = underlyingBitmap2.copy(underlyingBitmap2.getConfig(), underlyingBitmap2.isMutable());
                                    Intrinsics.checkNotNull(bitmapCopy);
                                    underlyingBitmap = C542850LAq.LJIIIIZZ(bitmapCopy, closeableStaticBitmap.getRotationAngle());
                                } else {
                                    CloseableImage closeableImage2 = result.get();
                                    Intrinsics.checkNotNull(closeableImage2, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
                                    underlyingBitmap = ((CloseableBitmap) closeableImage2).getUnderlyingBitmap();
                                }
                            } else if (result.get() instanceof CloseableAnimatedImage) {
                                CloseableImage closeableImage3 = result.get();
                                Intrinsics.checkNotNull(closeableImage3, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableAnimatedImage");
                                CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage3;
                                AnimatedImage image = closeableAnimatedImage.getImage();
                                if (image != null && image.getFrameCount() > 0 && (previewBitmap = closeableAnimatedImage.getImageResult().getPreviewBitmap()) != null) {
                                    underlyingBitmap = previewBitmap.get();
                                }
                            }
                            if (underlyingBitmap != null) {
                                try {
                                    if (this.LIZ) {
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = underlyingBitmap.copy(underlyingBitmap.getConfig(), underlyingBitmap.isMutable());
                                    } else {
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(underlyingBitmap);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.res23.MvBitmapUtilsKt$loadBitmapAsynchronized$1", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                            }
                        }
                        try {
                            r6.accept(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            dataSource.close();
                        } finally {
                            CloseableReference.closeSafely(result);
                        }
                    }
                }
            }, CallerThreadExecutor.getInstance());
        }
        countDownLatch.await();
        return (Bitmap) objectRef.element;
    }

    public static final Bitmap LIZJ(String str, int i, int i2, int i3, Bitmap.Config config, boolean z) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!FileUtils.LIZJ(str)) {
            return null;
        }
        FileMetaInfoQueryManager.LJ(6, str);
        return LJIIL(str, i, i2, i3, config, z);
    }

    public static final boolean LJIIJJI(String str, String str2, int i, int i2, int i3, Bitmap.CompressFormat compressFormat) {
        Bitmap bitmapLIZJ = LIZJ(str, i, i2, i3, Bitmap.Config.RGB_565, false);
        if (bitmapLIZJ == null && (bitmapLIZJ = LIZIZ(str, i, i2, Bitmap.Config.RGB_565)) == null) {
            return false;
        }
        return LJIIJ(100, compressFormat, bitmapLIZJ, new File(str2));
    }

    public static final Bitmap LJIIL(String str, int i, int i2, int i3, Bitmap.Config config, boolean z) throws InterruptedException {
        Intrinsics.checkNotNullParameter(config, "config");
        Bitmap bitmapLIZ = LIZ(str, config, z, i, i2);
        if (bitmapLIZ != null) {
            int i4 = 0;
            try {
                Bitmap bitmapLJIIIIZZ = LJIIIIZZ(bitmapLIZ, 0);
                if (bitmapLJIIIIZZ != null) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 != 5) {
                                        return LJIILJJIL(bitmapLJIIIIZZ, i, i2, config);
                                    }
                                    int width = bitmapLJIIIIZZ.getWidth();
                                    int height = bitmapLJIIIIZZ.getHeight();
                                    if (width > 0 && height > 0) {
                                        int i5 = width * 16;
                                        if (i5 < height * 9) {
                                            int i6 = i5 / 9;
                                            i4 = (height - i6) / 2;
                                            height = i6;
                                        }
                                        Matrix matrix = new Matrix();
                                        float f = i / width;
                                        matrix.postScale(f, f);
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLJIIIIZZ, 0, i4, width, height, matrix, false);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                        LJIIIZ(bitmapLJIIIIZZ);
                                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    }
                                } else {
                                    int width2 = bitmapLJIIIIZZ.getWidth();
                                    int height2 = bitmapLJIIIIZZ.getHeight();
                                    if (width2 > 0 && height2 > 0) {
                                        if (width2 <= i && height2 <= i2) {
                                            return bitmapLJIIIIZZ;
                                        }
                                        float f2 = width2;
                                        float f3 = height2;
                                        float fMin = Math.min((i * 1.0f) / f2, (i2 * 1.0f) / f3);
                                        int i7 = (int) (f2 * fMin);
                                        int i8 = (int) (f3 * fMin);
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i7, i8, config);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                                        Rect rect = new Rect(0, 0, width2, height2);
                                        Rect rect2 = new Rect(0, 0, i7, i8);
                                        Canvas canvasLJI = LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                                        Paint paint = new Paint();
                                        paint.setAntiAlias(true);
                                        canvasLJI.drawBitmap(bitmapLJIIIIZZ, rect, rect2, paint);
                                        LJIIIZ(bitmapLJIIIIZZ);
                                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                                    }
                                }
                                return null;
                            }
                            return LJIILL(bitmapLJIIIIZZ, i, i2, config);
                        }
                        return LJIILLIIL(bitmapLJIIIIZZ, i, i2, config);
                    }
                    return LJIILJJIL(bitmapLJIIIIZZ, i, i2, config);
                }
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.res23.mvb", "zoimg", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
