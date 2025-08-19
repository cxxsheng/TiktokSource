package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C891903Tu {
    public final String LIZ;
    public final Map<String, String[]> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C891903Tu) {
            return CheckNpe.checkEqual(((C891903Tu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertActionFilterConfig:%s,%s", LIZ());
    }

    public C891903Tu() {
        this("", MapsKt__MapsKt.emptyMap());
    }

    public C891903Tu(String eventName, Map<String, String[]> filter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ = eventName;
        this.LIZIZ = filter;
    }
}
