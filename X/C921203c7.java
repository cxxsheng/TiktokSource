package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03c7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C921203c7 {
    public final String LIZ;
    public final C1BH6 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C921203c7) {
            return CheckNpe.checkEqual(((C921203c7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BodyParams:%s,%s", LIZ());
    }

    public C921203c7(String eventType, C1BH6 requestParams) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = eventType;
        this.LIZIZ = requestParams;
    }
}
