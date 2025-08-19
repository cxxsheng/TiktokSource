package X;

import com.bytedance.squirtle.security.jump.api.JudgeType;

/* renamed from: X.0iB2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1236650iB2 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[JudgeType.values().length];
        LIZ = iArr;
        iArr[JudgeType.TYPE_PROBE_CHECK.ordinal()] = 1;
        iArr[JudgeType.TYPE_PRECISION_CHECK.ordinal()] = 2;
        JudgeType judgeType = JudgeType.TYPE_SECLINK_CHECK;
        iArr[judgeType.ordinal()] = 3;
        iArr[JudgeType.TYPE_WHITE_CHECK.ordinal()] = 4;
        iArr[JudgeType.TYPE_UNCAUGHT_CHECK.ordinal()] = 5;
        iArr[JudgeType.TYPE_RULER_CHECK.ordinal()] = 6;
        int[] iArr2 = new int[JudgeType.values().length];
        LIZIZ = iArr2;
        iArr2[judgeType.ordinal()] = 1;
    }
}
