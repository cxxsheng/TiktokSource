package X;

import com.bytedance.android.bcm.impl.paramcheck.EnumTypeAdapterFactory;

/* renamed from: X.0jae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1290970jae {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[EnumTypeAdapterFactory.BasicType.values().length];
        LIZ = iArr;
        EnumTypeAdapterFactory.BasicType basicType = EnumTypeAdapterFactory.BasicType.INT;
        iArr[basicType.ordinal()] = 1;
        EnumTypeAdapterFactory.BasicType basicType2 = EnumTypeAdapterFactory.BasicType.STRING;
        iArr[basicType2.ordinal()] = 2;
        EnumTypeAdapterFactory.BasicType basicType3 = EnumTypeAdapterFactory.BasicType.LONG;
        iArr[basicType3.ordinal()] = 3;
        EnumTypeAdapterFactory.BasicType basicType4 = EnumTypeAdapterFactory.BasicType.DOUBLE;
        iArr[basicType4.ordinal()] = 4;
        EnumTypeAdapterFactory.BasicType basicType5 = EnumTypeAdapterFactory.BasicType.BOOLEAN;
        iArr[basicType5.ordinal()] = 5;
        int[] iArr2 = new int[EnumTypeAdapterFactory.BasicType.values().length];
        LIZIZ = iArr2;
        iArr2[basicType.ordinal()] = 1;
        iArr2[basicType2.ordinal()] = 2;
        iArr2[basicType3.ordinal()] = 3;
        iArr2[basicType4.ordinal()] = 4;
        iArr2[basicType5.ordinal()] = 5;
    }
}
