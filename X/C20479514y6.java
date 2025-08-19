package X;

import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;

/* renamed from: X.14y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20479514y6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LuckyTimerStatus.values().length];
        LIZ = iArr;
        iArr[LuckyTimerStatus.TASK_TIME_RUNNING.ordinal()] = 1;
        iArr[LuckyTimerStatus.TASK_TIME_STOP.ordinal()] = 2;
        iArr[LuckyTimerStatus.TASK_TIME_END.ordinal()] = 3;
        iArr[LuckyTimerStatus.TASK_TIMER_EXPIRE.ordinal()] = 4;
    }
}
