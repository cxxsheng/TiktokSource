package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BKW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BKW) {
            return CheckNpe.checkEqual(((C1BKW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabMobParams:%s,%s,%s,%s", LIZ());
    }

    public C1BKW() {
        this("", "", "", false);
    }

    public C1BKW(String enterFrom, String enterMethod, String parentTabId, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = parentTabId;
        this.LIZLLL = z;
    }
}
