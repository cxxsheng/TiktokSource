package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2054507uW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final long LJFF;

    public C2054507uW() {
        this(0L, null, null, null, null, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2054507uW) {
            return CheckNpe.checkEqual(((C2054507uW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QInsightRecord:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2054507uW(long j, String uiManager, String uiModule, String type, String message, int i) {
        uiManager = (i & 1) != 0 ? "" : uiManager;
        uiModule = (i & 2) != 0 ? "" : uiModule;
        type = (i & 4) != 0 ? "" : type;
        message = (i & 8) != 0 ? "" : message;
        j = (i & 16) != 0 ? 0L : j;
        long jCurrentTimeMillis = (i & 32) != 0 ? System.currentTimeMillis() : 0L;
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = uiManager;
        this.LIZIZ = uiModule;
        this.LIZJ = type;
        this.LIZLLL = message;
        this.LJ = j;
        this.LJFF = jCurrentTimeMillis;
    }
}
