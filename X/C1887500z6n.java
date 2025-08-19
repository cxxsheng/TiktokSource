package X;

import com.facebook.imagepipeline.image.EncodedImage;

/* renamed from: X.0z6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887500z6n extends AbstractC1887910z7S<EncodedImage, EncodedImage> {
    public EncodedImage getTempEncodedImage() {
        return null;
    }

    @Override // X.AbstractC1887410z6e
    public final void onNewResultImpl(Object obj, int i) {
        if (obj != null && AbstractC1887410z6e.isLast(i)) {
            throw null;
        }
        getConsumer().onNewResult(obj, i);
    }
}
