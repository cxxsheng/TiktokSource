package X;

import com.bytedance.oscar.common.view.panel.RecordStatusEnum;

/* renamed from: X.0WG2, reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class C0WG2 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[RecordStatusEnum.values().length];
        LIZ = iArr;
        RecordStatusEnum recordStatusEnum = RecordStatusEnum.RECORDING;
        iArr[recordStatusEnum.ordinal()] = 1;
        RecordStatusEnum recordStatusEnum2 = RecordStatusEnum.RECORDING_NOT_START;
        iArr[recordStatusEnum2.ordinal()] = 2;
        RecordStatusEnum recordStatusEnum3 = RecordStatusEnum.REPLAYING;
        iArr[recordStatusEnum3.ordinal()] = 3;
        int[] iArr2 = new int[RecordStatusEnum.values().length];
        LIZIZ = iArr2;
        iArr2[recordStatusEnum2.ordinal()] = 1;
        iArr2[recordStatusEnum.ordinal()] = 2;
        iArr2[recordStatusEnum3.ordinal()] = 3;
    }
}
