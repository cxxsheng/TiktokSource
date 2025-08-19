package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19910112oS {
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
        if (obj instanceof C19910112oS) {
            return CheckNpe.checkEqual(((C19910112oS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionEvent:%s,%s,%s", LIZ());
    }

    public C19910112oS(String action, int i, String event) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = action;
        this.LIZIZ = i;
        this.LIZJ = event;
    }
}
