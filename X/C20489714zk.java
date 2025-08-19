package X;

import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantState;

/* renamed from: X.14zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20489714zk {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[PendantState.values().length];
        LIZ = iArr;
        PendantState pendantState = PendantState.NEED_LOGIN;
        iArr[pendantState.ordinal()] = 1;
        PendantState pendantState2 = PendantState.COUNT_DOWN;
        iArr[pendantState2.ordinal()] = 2;
        PendantState pendantState3 = PendantState.FINISHED;
        iArr[pendantState3.ordinal()] = 3;
        int[] iArr2 = new int[PendantState.values().length];
        LIZIZ = iArr2;
        iArr2[pendantState.ordinal()] = 1;
        iArr2[pendantState2.ordinal()] = 2;
        iArr2[pendantState3.ordinal()] = 3;
    }
}
