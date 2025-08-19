package X;

import com.ss.ugc.android.davinciresource.jni.CacheType;

/* renamed from: X.1Fbh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final /* synthetic */ class C2314341Fbh {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;
    public static final /* synthetic */ int[] LJ;
    public static final /* synthetic */ int[] LJFF;
    public static final /* synthetic */ int[] LJI;

    static {
        int[] iArr = new int[CacheType.values().length];
        LIZ = iArr;
        CacheType cacheType = CacheType.Effect;
        iArr[cacheType.ordinal()] = 1;
        CacheType cacheType2 = CacheType.Algorithm;
        iArr[cacheType2.ordinal()] = 2;
        CacheType cacheType3 = CacheType.CommonResource;
        iArr[cacheType3.ordinal()] = 3;
        int[] iArr2 = new int[CacheType.values().length];
        LIZIZ = iArr2;
        iArr2[cacheType2.ordinal()] = 1;
        iArr2[cacheType.ordinal()] = 2;
        CacheType cacheType4 = CacheType.Zip;
        iArr2[cacheType4.ordinal()] = 3;
        iArr2[cacheType3.ordinal()] = 4;
        int[] iArr3 = new int[CacheType.values().length];
        LIZJ = iArr3;
        iArr3[cacheType4.ordinal()] = 1;
        iArr3[cacheType.ordinal()] = 2;
        iArr3[cacheType2.ordinal()] = 3;
        iArr3[cacheType3.ordinal()] = 4;
        int[] iArr4 = new int[CacheType.values().length];
        LIZLLL = iArr4;
        iArr4[CacheType.Unknown.ordinal()] = 1;
        iArr4[cacheType.ordinal()] = 2;
        iArr4[cacheType2.ordinal()] = 3;
        iArr4[CacheType.Music.ordinal()] = 4;
        iArr4[CacheType.Artist.ordinal()] = 5;
        iArr4[CacheType.Media.ordinal()] = 6;
        iArr4[cacheType4.ordinal()] = 7;
        iArr4[cacheType3.ordinal()] = 8;
        int[] iArr5 = new int[CacheType.values().length];
        LJ = iArr5;
        iArr5[cacheType.ordinal()] = 1;
        iArr5[cacheType2.ordinal()] = 2;
        iArr5[cacheType4.ordinal()] = 3;
        iArr5[cacheType3.ordinal()] = 4;
        int[] iArr6 = new int[CacheType.values().length];
        LJFF = iArr6;
        iArr6[cacheType.ordinal()] = 1;
        iArr6[cacheType2.ordinal()] = 2;
        iArr6[cacheType4.ordinal()] = 3;
        iArr6[cacheType3.ordinal()] = 4;
        int[] iArr7 = new int[CacheType.values().length];
        LJI = iArr7;
        iArr7[cacheType.ordinal()] = 1;
        iArr7[cacheType2.ordinal()] = 2;
        iArr7[cacheType4.ordinal()] = 3;
        iArr7[cacheType3.ordinal()] = 4;
    }
}
