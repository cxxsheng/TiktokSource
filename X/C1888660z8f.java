package X;

import android.content.ContentResolver;
import android.media.ExifInterface;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.0z8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888660z8f implements InterfaceC1887850z7M<EncodedImage> {
    public final Executor LIZ;
    public final ContentResolver LIZIZ;
    public final InterfaceC1888230z7y mPooledByteBufferFactory;

    @Override // X.InterfaceC1887850z7M
    public boolean canProvideImageForSize(ResizeOptions resizeOptions) {
        return C1887840z7L.isImageBigEnough(512, 512, resizeOptions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0z8J, java.lang.Runnable] */
    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        final ProducerListener listener = producerContext.getListener();
        final String id = producerContext.getId();
        final ImageRequest imageRequest = producerContext.getImageRequest();
        final ?? r1 = new AbstractC1888120z7n<EncodedImage>(consumer, listener, id) { // from class: X.0z8J
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1238520iE3
            public final Object LIZIZ() throws Throwable {
                String realPathFromUri = UriUtil.getRealPathFromUri(this.g.LIZIZ, imageRequest.getSourceUri());
                if (realPathFromUri != null) {
                    try {
                        File file = new File(realPathFromUri);
                        if (file.exists() && file.canRead()) {
                            ExifInterface exifInterface = new ExifInterface(realPathFromUri);
                            if (exifInterface.hasThumbnail()) {
                                return this.g.buildEncodedImage(this.g.mPooledByteBufferFactory.newByteBuffer(exifInterface.getThumbnail()), exifInterface);
                            }
                        }
                    } catch (IOException unused) {
                    } catch (StackOverflowError unused2) {
                        FLog.e((Class<?>) C1888660z8f.class, "StackOverflowError in ExifInterface constructor");
                    }
                }
                return null;
            }

            @Override // X.AbstractRunnableC1238520iE3
            public final void LIZ(Object obj) {
                EncodedImage.closeSafely((EncodedImage) obj);
            }

            @Override // X.AbstractC1888120z7n
            public final Map LJI(EncodedImage encodedImage) {
                boolean z;
                if (encodedImage != null) {
                    z = true;
                } else {
                    z = false;
                }
                return ImmutableMap.of("createdThumbnail", Boolean.toString(z));
            }
        };
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z7x
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                r1.cancel();
            }
        });
        this.LIZ.execute(r1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.imagepipeline.image.EncodedImage buildEncodedImage(com.facebook.common.memory.PooledByteBuffer r14, android.media.ExifInterface r15) {
        /*
            r13 = this;
            com.facebook.common.memory.PooledByteBufferInputStream r1 = new com.facebook.common.memory.PooledByteBufferInputStream
            r1.<init>(r14)
            com.facebook.common.internal.Preconditions.checkNotNull(r1)
            androidx.core.util.Pools$SynchronizedPool<java.nio.ByteBuffer> r7 = com.facebook.imageutils.BitmapUtil.LIZ
            java.lang.Object r5 = r7.acquire()
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            if (r5 != 0) goto L18
            r0 = 16384(0x4000, float:2.2959E-41)
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r0)
        L18:
            android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
            r4.<init>()
            r6 = 1
            r4.inJustDecodeBounds = r6
            byte[] r0 = r5.array()     // Catch: java.lang.Throwable -> Lcd
            r4.inTempStorage = r0     // Catch: java.lang.Throwable -> Lcd
            r3 = 0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r1, r3, r4)     // Catch: java.lang.Throwable -> Lcd
            int r0 = r4.outWidth     // Catch: java.lang.Throwable -> Lcd
            r2 = -1
            if (r0 == r2) goto L44
            int r0 = r4.outHeight     // Catch: java.lang.Throwable -> Lcd
            if (r0 == r2) goto L44
            android.util.Pair r3 = new android.util.Pair     // Catch: java.lang.Throwable -> Lcd
            int r0 = r4.outWidth     // Catch: java.lang.Throwable -> Lcd
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lcd
            int r0 = r4.outHeight     // Catch: java.lang.Throwable -> Lcd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lcd
            r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lcd
        L44:
            r7.release(r5)
            r5 = 100020(0x186b4, float:1.40158E-40)
            r9 = r15
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            java.lang.String r4 = "Orientation"
            if (r0 != 0) goto Lac
            java.lang.Object[] r10 = new java.lang.Object[r6]
            r1 = 0
            r10[r1] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto Lac
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)Ljava/lang/String;"
            r12.<init>(r1, r0)
            r0 = -2110721090(0xffffffff8230f3be, float:-1.3000388E-37)
            r12.setHashTokenValue(r0)
            r12.psm = r1
            r6 = 100020(0x186b4, float:1.40158E-40)
            java.lang.String r7 = "android/media/ExifInterface"
            java.lang.String r8 = "getAttribute"
            java.lang.String r11 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.String r0 = (java.lang.String) r0
        L8b:
            int r0 = java.lang.Integer.parseInt(r0)
            int r5 = X.C1780600wKN.LIZ(r0)
            if (r3 == 0) goto Laa
            java.lang.Object r0 = r3.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r4 = r0.intValue()
            java.lang.Object r0 = r3.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
        La5:
            com.facebook.common.references.CloseableReference r3 = com.facebook.common.references.CloseableReference.of(r14)
            goto Lb1
        Laa:
            r4 = -1
            goto La5
        Lac:
            java.lang.String r0 = r9.getAttribute(r4)
            goto L8b
        Lb1:
            com.facebook.imagepipeline.image.EncodedImage r1 = new com.facebook.imagepipeline.image.EncodedImage     // Catch: java.lang.Throwable -> Lc8
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Lc8
            com.facebook.common.references.CloseableReference.closeSafely(r3)
            com.facebook.imageformat.ImageFormat r0 = com.facebook.imageformat.DefaultImageFormats.JPEG
            r1.setImageFormat(r0)
            r1.setRotationAngle(r5)
            r1.setWidth(r4)
            r1.setHeight(r2)
            return r1
        Lc8:
            r0 = move-exception
            com.facebook.common.references.CloseableReference.closeSafely(r3)
            throw r0
        Lcd:
            r1 = move-exception
            androidx.core.util.Pools$SynchronizedPool<java.nio.ByteBuffer> r0 = com.facebook.imageutils.BitmapUtil.LIZ
            r0.release(r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1888660z8f.buildEncodedImage(com.facebook.common.memory.PooledByteBuffer, android.media.ExifInterface):com.facebook.imagepipeline.image.EncodedImage");
    }

    public C1888660z8f(Executor executor, InterfaceC1888230z7y interfaceC1888230z7y, ContentResolver contentResolver) {
        this.LIZ = executor;
        this.mPooledByteBufferFactory = interfaceC1888230z7y;
        this.LIZIZ = contentResolver;
    }
}
