package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.animated.impl.AnimatedImageCompositor;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.BitmapCacheUtil;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889780zAT implements InterfaceC1890460zBZ {
    public static final InterfaceC1890220zBB LIZJ;
    public static final InterfaceC1890220zBB LIZLLL;
    public static final InterfaceC1890220zBB LJ;
    public final InterfaceC1890230zBC LIZ;
    public final PlatformBitmapFactory LIZIZ;

    static {
        InterfaceC1890220zBB interfaceC1890220zBB;
        InterfaceC1890220zBB interfaceC1890220zBB2;
        InterfaceC1890220zBB interfaceC1890220zBB3 = null;
        try {
            interfaceC1890220zBB = (InterfaceC1890220zBB) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.facebook.animated.gif.GifImage").newInstance();
        } catch (Throwable unused) {
            interfaceC1890220zBB = null;
        }
        LIZJ = interfaceC1890220zBB;
        try {
            interfaceC1890220zBB2 = (InterfaceC1890220zBB) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.facebook.animated.webp.WebPImage").newInstance();
        } catch (Throwable unused2) {
            interfaceC1890220zBB2 = null;
        }
        LIZLLL = interfaceC1890220zBB2;
        try {
            interfaceC1890220zBB3 = (InterfaceC1890220zBB) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.fresco.animatedheif.HeifImage").newInstance();
        } catch (Throwable unused3) {
        }
        LJ = interfaceC1890220zBB3;
    }

    public C1889780zAT(InterfaceC1890230zBC interfaceC1890230zBC, PlatformBitmapFactory platformBitmapFactory) {
        this.LIZ = interfaceC1890230zBC;
        this.LIZIZ = platformBitmapFactory;
    }

    public final List<CloseableReference<Bitmap>> LIZJ(AnimatedImage animatedImage, Bitmap.Config config) {
        InterfaceC1890100zAz interfaceC1890100zAz = this.LIZ.get(C1889790zAU.forAnimatedImage(animatedImage), null);
        final ArrayList arrayList = new ArrayList(interfaceC1890100zAz.getFrameCount());
        AnimatedImageCompositor animatedImageCompositor = new AnimatedImageCompositor(interfaceC1890100zAz, new InterfaceC1890250zBE() { // from class: X.0zAZ
            @Override // X.InterfaceC1890250zBE
            public void onIntermediateResult(int i, Bitmap bitmap) {
            }

            @Override // X.InterfaceC1890250zBE
            public CloseableReference<Bitmap> getCachedBitmap(int i, ImageFormat imageFormat, boolean z) {
                return CloseableReference.cloneOrNull((CloseableReference) arrayList.get(i));
            }
        });
        for (int i = 0; i < interfaceC1890100zAz.getFrameCount(); i++) {
            CloseableReference<Bitmap> closeableReferenceLIZ = LIZ(interfaceC1890100zAz.getWidth(), interfaceC1890100zAz.getHeight(), config);
            animatedImageCompositor.renderFrame(i, closeableReferenceLIZ.get());
            arrayList.add(closeableReferenceLIZ);
        }
        return arrayList;
    }

    public final CloseableReference<Bitmap> LIZ(int i, int i2, Bitmap.Config config) {
        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal = this.LIZIZ.createBitmapInternal(i, i2, config);
        closeableReferenceCreateBitmapInternal.get().eraseColor(0);
        closeableReferenceCreateBitmapInternal.get().setHasAlpha(true);
        return closeableReferenceCreateBitmapInternal;
    }

    public final CloseableReference<Bitmap> LIZIZ(AnimatedImage animatedImage, Bitmap.Config config, int i) {
        CloseableReference<Bitmap> closeableReferenceLIZ = LIZ(animatedImage.getWidth(), animatedImage.getHeight(), config);
        new AnimatedImageCompositor(this.LIZ.get(C1889790zAU.forAnimatedImage(animatedImage), null), new InterfaceC1890250zBE() { // from class: X.0zAg
            @Override // X.InterfaceC1890250zBE
            public CloseableReference<Bitmap> getCachedBitmap(int i2, ImageFormat imageFormat, boolean z) {
                return null;
            }

            @Override // X.InterfaceC1890250zBE
            public void onIntermediateResult(int i2, Bitmap bitmap) {
            }
        }).renderFrame(i, closeableReferenceLIZ.get());
        return closeableReferenceLIZ;
    }

    public final List<CloseableReference<Bitmap>> LIZLLL(AnimatedImage animatedImage, Bitmap.Config config, int i) {
        InterfaceC1890100zAz interfaceC1890100zAz = this.LIZ.get(C1889790zAU.forAnimatedImage(animatedImage), null);
        int frameCount = interfaceC1890100zAz.getFrameCount();
        if (i > frameCount) {
            i = frameCount;
        }
        if (interfaceC1890100zAz instanceof C1889860zAb) {
            ((C1889860zAb) interfaceC1890100zAz).setDecodeType(1);
        }
        final ArrayList arrayList = new ArrayList(i);
        AnimatedImageCompositor animatedImageCompositor = new AnimatedImageCompositor(interfaceC1890100zAz, new InterfaceC1890250zBE() { // from class: X.0zAa
            @Override // X.InterfaceC1890250zBE
            public void onIntermediateResult(int i2, Bitmap bitmap) {
            }

            @Override // X.InterfaceC1890250zBE
            public CloseableReference<Bitmap> getCachedBitmap(int i2, ImageFormat imageFormat, boolean z) {
                return CloseableReference.cloneOrNull((CloseableReference) arrayList.get(i2));
            }
        });
        for (int i2 = 0; i2 < i; i2++) {
            CloseableReference<Bitmap> closeableReferenceLIZ = LIZ(interfaceC1890100zAz.getWidth(), interfaceC1890100zAz.getHeight(), config);
            try {
                animatedImageCompositor.renderFrame(i2, closeableReferenceLIZ.get());
                arrayList.add(closeableReferenceLIZ);
            } catch (IllegalStateException e) {
                FLog.w("AnimatedImageFactoryImp", e, "preview decode failed", new Object[0]);
            }
        }
        return arrayList;
    }

    public CloseableImage decodeGif(EncodedImage encodedImage, ImageDecodeOptions imageDecodeOptions, Bitmap.Config config) {
        AnimatedImage animatedImageDecode;
        InterfaceC1890220zBB interfaceC1890220zBB = LIZJ;
        if (interfaceC1890220zBB != null) {
            CloseableReference<PooledByteBuffer> byteBufferRef = encodedImage.getByteBufferRef();
            Preconditions.checkNotNull(byteBufferRef);
            try {
                PooledByteBuffer pooledByteBuffer = byteBufferRef.get();
                if (pooledByteBuffer.getByteBuffer() != null) {
                    animatedImageDecode = interfaceC1890220zBB.decode(pooledByteBuffer.getByteBuffer());
                } else {
                    animatedImageDecode = interfaceC1890220zBB.decode(pooledByteBuffer.getNativePtr(), pooledByteBuffer.size());
                }
                return LJ(imageDecodeOptions, animatedImageDecode, encodedImage.getImageFormat());
            } finally {
                CloseableReference.closeSafely(byteBufferRef);
            }
        }
        throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
    }

    public CloseableImage decodeHeif(EncodedImage encodedImage, ImageDecodeOptions imageDecodeOptions, Bitmap.Config config) {
        AnimatedImage animatedImageDecode;
        InterfaceC1890220zBB interfaceC1890220zBB = LJ;
        if (interfaceC1890220zBB != null) {
            CloseableReference<PooledByteBuffer> byteBufferRef = encodedImage.getByteBufferRef();
            Preconditions.checkNotNull(byteBufferRef);
            try {
                PooledByteBuffer pooledByteBuffer = byteBufferRef.get();
                if (pooledByteBuffer.getByteBuffer() != null) {
                    animatedImageDecode = interfaceC1890220zBB.decode(pooledByteBuffer.getByteBuffer());
                } else {
                    animatedImageDecode = interfaceC1890220zBB.decode(pooledByteBuffer.getNativePtr(), pooledByteBuffer.size());
                }
                if (animatedImageDecode instanceof AbstractC1890340zBN) {
                    ((AbstractC1890340zBN) animatedImageDecode).setDecodeStatus(encodedImage.getDecodeStatus());
                }
                return LJ(imageDecodeOptions, animatedImageDecode, encodedImage.getImageFormat());
            } finally {
                CloseableReference.closeSafely(byteBufferRef);
            }
        }
        throw new UnsupportedOperationException("To encode animated heif please add the dependency to the animated-heif module");
    }

    public CloseableImage decodeWebP(EncodedImage encodedImage, ImageDecodeOptions imageDecodeOptions, Bitmap.Config config) {
        AnimatedImage animatedImageDecode;
        InterfaceC1890220zBB interfaceC1890220zBB = LIZLLL;
        if (interfaceC1890220zBB != null) {
            CloseableReference<PooledByteBuffer> byteBufferRef = encodedImage.getByteBufferRef();
            Preconditions.checkNotNull(byteBufferRef);
            try {
                PooledByteBuffer pooledByteBuffer = byteBufferRef.get();
                if (pooledByteBuffer.getByteBuffer() != null) {
                    animatedImageDecode = interfaceC1890220zBB.decode(pooledByteBuffer.getByteBuffer());
                } else {
                    animatedImageDecode = interfaceC1890220zBB.decode(pooledByteBuffer.getNativePtr(), pooledByteBuffer.size());
                }
                if (animatedImageDecode instanceof AbstractC1890340zBN) {
                    ((AbstractC1890340zBN) animatedImageDecode).setDecodeStatus(encodedImage.getDecodeStatus());
                }
                return LJ(imageDecodeOptions, animatedImageDecode, encodedImage.getImageFormat());
            } finally {
                CloseableReference.closeSafely(byteBufferRef);
            }
        }
        throw new UnsupportedOperationException("To encode animated webp please add the dependency to the animated-webp module");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0zAV] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable, java.util.List] */
    public final CloseableImage LJ(ImageDecodeOptions imageDecodeOptions, AnimatedImage animatedImage, ImageFormat imageFormat) throws Throwable {
        ?? width;
        int frameCount;
        List<CloseableReference<Bitmap>> list;
        CloseableReference<Bitmap> closeableReferenceCloneOrNull = null;
        try {
            if (imageDecodeOptions.useLastFrameForPreview) {
                frameCount = animatedImage.getFrameCount() - 1;
            } else {
                frameCount = 0;
            }
            width = animatedImage.getWidth() * animatedImage.getHeight() * 4;
            int frameCount2 = animatedImage.getFrameCount() * width;
            if (imageDecodeOptions.forceStaticImage || (BitmapCacheUtil.isOptAnim() && (frameCount2 > BitmapCacheUtil.getOptAnimTotalLimit() || width > BitmapCacheUtil.getOptAnimSingleLimit()))) {
                CloseableStaticBitmap closeableStaticBitmap = new CloseableStaticBitmap(LIZIZ(animatedImage, imageDecodeOptions.bitmapConfig, frameCount), ImmutableQualityInfo.FULL_QUALITY, 0);
                CloseableReference.closeSafely((CloseableReference<?>) null);
                CloseableReference.closeSafely((Iterable<? extends CloseableReference<?>>) null);
                return closeableStaticBitmap;
            }
            try {
                if (!DefaultImageFormats.isHeifFormatAnimated(imageFormat)) {
                    if (imageDecodeOptions.decodeAllFrames) {
                        List<CloseableReference<Bitmap>> listLIZJ = LIZJ(animatedImage, imageDecodeOptions.bitmapConfig);
                        ArrayList arrayList = (ArrayList) listLIZJ;
                        list = listLIZJ;
                        if (arrayList.size() > frameCount) {
                            closeableReferenceCloneOrNull = CloseableReference.cloneOrNull((CloseableReference) arrayList.get(frameCount));
                            list = listLIZJ;
                        }
                    } else {
                        int i = imageDecodeOptions.preDecodeFrameCount;
                        if (i > 0) {
                            List<CloseableReference<Bitmap>> listLIZLLL = LIZLLL(animatedImage, imageDecodeOptions.bitmapConfig, i);
                            ArrayList arrayList2 = (ArrayList) listLIZLLL;
                            list = listLIZLLL;
                            if (arrayList2.size() > frameCount) {
                                closeableReferenceCloneOrNull = CloseableReference.cloneOrNull((CloseableReference) arrayList2.get(frameCount));
                                list = listLIZLLL;
                            }
                        } else {
                            list = null;
                        }
                    }
                    width = list;
                    width = list;
                    if (imageDecodeOptions.decodePreviewFrame && closeableReferenceCloneOrNull == null) {
                        closeableReferenceCloneOrNull = LIZIZ(animatedImage, imageDecodeOptions.bitmapConfig, frameCount);
                        width = list;
                    }
                } else {
                    width = 0;
                }
                ?? NewBuilder = C1889790zAU.newBuilder(animatedImage);
                NewBuilder.setPreviewBitmap(closeableReferenceCloneOrNull);
                NewBuilder.setFrameForPreview(frameCount);
                NewBuilder.setDecodedFrames(width);
                NewBuilder.setAnimHeifIndividualCacheForCurrentRequestEnabled(imageDecodeOptions.animatedHeifIndividualCacheEnabled);
                CloseableAnimatedImage closeableAnimatedImage = new CloseableAnimatedImage(NewBuilder.build(), imageDecodeOptions, imageFormat);
                CloseableReference.closeSafely(closeableReferenceCloneOrNull);
                CloseableReference.closeSafely((Iterable<? extends CloseableReference<?>>) width);
                return closeableAnimatedImage;
            } catch (Throwable th) {
                th = th;
                CloseableReference.closeSafely(closeableReferenceCloneOrNull);
                CloseableReference.closeSafely((Iterable<? extends CloseableReference<?>>) width);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            width = 0;
        }
    }
}
