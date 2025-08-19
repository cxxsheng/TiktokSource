package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BU {
    public final String LIZ;
    public final LinkedHashMap<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03BU) {
            return CheckNpe.checkEqual(((C03BU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LatestHistoryItemEventInfo:%s,%s", LIZ());
    }

    public C03BU(String eventName, LinkedHashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventName;
        this.LIZIZ = params;
    }
}
