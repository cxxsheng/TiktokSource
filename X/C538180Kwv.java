package X;

import com.bytedance.timon.permission.storage.constant.TimonMediaType;

/* renamed from: X.0Kwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C538180Kwv {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[TimonMediaType.values().length];
        LIZ = iArr;
        TimonMediaType timonMediaType = TimonMediaType.IMAGE;
        iArr[timonMediaType.ordinal()] = 1;
        TimonMediaType timonMediaType2 = TimonMediaType.VIDEO;
        iArr[timonMediaType2.ordinal()] = 2;
        TimonMediaType timonMediaType3 = TimonMediaType.AUDIO;
        iArr[timonMediaType3.ordinal()] = 3;
        int[] iArr2 = new int[TimonMediaType.values().length];
        LIZIZ = iArr2;
        iArr2[timonMediaType.ordinal()] = 1;
        iArr2[timonMediaType2.ordinal()] = 2;
        iArr2[timonMediaType3.ordinal()] = 3;
        int[] iArr3 = new int[TimonMediaType.values().length];
        LIZJ = iArr3;
        iArr3[timonMediaType.ordinal()] = 1;
        iArr3[timonMediaType2.ordinal()] = 2;
        iArr3[timonMediaType3.ordinal()] = 3;
    }
}
