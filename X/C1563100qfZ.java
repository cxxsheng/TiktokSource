package X;

import com.bytedance.lynx.hybrid.resource.config.LoaderType;

/* renamed from: X.0qfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1563100qfZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoaderType.values().length];
        LIZ = iArr;
        LoaderType loaderType = LoaderType.GECKO;
        iArr[loaderType.ordinal()] = 1;
        LoaderType loaderType2 = LoaderType.BUILTIN;
        iArr[loaderType2.ordinal()] = 2;
        LoaderType loaderType3 = LoaderType.CDN;
        iArr[loaderType3.ordinal()] = 3;
        LoaderType.values();
        loaderType.ordinal();
        loaderType2.ordinal();
        loaderType3.ordinal();
    }
}
