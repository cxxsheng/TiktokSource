package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403310Fks {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIResourceContentInput$GeckoInput:%s", this.LIZ);
    }

    public C403310Fks(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C403310Fks)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C403310Fks) obj).LIZ}, new Object[]{this.LIZ});
    }
}
