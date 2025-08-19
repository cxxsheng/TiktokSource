package X;

import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;

/* renamed from: X.0z2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1884760z2N {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbstractDraweeControllerBuilder.CacheLevel.values().length];
        LIZ = iArr;
        try {
            iArr[AbstractDraweeControllerBuilder.CacheLevel.FULL_FETCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[AbstractDraweeControllerBuilder.CacheLevel.DISK_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[AbstractDraweeControllerBuilder.CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
