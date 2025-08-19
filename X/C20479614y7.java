package X;

import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;

/* renamed from: X.14y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20479614y7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LuckyTimerStatus.values().length];
        LIZ = iArr;
        iArr[LuckyTimerStatus.TASK_TIMER_REPORT_FAILED.ordinal()] = 1;
        iArr[LuckyTimerStatus.TASK_TIMER_EXPIRE.ordinal()] = 2;
        iArr[LuckyTimerStatus.TASK_TIMER_FAILED.ordinal()] = 3;
        iArr[LuckyTimerStatus.TASK_TIME_END.ordinal()] = 4;
    }
}
