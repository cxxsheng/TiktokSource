package X;

import com.bytedance.ies.xbridge.XReadableType;

/* renamed from: X.0Ke4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C526490Ke4 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[XReadableType.values().length];
        LIZ = iArr;
        XReadableType xReadableType = XReadableType.String;
        iArr[xReadableType.ordinal()] = 1;
        XReadableType xReadableType2 = XReadableType.Int;
        iArr[xReadableType2.ordinal()] = 2;
        XReadableType xReadableType3 = XReadableType.Number;
        iArr[xReadableType3.ordinal()] = 3;
        iArr[XReadableType.Boolean.ordinal()] = 4;
        iArr[XReadableType.Null.ordinal()] = 5;
        int[] iArr2 = new int[XReadableType.values().length];
        LIZIZ = iArr2;
        iArr2[xReadableType2.ordinal()] = 1;
        iArr2[xReadableType3.ordinal()] = 2;
        iArr2[xReadableType.ordinal()] = 3;
        int[] iArr3 = new int[XReadableType.values().length];
        LIZJ = iArr3;
        iArr3[xReadableType2.ordinal()] = 1;
        iArr3[xReadableType3.ordinal()] = 2;
        iArr3[xReadableType.ordinal()] = 3;
    }
}
