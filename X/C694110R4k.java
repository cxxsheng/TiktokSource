package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694110R4k extends AbstractC694140R4n {
    public final C0R56 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FailedLogEvent$TryRecordOnCameraNotInit:%s", this.LIZ);
    }

    public C694110R4k(C0R56 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C694110R4k)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C694110R4k) obj).LIZ}, new Object[]{this.LIZ});
    }
}
