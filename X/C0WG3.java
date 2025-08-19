package X;

import com.bytedance.oscar.common.view.panel.RecordStatusEnum;

/* renamed from: X.0WG3, reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class C0WG3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecordStatusEnum.values().length];
        LIZ = iArr;
        iArr[RecordStatusEnum.RECORDING.ordinal()] = 1;
        iArr[RecordStatusEnum.RECORDING_NOT_START.ordinal()] = 2;
        iArr[RecordStatusEnum.REPLAYING.ordinal()] = 3;
    }
}
