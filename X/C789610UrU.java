package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789610UrU {
    public final Map<String, C789640UrX> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UrlUsageTracker$UrlUsageCache:%s", this.LIZ);
    }

    public C789610UrU(Map<String, C789640UrX> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C789610UrU)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C789610UrU) obj).LIZ}, new Object[]{this.LIZ});
    }
}
