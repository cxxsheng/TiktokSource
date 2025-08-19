package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C814002zv {
    public final Map<String, String> LIZ;

    public C814002zv() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiPrefetchBean:%s", this.LIZ);
    }

    public C814002zv(Object obj) {
        Map<String, String> schemaParams = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
        this.LIZ = schemaParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C814002zv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C814002zv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
