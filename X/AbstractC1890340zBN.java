package X;

import com.facebook.imagepipeline.animated.base.AnimatedImage;

/* renamed from: X.0zBN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1890340zBN implements AnimatedImage {
    public int mDecodeStatus;

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
    public AnimatedImage cloneOrNull() {
        return null;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
    public int getDecodeStatus() {
        return this.mDecodeStatus;
    }

    public void setDecodeStatus(int i) {
        this.mDecodeStatus = i;
    }
}
