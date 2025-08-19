package X;

import com.bytedance.ug.sdk.luckydog.api.task.pendant.CounterPendantState;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterPendantHideFrom;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;

/* renamed from: X.14yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20484114yq {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;
    public static final /* synthetic */ int[] LJ;
    public static final /* synthetic */ int[] LJFF;

    static {
        int[] iArr = new int[LuckyCounterPendantHideFrom.values().length];
        LIZ = iArr;
        iArr[LuckyCounterPendantHideFrom.QUIT_SCENE.ordinal()] = 1;
        int[] iArr2 = new int[LuckyCounterTimerStatus.values().length];
        LIZIZ = iArr2;
        iArr2[LuckyCounterTimerStatus.TIMER_DONE.ordinal()] = 1;
        iArr2[LuckyCounterTimerStatus.TIMER_SUPPLEMENT.ordinal()] = 2;
        int[] iArr3 = new int[LuckyCounterTaskStatus.values().length];
        LIZJ = iArr3;
        iArr3[LuckyCounterTaskStatus.TASK_STATUS_EXPIRED.ordinal()] = 1;
        iArr3[LuckyCounterTaskStatus.TASK_STATUS_FAILED.ordinal()] = 2;
        iArr3[LuckyCounterTaskStatus.TASK_STATUS_COMPLETE.ordinal()] = 3;
        iArr3[LuckyCounterTaskStatus.TASK_STATUS_ACK_FAILED.ordinal()] = 4;
        int[] iArr4 = new int[CounterPendantState.values().length];
        LIZLLL = iArr4;
        iArr4[CounterPendantState.UNKNOW.ordinal()] = 1;
        iArr4[CounterPendantState.PENDANT_STATE_DESTROYED.ordinal()] = 2;
        iArr4[CounterPendantState.PENDANT_STATE_GUIDE.ordinal()] = 3;
        CounterPendantState counterPendantState = CounterPendantState.PENDANT_STATE_NEED_LOGIN;
        iArr4[counterPendantState.ordinal()] = 4;
        CounterPendantState counterPendantState2 = CounterPendantState.PENDANT_STATE_FINISH_UNFOLD;
        iArr4[counterPendantState2.ordinal()] = 5;
        CounterPendantState counterPendantState3 = CounterPendantState.PENDANT_STATE_FINISH_FOLD;
        iArr4[counterPendantState3.ordinal()] = 6;
        CounterPendantState counterPendantState4 = CounterPendantState.PENDANT_STATE_TIMING_UNFOLD;
        iArr4[counterPendantState4.ordinal()] = 7;
        CounterPendantState counterPendantState5 = CounterPendantState.PENDANT_STATE_TIMING_FOLD;
        iArr4[counterPendantState5.ordinal()] = 8;
        CounterPendantState counterPendantState6 = CounterPendantState.PENDANT_STATE_COUNTING_FOLD;
        iArr4[counterPendantState6.ordinal()] = 9;
        CounterPendantState counterPendantState7 = CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD;
        iArr4[counterPendantState7.ordinal()] = 10;
        int[] iArr5 = new int[CounterPendantState.values().length];
        LJ = iArr5;
        iArr5[counterPendantState7.ordinal()] = 1;
        iArr5[counterPendantState4.ordinal()] = 2;
        int[] iArr6 = new int[CounterPendantState.values().length];
        LJFF = iArr6;
        iArr6[counterPendantState.ordinal()] = 1;
        iArr6[counterPendantState5.ordinal()] = 2;
        iArr6[counterPendantState6.ordinal()] = 3;
        iArr6[counterPendantState2.ordinal()] = 4;
        iArr6[counterPendantState3.ordinal()] = 5;
    }
}
