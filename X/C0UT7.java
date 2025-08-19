package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UT7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UT7 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CopyOperationHandleExtra:%s", this.LIZ);
    }

    public C0UT7(String selectCopyText) {
        Intrinsics.checkNotNullParameter(selectCopyText, "selectCopyText");
        this.LIZ = selectCopyText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UT7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UT7) obj).LIZ}, new Object[]{this.LIZ});
    }
}
