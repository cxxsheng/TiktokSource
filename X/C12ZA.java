package X;

import com.bytedance.ug.sdk.luckydog.api.task.activation.LuckyActivationState;

/* renamed from: X.12ZA, reason: invalid class name */
/* loaded from: classes35.dex */
public final /* synthetic */ class C12ZA {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LuckyActivationState.values().length];
        LIZ = iArr;
        iArr[LuckyActivationState.BEGIN.ordinal()] = 1;
        iArr[LuckyActivationState.DOWNLOADING.ordinal()] = 2;
        LuckyActivationState luckyActivationState = LuckyActivationState.DOWNLOAD_FINISH;
        iArr[luckyActivationState.ordinal()] = 3;
        LuckyActivationState luckyActivationState2 = LuckyActivationState.TASK_FINISH;
        iArr[luckyActivationState2.ordinal()] = 4;
        iArr[LuckyActivationState.REWARD_FINISH.ordinal()] = 5;
        int[] iArr2 = new int[LuckyActivationState.values().length];
        LIZIZ = iArr2;
        iArr2[luckyActivationState.ordinal()] = 1;
        iArr2[luckyActivationState2.ordinal()] = 2;
    }
}
