package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08D4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08D4 {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public C08D4() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08D4) {
            return CheckNpe.checkEqual(((C08D4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DQSItemModel:%s,%s", LIZ());
    }

    public C08D4(String name) {
        Map<String, Object> params = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = name;
        this.LIZIZ = params;
    }
}
