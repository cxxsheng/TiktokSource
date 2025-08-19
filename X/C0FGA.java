package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGA extends C0FG7 {
    public final C0FGB LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FGA) {
            return CheckNpe.checkEqual(((C0FGA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopCardIntent$UpdateCard:%s,%s", LIZ());
    }

    public C0FGA(C0FGB cardData, Map<String, ? extends Object> updates) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(updates, "updates");
        this.LIZ = cardData;
        this.LIZIZ = updates;
    }
}
