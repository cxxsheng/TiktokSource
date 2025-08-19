package X;

import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ly4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382370ly4 {
    public final C1382510lyI LIZ;
    public DraftTransStatus LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1382370ly4) {
            return Intrinsics.areEqual(this.LIZ, ((C1382370ly4) obj).LIZ);
        }
        return false;
    }

    public C1382370ly4(C1382510lyI desc, DraftTransStatus status) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = desc;
        this.LIZIZ = status;
    }
}
