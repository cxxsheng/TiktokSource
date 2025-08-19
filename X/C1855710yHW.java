package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855710yHW {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Map<String, String> LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1855710yHW() {
        boolean z = false;
        this(z, z, (Map) null, 15);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1855710yHW) {
            return CheckNpe.checkEqual(((C1855710yHW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IndicatorDynamicState:%s,%s,%s,%s", LIZIZ());
    }

    public C1855710yHW(boolean z, boolean z2, Map serverDataMap, boolean z3) {
        Intrinsics.checkNotNullParameter(serverDataMap, "serverDataMap");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = serverDataMap;
    }

    public /* synthetic */ C1855710yHW(boolean z, boolean z2, Map map, int i) {
        this((i & 1) != 0 ? false : z, false, (i & 8) != 0 ? new LinkedHashMap() : map, (i & 4) != 0 ? false : z2);
    }

    public static C1855710yHW LIZ(C1855710yHW c1855710yHW, boolean z, boolean z2, boolean z3, Map serverDataMap, int i) {
        if ((i & 1) != 0) {
            z = c1855710yHW.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1855710yHW.LIZIZ;
        }
        if ((i & 4) != 0) {
            z3 = c1855710yHW.LIZJ;
        }
        if ((i & 8) != 0) {
            serverDataMap = c1855710yHW.LIZLLL;
        }
        Intrinsics.checkNotNullParameter(serverDataMap, "serverDataMap");
        return new C1855710yHW(z, z2, serverDataMap, z3);
    }
}
