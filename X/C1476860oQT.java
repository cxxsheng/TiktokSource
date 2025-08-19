package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oQT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476860oQT extends C1476880oQV {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1476860oQT(String avgCpu, String avgMem, String avgStutter, String avgFps, String lowFpsRate, String maxTemperature) {
        super(0);
        Intrinsics.checkNotNullParameter(avgCpu, "avgCpu");
        Intrinsics.checkNotNullParameter(avgMem, "avgMem");
        Intrinsics.checkNotNullParameter(avgStutter, "avgStutter");
        Intrinsics.checkNotNullParameter(avgFps, "avgFps");
        Intrinsics.checkNotNullParameter(lowFpsRate, "lowFpsRate");
        Intrinsics.checkNotNullParameter(maxTemperature, "maxTemperature");
        this.LIZ = avgCpu;
        this.LIZIZ = avgMem;
        this.LIZJ = avgStutter;
        this.LIZLLL = avgFps;
        this.LJ = lowFpsRate;
        this.LJFF = maxTemperature;
    }
}
