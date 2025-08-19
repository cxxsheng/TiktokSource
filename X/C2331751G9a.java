package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.map.api.exception.BDMapException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1G9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331751G9a {
    public static void LIZIZ(final C2331801G9f c2331801G9f, final InterfaceC2220211BoG interfaceC2220211BoG) {
        ImageRequest imageRequestFromUri;
        if (c2331801G9f == null) {
            interfaceC2220211BoG.LIZ(new BDMapException("2", "option is null"));
            return;
        }
        if (!TextUtils.isEmpty(c2331801G9f.LIZ) && c2331801G9f.LIZIZ != 0 && c2331801G9f.LIZJ != 0) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c2331801G9f.LIZ));
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(c2331801G9f.LIZIZ, c2331801G9f.LIZJ));
            imageRequestFromUri = imageRequestBuilderNewBuilderWithSource.build();
        } else {
            imageRequestFromUri = ImageRequest.fromUri(c2331801G9f.LIZ);
        }
        Fresco.getImagePipeline().fetchDecodedImage(imageRequestFromUri, null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.1G9b
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                interfaceC2220211BoG.LIZ(new BDMapException("4", "load image fail"));
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                C2331801G9f c2331801G9f2 = c2331801G9f;
                int i = c2331801G9f2.LIZIZ;
                int i2 = c2331801G9f2.LIZJ;
                if (bitmap == null) {
                    bitmap = null;
                } else if (i != 0 && i2 != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postScale((i * 1.0f) / bitmap.getWidth(), (i2 * 1.0f) / bitmap.getHeight(), 0.0f, 0.0f);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(bitmap, matrix, new Paint());
                    bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                interfaceC2220211BoG.onSuccess(bitmap);
            }
        }, UiThreadImmediateExecutorService.getInstance());
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.1BoF] */
    public static void LIZ(List<C2331801G9f> list, final InterfaceC2220211BoG interfaceC2220211BoG) throws InterruptedException {
        if (list != null && list.size() != 0) {
            final ?? r5 = new InterfaceC2220211BoG() { // from class: X.1BoF
                @Override // X.InterfaceC2220211BoG
                public final void onSuccess(Bitmap bitmap) {
                }

                @Override // X.InterfaceC2220211BoG
                public final void LIZ(BDMapException bDMapException) {
                    interfaceC2220211BoG.LIZ(bDMapException);
                }

                public final void LIZIZ(List<Bitmap> list2) {
                    Bitmap bitmap;
                    ArrayList arrayList = (ArrayList) list2;
                    if (arrayList.size() == 1) {
                        bitmap = (Bitmap) arrayList.get(0);
                    } else {
                        bitmap = (Bitmap) arrayList.get(0);
                        for (int i = 1; i < arrayList.size(); i++) {
                            Bitmap bitmap2 = (Bitmap) arrayList.get(i);
                            if (bitmap != null && !bitmap.isRecycled()) {
                                if (bitmap2 != null && !bitmap2.isRecycled()) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    int width2 = bitmap2.getWidth();
                                    int height2 = bitmap2.getHeight();
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(Math.max(width, width2), Math.max(height, height2), Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    canvas.drawBitmap(bitmap, (r7 - width) / 2.0f, (r6 - height) / 2.0f, (Paint) null);
                                    canvas.drawBitmap(bitmap2, (r7 - width2) / 2.0f, (r6 - height2) / 2.0f, (Paint) null);
                                    bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                }
                            } else {
                                bitmap = bitmap2;
                            }
                        }
                    }
                    interfaceC2220211BoG.onSuccess(bitmap);
                }
            };
            final ArrayList arrayList = new ArrayList();
            final CountDownLatch countDownLatch = new CountDownLatch(list.size());
            for (C2331801G9f c2331801G9f : list) {
                final int i = c2331801G9f.LIZLLL;
                LIZIZ(c2331801G9f, new AbstractC2331791G9e(i) { // from class: X.1G9c
                    @Override // X.InterfaceC2220211BoG
                    public final void LIZ(BDMapException bDMapException) {
                        r5.LIZ(bDMapException);
                    }

                    @Override // X.InterfaceC2220211BoG
                    public final void onSuccess(Bitmap bitmap) {
                        arrayList.add(new C2331781G9d(bitmap, this.LIZ));
                        countDownLatch.countDown();
                    }
                });
            }
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.map.api.ima.MapImageLoader", "loadBitmaps", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (countDownLatch.getCount() == 0) {
                Collections.sort(arrayList);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C2331781G9d) it.next()).a);
                }
                r5.LIZIZ(arrayList2);
                return;
            }
            return;
        }
        interfaceC2220211BoG.LIZ(new BDMapException("2", "option is null"));
    }
}
