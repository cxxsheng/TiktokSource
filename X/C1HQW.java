package X;

import com.bytedance.ies.motion.MotionSensitivity;

/* renamed from: X.1HQW, reason: invalid class name */
/* loaded from: classes48.dex */
public final /* synthetic */ class C1HQW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MotionSensitivity.values().length];
        LIZ = iArr;
        iArr[MotionSensitivity.MOST_DIFFICULT.ordinal()] = 1;
        iArr[MotionSensitivity.MEDIUM.ordinal()] = 2;
        iArr[MotionSensitivity.EASY_30.ordinal()] = 3;
        iArr[MotionSensitivity.EASY_20.ordinal()] = 4;
        iArr[MotionSensitivity.EASY_10.ordinal()] = 5;
        iArr[MotionSensitivity.MOST_EASY.ordinal()] = 6;
    }
}
