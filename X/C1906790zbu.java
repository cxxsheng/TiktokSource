package X;

import com.bytedance.ies.ugc.aweme.dito.data.FmpType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906790zbu {
    public final FmpType LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public C1906790zbu(FmpType type, long j, boolean z, long j2, int i) {
        z = (i & 4) != 0 ? false : z;
        j2 = (i & 8) != 0 ? 0L : j2;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = j2;
    }
}
