package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZUV, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUV {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;

    public C0ZUV(String resultSdkKey, String pickStrategy, String shotStrategyId, int i) {
        shotStrategyId = (i & 4) != 0 ? "" : shotStrategyId;
        String name = (i & 8) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(resultSdkKey, "resultSdkKey");
        Intrinsics.checkNotNullParameter(pickStrategy, "pickStrategy");
        Intrinsics.checkNotNullParameter(shotStrategyId, "shotStrategyId");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = resultSdkKey;
        this.LIZIZ = pickStrategy;
        this.LIZJ = shotStrategyId;
        this.LIZLLL = name;
    }
}
