package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869460ydh extends AbstractC1869420ydd {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadResource$UrlResource:%s", this.LIZ);
    }

    public C1869460ydh(String templateUrl) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        this.LIZ = templateUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869460ydh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1869460ydh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
