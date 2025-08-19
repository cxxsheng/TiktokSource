package X;

import com.facebook.imagepipeline.animated.impl.AnimatedImageCompositor;

/* renamed from: X.0zBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1890290zBI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnimatedImageCompositor.FrameNeededResult.values().length];
        LIZ = iArr;
        try {
            iArr[AnimatedImageCompositor.FrameNeededResult.REQUIRED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[AnimatedImageCompositor.FrameNeededResult.NOT_REQUIRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[AnimatedImageCompositor.FrameNeededResult.ABORT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[AnimatedImageCompositor.FrameNeededResult.SKIP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
