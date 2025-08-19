package X;

import com.bytedance.locallife.dito.data.FmpType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916040zqp {
    public final FmpType LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public C1916040zqp(FmpType type, long j, boolean z, long j2, long j3, int i) {
        z = (i & 4) != 0 ? false : z;
        j3 = (i & 16) != 0 ? 0L : j3;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = j3;
    }
}
