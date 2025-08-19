package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476850oQS extends C1476880oQV {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1476850oQS(String cpu, String mem, String stutter, String fps, String temperature) {
        super(0);
        Intrinsics.checkNotNullParameter(cpu, "cpu");
        Intrinsics.checkNotNullParameter(mem, "mem");
        Intrinsics.checkNotNullParameter(stutter, "stutter");
        Intrinsics.checkNotNullParameter(fps, "fps");
        Intrinsics.checkNotNullParameter(temperature, "temperature");
        this.LIZ = cpu;
        this.LIZIZ = mem;
        this.LIZJ = stutter;
        this.LIZLLL = fps;
        this.LJ = temperature;
    }
}
