package X;

import com.bytedance.lynx.hybrid.resource.model.LoaderPriority;

/* renamed from: X.0qfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1563090qfY {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LoaderPriority.values().length];
        LIZ = iArr;
        LoaderPriority loaderPriority = LoaderPriority.HIGH;
        iArr[loaderPriority.ordinal()] = 1;
        LoaderPriority loaderPriority2 = LoaderPriority.LOW;
        iArr[loaderPriority2.ordinal()] = 2;
        int[] iArr2 = new int[LoaderPriority.values().length];
        LIZIZ = iArr2;
        iArr2[loaderPriority.ordinal()] = 1;
        iArr2[loaderPriority2.ordinal()] = 2;
    }
}
