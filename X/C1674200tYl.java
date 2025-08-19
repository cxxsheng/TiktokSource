package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674200tYl {
    public final String LIZ;
    public final Map<String, C1674190tYk> LIZIZ;
    public final Map<String, String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1674200tYl) {
            return CheckNpe.checkEqual(((C1674200tYl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlienCardTemplateMonitor$RecordEntity:%s,%s,%s", LIZ());
    }

    public C1674200tYl(String cardId, Map<String, C1674190tYk> events, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ = cardId;
        this.LIZIZ = events;
        this.LIZJ = extras;
    }
}
