package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772590UCg {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C772590UCg) {
            return CheckNpe.checkEqual(((C772590UCg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateApi$ShowPanelParams:%s,%s", LIZ());
    }

    public C772590UCg(String enterMethod, long j) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterMethod;
        this.LIZIZ = j;
    }
}
