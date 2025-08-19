package X;

import com.bytedance.applog.priority.original.Model$EventType;
import com.bytedance.applog.priority.original.Model$GroupFrequencyAllow;

/* renamed from: X.19mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21681919mY {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[Model$EventType.values().length];
        iArr[Model$EventType.V3.ordinal()] = 1;
        iArr[Model$EventType.V1.ordinal()] = 2;
        iArr[Model$EventType.LogData.ordinal()] = 3;
        LIZ = iArr;
        int[] iArr2 = new int[Model$GroupFrequencyAllow.values().length];
        iArr2[Model$GroupFrequencyAllow.Allow.ordinal()] = 1;
        iArr2[Model$GroupFrequencyAllow.BlockByBackoff.ordinal()] = 2;
        iArr2[Model$GroupFrequencyAllow.BlockByFrequency.ordinal()] = 3;
        LIZIZ = iArr2;
    }
}
