package X;

import com.bytedance.oscar.threads.DispatchType;

/* renamed from: X.0WSU, reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class C0WSU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DispatchType.values().length];
        LIZ = iArr;
        iArr[DispatchType.MAIN.ordinal()] = 1;
        iArr[DispatchType.IDLE.ordinal()] = 2;
        iArr[DispatchType.COMPUTE.ordinal()] = 3;
        iArr[DispatchType.SINGLE.ordinal()] = 4;
        iArr[DispatchType.IO.ordinal()] = 5;
        iArr[DispatchType.IMMEDIATE.ordinal()] = 6;
    }
}
