package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522690pcO {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522690pcO) {
            return CheckNpe.checkEqual(((C1522690pcO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArgusWebChromeClient$ReportConfig:%s,%s,%s", LIZ());
    }

    public C1522690pcO(String eventName, int i, String bid) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = eventName;
        this.LIZIZ = i;
        this.LIZJ = bid;
    }
}
