package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.07xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2075707xw {
    public List<String> LIZ;

    public C2075707xw() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProtocolMergeRulers:%s", this.LIZ);
    }

    public C2075707xw(Object obj) {
        this.LIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2075707xw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2075707xw) obj).LIZ}, new Object[]{this.LIZ});
    }
}
