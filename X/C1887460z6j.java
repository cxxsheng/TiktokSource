package X;

import android.util.Pair;
import com.facebook.cache.common.CacheKey;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.ProducerContext;

/* renamed from: X.0z6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1887460z6j extends AbstractC1888420z8H<Pair<CacheKey, String>, EncodedImage> {
    public final CacheKeyFactory LIZIZ;

    @Override // X.AbstractC1888420z8H
    public EncodedImage cloneOrNull(EncodedImage encodedImage) {
        return EncodedImage.cloneOrNull(encodedImage);
    }

    @Override // X.AbstractC1888420z8H
    public ImageFormat getImageFormat(EncodedImage encodedImage) {
        if (encodedImage != null) {
            return encodedImage.getImageFormat();
        }
        return null;
    }

    @Override // X.AbstractC1888420z8H
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public Pair<CacheKey, String> LIZIZ(ProducerContext producerContext) {
        String strValueOf;
        CacheKey encodedCacheKey = this.LIZIZ.getEncodedCacheKey(producerContext.getImageRequest(), producerContext.getCallerContext());
        if (!producerContext.getImageRequest().isMultiplexerEnabled()) {
            strValueOf = producerContext.getId();
        } else {
            strValueOf = String.valueOf(producerContext.getLowestPermittedRequestLevel().getValue());
        }
        return Pair.create(encodedCacheKey, strValueOf);
    }

    public C1887460z6j(CacheKeyFactory cacheKeyFactory, InterfaceC1887230z6M interfaceC1887230z6M) {
        super(interfaceC1887230z6M);
        this.LIZIZ = cacheKeyFactory;
    }
}
