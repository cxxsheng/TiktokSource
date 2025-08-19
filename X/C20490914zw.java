package X;

import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskRepeatPendantState;

/* renamed from: X.14zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20490914zw {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;
    public static final /* synthetic */ int[] LJ;
    public static final /* synthetic */ int[] LJFF;

    static {
        int[] iArr = new int[TimerTaskRepeatPendantState.values().length];
        LIZ = iArr;
        TimerTaskRepeatPendantState timerTaskRepeatPendantState = TimerTaskRepeatPendantState.COUNT_DOWN;
        iArr[timerTaskRepeatPendantState.ordinal()] = 1;
        TimerTaskRepeatPendantState timerTaskRepeatPendantState2 = TimerTaskRepeatPendantState.FINISHED;
        iArr[timerTaskRepeatPendantState2.ordinal()] = 2;
        int[] iArr2 = new int[TimerTaskRepeatPendantState.values().length];
        LIZIZ = iArr2;
        iArr2[timerTaskRepeatPendantState2.ordinal()] = 1;
        TimerTaskRepeatPendantState timerTaskRepeatPendantState3 = TimerTaskRepeatPendantState.REWARD;
        iArr2[timerTaskRepeatPendantState3.ordinal()] = 2;
        iArr2[timerTaskRepeatPendantState.ordinal()] = 3;
        iArr2[TimerTaskRepeatPendantState.NOT_START.ordinal()] = 4;
        int[] iArr3 = new int[TimerTaskRepeatPendantState.values().length];
        LIZJ = iArr3;
        iArr3[timerTaskRepeatPendantState.ordinal()] = 1;
        iArr3[timerTaskRepeatPendantState3.ordinal()] = 2;
        iArr3[timerTaskRepeatPendantState2.ordinal()] = 3;
        int[] iArr4 = new int[TimerTaskRepeatPendantState.values().length];
        LIZLLL = iArr4;
        iArr4[timerTaskRepeatPendantState.ordinal()] = 1;
        iArr4[timerTaskRepeatPendantState3.ordinal()] = 2;
        iArr4[timerTaskRepeatPendantState2.ordinal()] = 3;
        int[] iArr5 = new int[TimerTaskPendantState.values().length];
        LJ = iArr5;
        TimerTaskPendantState timerTaskPendantState = TimerTaskPendantState.NOT_START;
        iArr5[timerTaskPendantState.ordinal()] = 1;
        TimerTaskPendantState timerTaskPendantState2 = TimerTaskPendantState.COUNT_DOWN;
        iArr5[timerTaskPendantState2.ordinal()] = 2;
        TimerTaskPendantState timerTaskPendantState3 = TimerTaskPendantState.PAUSE;
        iArr5[timerTaskPendantState3.ordinal()] = 3;
        TimerTaskPendantState timerTaskPendantState4 = TimerTaskPendantState.FINISHED;
        iArr5[timerTaskPendantState4.ordinal()] = 4;
        int[] iArr6 = new int[TimerTaskPendantState.values().length];
        LJFF = iArr6;
        iArr6[timerTaskPendantState.ordinal()] = 1;
        iArr6[timerTaskPendantState2.ordinal()] = 2;
        iArr6[timerTaskPendantState3.ordinal()] = 3;
        iArr6[timerTaskPendantState4.ordinal()] = 4;
    }
}
