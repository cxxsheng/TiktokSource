package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RuI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714910RuI {
    public final String LIZ;
    public final Throwable LIZIZ;
    public final Map<String, String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C714910RuI) {
            return CheckNpe.checkEqual(((C714910RuI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterOldEditPageMarker$EnterOldEditPageInfo:%s,%s,%s", LIZ());
    }

    public C714910RuI(String source, Map map, Throwable from) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = source;
        this.LIZIZ = from;
        this.LIZJ = map;
    }
}
