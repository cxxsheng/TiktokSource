package X;

import com.bytedance.ug.sdk.luckydog.api.task.pendant.CounterPendantState;

/* renamed from: X.14yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20484214yr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CounterPendantState.values().length];
        LIZ = iArr;
        iArr[CounterPendantState.PENDANT_STATE_GUIDE.ordinal()] = 1;
        iArr[CounterPendantState.PENDANT_STATE_NEED_LOGIN.ordinal()] = 2;
        iArr[CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD.ordinal()] = 3;
        iArr[CounterPendantState.PENDANT_STATE_TIMING_UNFOLD.ordinal()] = 4;
        iArr[CounterPendantState.PENDANT_STATE_COUNTING_FOLD.ordinal()] = 5;
        iArr[CounterPendantState.PENDANT_STATE_TIMING_FOLD.ordinal()] = 6;
        iArr[CounterPendantState.PENDANT_STATE_FINISH_UNFOLD.ordinal()] = 7;
        iArr[CounterPendantState.PENDANT_STATE_FINISH_FOLD.ordinal()] = 8;
    }
}
