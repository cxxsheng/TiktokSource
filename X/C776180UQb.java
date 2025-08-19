package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776180UQb implements InterfaceC848240X9f {
    public final Map<String, String> LIZ;

    @Override // X.InterfaceC848240X9f
    public final String getEnterMethod() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedPlayerCtrlExtra:%s", this.LIZ);
    }

    public C776180UQb(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = extra;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776180UQb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C776180UQb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
