package X;

import com.bytedance.iesgurd.core.ReqType;

/* renamed from: X.0qaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1559910qaQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReqType.values().length];
        LIZ = iArr;
        iArr[ReqType.QUEUE.ordinal()] = 1;
        iArr[ReqType.REGISTER_LATE.ordinal()] = 2;
        iArr[ReqType.PROBE.ordinal()] = 3;
        iArr[ReqType.POLLING.ordinal()] = 4;
    }
}
