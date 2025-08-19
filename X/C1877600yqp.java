package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.gl.fresco.IAnimationDecoder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877600yqp implements IAnimationDecoder {
    public final TransmitHandler LIZ;

    public C1877600yqp() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FrescoWebPDecoder_<init>_mHandler");
        this.LIZ = transmitHandler;
    }

    @Override // com.bytedance.android.live.core.gl.fresco.IAnimationDecoder
    public final void decode(final Uri uri, final Function4<? super Uri, ? super Bitmap, ? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(uri), "animatedImage").subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0QI8
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) throws Throwable {
                CloseableReference<CloseableImage> result;
                CloseableImage closeableImage;
                AnimatedImage image;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (dataSource.hasResult() && (result = dataSource.getResult()) != null && (closeableImage = result.get()) != null) {
                    C1877600yqp c1877600yqp = this.LIZ;
                    Function4<Uri, Bitmap, Integer, Integer, Unit> function4 = callback;
                    Uri uri2 = uri;
                    Throwable th = null;
                    try {
                        if ((closeableImage instanceof CloseableAnimatedImage) && (image = ((CloseableAnimatedImage) closeableImage).getImage()) != null) {
                            int frameCount = image.getFrameCount();
                            for (int i = 0; i < frameCount; i++) {
                                c1877600yqp.LIZ((CloseableAnimatedImage) closeableImage, function4, uri2, frameCount, i);
                            }
                        }
                        CloseableKt.closeFinally(closeableImage, null);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.a.l.co.gl.fre.FrescoWebPDecoder$decodeWebPImage$1", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th2;
                            CloseableKt.closeFinally(closeableImage, th);
                            throw th;
                        }
                    }
                }
            }
        }, TTExecutors.getCPUThreadPool());
    }

    public final void LIZ(CloseableAnimatedImage closeableAnimatedImage, final Function4<? super Uri, ? super Bitmap, ? super Integer, ? super Integer, Unit> function4, final Uri uri, final int i, final int i2) {
        if (closeableAnimatedImage.getImageResult() == null) {
            return;
        }
        C1889890zAe c1889890zAe = new C1889890zAe(new C1877610yqq(), new C1889860zAb(new C1890190zB8(), closeableAnimatedImage.getImageResult(), new Rect(0, 0, closeableAnimatedImage.getWidth(), closeableAnimatedImage.getHeight())));
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(closeableAnimatedImage.getWidth(), closeableAnimatedImage.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        c1889890zAe.LIZ(i2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        this.LIZ.post(new Runnable() { // from class: X.023g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function4.invoke(uri, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(i), Integer.valueOf(i2));
            }
        });
    }
}
