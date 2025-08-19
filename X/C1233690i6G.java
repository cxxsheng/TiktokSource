package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233690i6G {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserBigCardDeleteEvent:%s", this.LIZ);
    }

    public C1233690i6G(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233690i6G)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1233690i6G) obj).LIZ}, new Object[]{this.LIZ});
    }
}
