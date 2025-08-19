package X;

import com.ss.android.ugc.aweme.newhubble.ability.EventType;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190610gym {
    public final EventType LIZ;
    public final SearchData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1190610gym) {
            return CheckNpe.checkEqual(((C1190610gym) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchEvent:%s,%s", LIZ());
    }

    public C1190610gym(EventType eventType, SearchData searchData) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        this.LIZ = eventType;
        this.LIZIZ = searchData;
    }
}
