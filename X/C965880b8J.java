package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965880b8J {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C965880b8J) {
            return CheckNpe.checkEqual(((C965880b8J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HalfDialogFixedEvent:%s,%s", LIZ());
    }

    public C965880b8J(String openSessionId, boolean z) {
        Intrinsics.checkNotNullParameter(openSessionId, "openSessionId");
        this.LIZ = openSessionId;
        this.LIZIZ = z;
    }
}
