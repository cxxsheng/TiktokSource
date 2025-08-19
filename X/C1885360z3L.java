package X;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;

/* renamed from: X.0z3L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885360z3L extends AbstractC1887630z70 {
    @Override // X.AbstractC1887630z70
    public final boolean isEnableAnimatedOOMOpt() {
        return true;
    }

    @Override // X.AbstractC1887630z70
    public final boolean isEnablePostProcessorOOMOpt() {
        return true;
    }

    @Override // X.AbstractC1887630z70
    public final void optMemoryWhenAnimatedOOM() {
        Fresco.getImagePipeline().clearBitmapMemoryCaches(ImagePipeline.CLEAR_ANIM_BITMAP_MEM | ImagePipeline.CLEAR_BIG_BITMAP_MEM | ImagePipeline.CLEAR_BITMAP_MEM);
    }

    @Override // X.AbstractC1887630z70
    public final void optMemoryWhenOOM() {
        Fresco.getImagePipeline().clearBitmapMemoryCaches(ImagePipeline.CLEAR_ANIM_BITMAP_MEM | ImagePipeline.CLEAR_BIG_BITMAP_MEM | ImagePipeline.CLEAR_BITMAP_MEM);
    }

    @Override // X.AbstractC1887630z70
    public final void optMemoryWhenPostProcessorOOM() {
        Fresco.getImagePipeline().clearBitmapMemoryCaches(ImagePipeline.CLEAR_ANIM_BITMAP_MEM | ImagePipeline.CLEAR_BIG_BITMAP_MEM | ImagePipeline.CLEAR_BITMAP_MEM);
    }
}
