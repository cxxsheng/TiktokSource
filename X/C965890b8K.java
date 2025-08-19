package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965890b8K {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C965890b8K) {
            return CheckNpe.checkEqual(((C965890b8K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateArrowColor:%s,%s", LIZ());
    }

    public C965890b8K(String openSessionId, String color) {
        Intrinsics.checkNotNullParameter(openSessionId, "openSessionId");
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = openSessionId;
        this.LIZIZ = color;
    }
}
