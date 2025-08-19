package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: X.0z81, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888260z81 implements InterfaceC1887230z6M<EncodedImage> {
    public final InterfaceC1887230z6M<EncodedImage> LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1888400z8F LIZJ;
    public final BufferedDiskCache LIZLLL;
    public final BufferedDiskCache LJ;
    public final HashMap<String, BufferedDiskCache> LJFF;
    public final CacheKeyFactory LJI;
    public final Executor mExecutor;
    public final InterfaceC1888230z7y mPooledByteBufferFactory;

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        this.LIZ.produceResults(new C1888240z7z(this, consumer, producerContext, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI), producerContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.common.util.TriState shouldTransform(com.facebook.imagepipeline.request.ImageRequest r4, com.facebook.imagepipeline.image.EncodedImage r5, X.InterfaceC1888340z89 r6) {
        /*
            if (r5 == 0) goto L5d
            com.facebook.imageformat.ImageFormat r1 = r5.getImageFormat()
            com.facebook.imageformat.ImageFormat r0 = com.facebook.imageformat.ImageFormat.UNKNOWN
            if (r1 == r0) goto L5d
            com.facebook.imageformat.ImageFormat r0 = r5.getImageFormat()
            boolean r0 = r6.canTranscode(r0)
            if (r0 != 0) goto L17
            com.facebook.common.util.TriState r0 = com.facebook.common.util.TriState.NO
            return r0
        L17:
            com.facebook.imagepipeline.common.RotationOptions r3 = r4.getRotationOptions()
            boolean r0 = r3.canDeferUntilRendered()
            r2 = 1
            r1 = 0
            if (r0 != 0) goto L4d
            int r0 = X.C1888280z83.getRotationAngle(r3, r5)
            if (r0 != 0) goto L45
            boolean r0 = r3.rotationEnabled()
            if (r0 == 0) goto L4a
            boolean r0 = r3.canDeferUntilRendered()
            if (r0 != 0) goto L4a
            com.facebook.common.internal.ImmutableList<java.lang.Integer> r1 = X.C1888280z83.INVERTED_EXIF_ORIENTATIONS
            int r0 = r5.getExifOrientation()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L4d
        L45:
            com.facebook.common.util.TriState r0 = com.facebook.common.util.TriState.valueOf(r2)
            return r0
        L4a:
            r5.setExifOrientation(r1)
        L4d:
            com.facebook.imagepipeline.common.RotationOptions r1 = r4.getRotationOptions()
            com.facebook.imagepipeline.common.ResizeOptions r0 = r4.getResizeOptions()
            boolean r0 = r6.canResize(r5, r1, r0)
            if (r0 != 0) goto L45
            r2 = 0
            goto L45
        L5d:
            com.facebook.common.util.TriState r0 = com.facebook.common.util.TriState.UNSET
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1888260z81.shouldTransform(com.facebook.imagepipeline.request.ImageRequest, com.facebook.imagepipeline.image.EncodedImage, X.0z89):com.facebook.common.util.TriState");
    }

    public C1888260z81(Executor executor, InterfaceC1888230z7y interfaceC1888230z7y, InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, boolean z, InterfaceC1888400z8F interfaceC1888400z8F, BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory) {
        Preconditions.checkNotNull(executor);
        this.mExecutor = executor;
        Preconditions.checkNotNull(interfaceC1888230z7y);
        this.mPooledByteBufferFactory = interfaceC1888230z7y;
        Preconditions.checkNotNull(interfaceC1887230z6M);
        this.LIZ = interfaceC1887230z6M;
        Preconditions.checkNotNull(interfaceC1888400z8F);
        this.LIZJ = interfaceC1888400z8F;
        this.LIZIZ = z;
        this.LIZLLL = bufferedDiskCache;
        this.LJ = bufferedDiskCache2;
        this.LJFF = map;
        this.LJI = cacheKeyFactory;
    }
}
