package X;

import Y.ARunnableS168S0200000_37;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0ymJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874800ymJ {
    public static final int LJFF = Math.min(3379, 3379);
    public static final int LJI = Math.min(3379, 3379);
    public final InterfaceC1874260ylR LIZ;
    public C1874360ylb LIZIZ;
    public final TransmitHandler LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public static void LIZIZ(PooledByteBufferInputStream pooledByteBufferInputStream) throws IOException {
        if (pooledByteBufferInputStream != null) {
            try {
                pooledByteBufferInputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.ima.BigImageDrawingHelper", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJI(C1874360ylb c1874360ylb) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (c1874360ylb != null && (bitmap = c1874360ylb.LIZJ) != null && !bitmap.isRecycled()) {
            if (c1874360ylb.LJ.LIZ != this.LIZLLL) {
                c1874360ylb.LIZ();
                return;
            }
            C1874360ylb c1874360ylb2 = this.LIZIZ;
            if (c1874360ylb2 == null || (bitmap2 = c1874360ylb2.LIZJ) == null || (bitmap2.getWidth() < c1874360ylb.LIZJ.getWidth() && this.LIZIZ.LIZJ.getHeight() < c1874360ylb.LIZJ.getHeight())) {
                C1874360ylb c1874360ylb3 = this.LIZIZ;
                if (c1874360ylb3 != null) {
                    c1874360ylb3.LIZ();
                }
                this.LIZIZ = c1874360ylb;
                InterfaceC1874260ylR interfaceC1874260ylR = this.LIZ;
                if (interfaceC1874260ylR != null) {
                    interfaceC1874260ylR.LIZ(c1874360ylb);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1874360ylb LJ(X.C1874210ylM r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.LJ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r5 = 0
            if (r0 != 0) goto L8e
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipelineFactory()
            com.facebook.cache.disk.FileCache r2 = r0.getMainFileCache()
            com.facebook.cache.common.SimpleCacheKey r1 = new com.facebook.cache.common.SimpleCacheKey
            java.lang.String r0 = r7.LJ
            r1.<init>(r0)
            com.facebook.binaryresource.BinaryResource r2 = r2.getResource(r1)
            com.facebook.binaryresource.FileBinaryResource r2 = (com.facebook.binaryresource.FileBinaryResource) r2
            r4 = 0
            if (r2 == 0) goto L27
            java.io.File r0 = r2.getFile()
            if (r0 != 0) goto L42
        L27:
            boolean r0 = r6.LJ
            if (r0 == 0) goto L8e
            java.lang.String r1 = r7.LJ
            java.lang.String r0 = "://"
            int r0 = r1.indexOf(r0)
            java.lang.String r1 = r7.LJ
            if (r0 <= 0) goto L40
            int r0 = r0 + 3
        L39:
            java.lang.String r0 = r1.substring(r0)
            if (r0 != 0) goto L4f
            goto L42
        L40:
            r0 = 0
            goto L39
        L42:
            java.io.File r0 = r2.getFile()     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L7f
            if (r0 != 0) goto L4f
            return r5
        L4f:
            android.graphics.BitmapRegionDecoder r3 = android.graphics.BitmapRegionDecoder.newInstance(r0, r4)     // Catch: java.lang.Throwable -> L7f
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L7f
            r2.<init>()     // Catch: java.lang.Throwable -> L7f
            int r0 = r3.getWidth()     // Catch: java.lang.Throwable -> L7f
            float r1 = (float) r0     // Catch: java.lang.Throwable -> L7f
            int r0 = r3.getHeight()     // Catch: java.lang.Throwable -> L7f
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L7f
            X.0ylb r1 = r6.LIZJ(r7, r1, r0)     // Catch: java.lang.Throwable -> L7f
            if (r1 == 0) goto L7a
            int r0 = r1.LIZ     // Catch: java.lang.Throwable -> L7f
            r2.inSampleSize = r0     // Catch: java.lang.Throwable -> L7f
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L7f
            r2.inPreferredConfig = r0     // Catch: java.lang.Throwable -> L7f
            android.graphics.Rect r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L7f
            android.graphics.Bitmap r0 = r3.decodeRegion(r0, r2)     // Catch: java.lang.Throwable -> L7f
            r1.LIZJ = r0     // Catch: java.lang.Throwable -> L7f
            r1.LIZLLL = r4     // Catch: java.lang.Throwable -> L7f
        L7a:
            r3.recycle()     // Catch: java.lang.Throwable -> L7f
            return r1
        L7e:
            return r5
        L7f:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.tempo2.v.ima.BigImageDrawingHelper"
            java.lang.String r2 = "loadBitmapFromDiskSync"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L8e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1874800ymJ.LJ(X.0ylM):X.0ylb");
    }

    public C1874800ymJ(C1874240ylP c1874240ylP, int i) {
        this.LIZ = c1874240ylP;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigImageDrawingHelper_<init>_mMainHandler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = i;
    }

    public final C1874360ylb LIZLLL(Context context, C1874210ylM c1874210ylM) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(c1874210ylM.LJ.substring(9));
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpen, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            C1874360ylb c1874360ylbLIZJ = LIZJ(c1874210ylM, bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
            if (c1874360ylbLIZJ != null) {
                options.inSampleSize = c1874360ylbLIZJ.LIZ;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                c1874360ylbLIZJ.LIZJ = bitmapRegionDecoderNewInstance.decodeRegion(c1874360ylbLIZJ.LIZIZ, options);
                c1874360ylbLIZJ.LIZLLL = false;
            }
            bitmapRegionDecoderNewInstance.recycle();
            inputStreamOpen.close();
            return c1874360ylbLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.ima.BigImageDrawingHelper", "loadBitmapFromAssetSync", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJFF(Context context, final C1874210ylM c1874210ylM) {
        if (c1874210ylM != null && !TextUtils.isEmpty(c1874210ylM.LJ)) {
            Uri uri = Uri.parse(c1874210ylM.LJ);
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            Method method = C1874820ymL.LIZ;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(config);
            Method method2 = C1874820ymL.LIZ;
            if (method2 != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, imageDecodeOptionsBuilder, new Object[]{0});
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.ima.ByteDanceFrescoUtils", "fixAnimationBug", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                } catch (InvocationTargetException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.v.ima.ByteDanceFrescoUtils", "fixAnimationBug", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                }
            }
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            imagePipeline.fetchEncodedImage(imageRequestBuilderNewBuilderWithSource.build(), context).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: X.0ymK
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    String string;
                    C1874210ylM c1874210ylM2;
                    String string2;
                    Throwable failureCause = dataSource.getFailureCause();
                    C1874800ymJ c1874800ymJ = this.LIZIZ;
                    if (c1874800ymJ.LIZ != null) {
                        C1874360ylb c1874360ylb = c1874800ymJ.LIZIZ;
                        if (c1874360ylb != null && (c1874210ylM2 = c1874360ylb.LJ) != null && c1874210ylM2.LJ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Android BigImageDrawingHelper loading image from remote failed, and the url is ");
                            sb.append(this.LIZIZ.LIZIZ.LJ.LJ);
                            sb.append(". The Fresco throw error msg is ");
                            this.LIZIZ.getClass();
                            if (failureCause != null) {
                                string2 = failureCause.toString();
                            } else {
                                string2 = "unknown error";
                            }
                            sb.append(string2);
                            string = StringBuilderCache.release(sb);
                        } else if (failureCause != null) {
                            string = failureCause.toString();
                        } else {
                            string = "";
                        }
                        this.LIZIZ.LIZ.onImageLoadFailed(string);
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) throws IOException {
                    CloseableReference<PooledByteBuffer> result;
                    PooledByteBufferInputStream pooledByteBufferInputStream;
                    String string;
                    C1874210ylM c1874210ylM2;
                    if (dataSource.isFinished() && (result = dataSource.getResult()) != null) {
                        CloseableReference<PooledByteBuffer> closeableReferenceM680clone = result.m680clone();
                        try {
                            pooledByteBufferInputStream = new PooledByteBufferInputStream(closeableReferenceM680clone.get());
                            try {
                                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance((InputStream) pooledByteBufferInputStream, false);
                                if (bitmapRegionDecoderNewInstance != null) {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    C1874360ylb c1874360ylbLIZJ = this.LIZIZ.LIZJ(c1874210ylM, bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
                                    if (c1874360ylbLIZJ != null) {
                                        options.inSampleSize = c1874360ylbLIZJ.LIZ;
                                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                        c1874360ylbLIZJ.LIZJ = bitmapRegionDecoderNewInstance.decodeRegion(c1874360ylbLIZJ.LIZIZ, options);
                                        c1874360ylbLIZJ.LIZLLL = false;
                                        C1874800ymJ c1874800ymJ = this.LIZIZ;
                                        c1874800ymJ.LIZJ.post(new ARunnableS168S0200000_37(c1874800ymJ, c1874360ylbLIZJ, 14));
                                    }
                                    bitmapRegionDecoderNewInstance.recycle();
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.ima.BigImageDrawingHelper$1", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    C1874800ymJ c1874800ymJ2 = this.LIZIZ;
                                    if (c1874800ymJ2.LIZ != null) {
                                        C1874360ylb c1874360ylb = c1874800ymJ2.LIZIZ;
                                        if (c1874360ylb != null && (c1874210ylM2 = c1874360ylb.LJ) != null && c1874210ylM2.LJ != null) {
                                            string = "Android BigImageDrawingHelper loading image from remote onNewResultImpl failed, and the url is " + this.LIZIZ.LIZIZ.LJ.LJ + ". The Fresco throw error msg is " + th;
                                        } else {
                                            string = th.toString();
                                        }
                                        this.LIZIZ.LIZ.onImageLoadFailed(string);
                                    }
                                } finally {
                                    C1874800ymJ.LIZIZ(pooledByteBufferInputStream);
                                    result.close();
                                    closeableReferenceM680clone.close();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            pooledByteBufferInputStream = null;
                        }
                    }
                }
            }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor());
        }
    }

    public final C1874360ylb LIZJ(C1874210ylM c1874210ylM, float f, float f2) {
        if (f != 0.0f && f2 != 0.0f) {
            float f3 = c1874210ylM.LIZIZ;
            if (f3 != 0.0f) {
                float f4 = c1874210ylM.LIZJ;
                if (f4 != 0.0f) {
                    C1874360ylb c1874360ylb = new C1874360ylb(c1874210ylM);
                    ScalingUtils.ScaleType scaleType = c1874210ylM.LIZLLL;
                    if (scaleType == ScalingUtils.ScaleType.CENTER) {
                        c1874360ylb.LIZIZ = new Rect();
                        Rect rect = new Rect();
                        float f5 = c1874210ylM.LIZIZ;
                        if (f <= f5) {
                            Rect rect2 = c1874360ylb.LIZIZ;
                            rect2.left = 0;
                            rect2.right = (int) f;
                            rect.left = (int) ((f5 - f) / 2.0f);
                            rect.right = (int) ((f5 + f) / 2.0f);
                        } else {
                            Rect rect3 = c1874360ylb.LIZIZ;
                            float f6 = (f - f5) / 2.0f;
                            rect3.left = (int) f6;
                            rect3.right = (int) (f - f6);
                            rect.left = 0;
                            rect.right = (int) f5;
                        }
                        float f7 = c1874210ylM.LIZJ;
                        if (f2 <= f7) {
                            Rect rect4 = c1874360ylb.LIZIZ;
                            rect4.top = 0;
                            rect4.bottom = (int) f2;
                            rect.top = (int) ((f7 - f2) / 2.0f);
                            rect.bottom = (int) ((f7 + f2) / 2.0f);
                        } else {
                            Rect rect5 = c1874360ylb.LIZIZ;
                            float f8 = (f2 - f7) / 2.0f;
                            rect5.top = (int) f8;
                            rect5.bottom = (int) (f2 - f8);
                            rect.top = 0;
                            rect.bottom = (int) f7;
                        }
                        Rect rect6 = c1874360ylb.LIZIZ;
                        float f9 = rect6.right - rect6.left;
                        float f10 = rect6.bottom - rect6.top;
                        c1874360ylb.LIZ = LIZ(c1874210ylM.LJFF, f9, f10, f9, f10);
                    } else if (scaleType == ScalingUtils.ScaleType.FIT_CENTER) {
                        float f11 = f3 / f;
                        float f12 = f4 / f2;
                        Rect rect7 = new Rect();
                        c1874360ylb.LIZIZ = rect7;
                        rect7.top = 0;
                        rect7.bottom = (int) f2;
                        rect7.left = 0;
                        rect7.right = (int) f;
                        Rect rect8 = new Rect();
                        if (f11 <= f12) {
                            float f13 = f11 * f2;
                            rect8.left = 0;
                            rect8.right = (int) c1874210ylM.LIZIZ;
                            float f14 = c1874210ylM.LIZJ;
                            rect8.top = (int) ((f14 - f13) / 2.0f);
                            rect8.bottom = (int) ((f14 + f13) / 2.0f);
                        } else {
                            float f15 = f12 * f;
                            rect8.top = 0;
                            rect8.bottom = (int) c1874210ylM.LIZJ;
                            float f16 = c1874210ylM.LIZIZ;
                            rect8.left = (int) ((f16 - f15) / 2.0f);
                            rect8.right = (int) ((f16 + f15) / 2.0f);
                        }
                        c1874360ylb.LIZ = LIZ(c1874210ylM.LJFF, rect8.right - rect8.left, rect8.bottom - rect8.top, f, f2);
                    } else if (scaleType == ScalingUtils.ScaleType.CENTER_CROP) {
                        float f17 = f3 / f;
                        float f18 = f4 / f2;
                        Rect rect9 = new Rect();
                        rect9.top = 0;
                        rect9.bottom = (int) c1874210ylM.LIZJ;
                        rect9.left = 0;
                        rect9.right = (int) c1874210ylM.LIZIZ;
                        Rect rect10 = new Rect();
                        c1874360ylb.LIZIZ = rect10;
                        if (f17 >= f18) {
                            float f19 = c1874210ylM.LIZJ / f17;
                            rect10.left = 0;
                            rect10.right = (int) f;
                            rect10.top = (int) ((f2 - f19) / 2.0f);
                            rect10.bottom = (int) ((f2 + f19) / 2.0f);
                        } else {
                            float f20 = c1874210ylM.LIZIZ / f18;
                            rect10.left = (int) ((f - f20) / 2.0f);
                            rect10.right = (int) ((f20 + f) / 2.0f);
                            rect10.top = 0;
                            rect10.bottom = (int) f2;
                        }
                        c1874360ylb.LIZ = LIZ(c1874210ylM.LJFF, c1874210ylM.LIZIZ, c1874210ylM.LIZJ, rect10.right - rect10.left, rect10.bottom - rect10.top);
                    } else {
                        c1874360ylb.LIZIZ = new Rect(0, 0, (int) f, (int) f2);
                        new Rect(0, 0, (int) c1874210ylM.LIZIZ, (int) c1874210ylM.LIZJ);
                        c1874360ylb.LIZ = LIZ(c1874210ylM.LJFF, c1874210ylM.LIZIZ, c1874210ylM.LIZJ, f, f2);
                    }
                    if (this.LJ) {
                        c1874360ylb.LIZ = 1;
                    }
                    return c1874360ylb;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static int LIZ(Point point, float f, float f2, float f3, float f4) {
        if (f4 != 0.0f && f3 != 0.0f) {
            float fMin = Math.min(Math.min(f / f3, f2 / f4), Math.min(point.x / f3, point.y / f4));
            int i = (int) (f3 * fMin);
            int i2 = (int) (fMin * f4);
            if (i != 0 && i2 != 0) {
                float f5 = i2;
                int i3 = 1;
                if (f4 > f5 || f3 > i) {
                    int iRound = Math.round(f4 / f5);
                    int iRound2 = Math.round(f3 / i);
                    if (iRound >= iRound2) {
                        iRound = iRound2;
                    }
                    while (true) {
                        int i4 = i3 * 2;
                        if (i4 > iRound) {
                            break;
                        }
                        i3 = i4;
                    }
                }
                return i3;
            }
            return 32;
        }
        return 32;
    }
}
