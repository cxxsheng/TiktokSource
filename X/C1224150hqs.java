package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224150hqs {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TakePhotoResponse:%s", this.LIZ);
    }

    public C1224150hqs(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1224150hqs)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1224150hqs) obj).LIZ}, new Object[]{this.LIZ});
    }
}
