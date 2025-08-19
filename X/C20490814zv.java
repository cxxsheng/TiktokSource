package X;

import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;

/* renamed from: X.14zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20490814zv {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[TimerTaskPendantState.values().length];
        LIZ = iArr;
        TimerTaskPendantState timerTaskPendantState = TimerTaskPendantState.NOT_START;
        iArr[timerTaskPendantState.ordinal()] = 1;
        TimerTaskPendantState timerTaskPendantState2 = TimerTaskPendantState.COUNT_DOWN;
        iArr[timerTaskPendantState2.ordinal()] = 2;
        TimerTaskPendantState timerTaskPendantState3 = TimerTaskPendantState.PAUSE;
        iArr[timerTaskPendantState3.ordinal()] = 3;
        TimerTaskPendantState timerTaskPendantState4 = TimerTaskPendantState.FINISHED;
        iArr[timerTaskPendantState4.ordinal()] = 4;
        int[] iArr2 = new int[TimerTaskPendantState.values().length];
        LIZIZ = iArr2;
        iArr2[timerTaskPendantState.ordinal()] = 1;
        iArr2[timerTaskPendantState2.ordinal()] = 2;
        iArr2[timerTaskPendantState3.ordinal()] = 3;
        iArr2[timerTaskPendantState4.ordinal()] = 4;
        int[] iArr3 = new int[TimerTaskPendantState.values().length];
        LIZJ = iArr3;
        iArr3[timerTaskPendantState4.ordinal()] = 1;
    }
}
