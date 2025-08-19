package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471530IUi {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471530IUi) {
            return CheckNpe.checkEqual(((C471530IUi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TMDataCollector$SelectResult:%s,%s", LIZ());
    }

    public C471530IUi(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
