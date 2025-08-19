package X;

import com.bytedance.pia.core.api.resource.LoadFrom;

/* renamed from: X.0q0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1537860q0r {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LoadFrom.values().length];
        LIZ = iArr;
        LoadFrom loadFrom = LoadFrom.Online;
        iArr[loadFrom.ordinal()] = 1;
        LoadFrom loadFrom2 = LoadFrom.Offline;
        iArr[loadFrom2.ordinal()] = 2;
        LoadFrom loadFrom3 = LoadFrom.Auto;
        iArr[loadFrom3.ordinal()] = 3;
        int[] iArr2 = new int[LoadFrom.values().length];
        LIZIZ = iArr2;
        iArr2[loadFrom2.ordinal()] = 1;
        iArr2[loadFrom.ordinal()] = 2;
        iArr2[loadFrom3.ordinal()] = 3;
    }
}
