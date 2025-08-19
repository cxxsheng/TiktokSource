package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470460IQf {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseWebActivityEvent:%s", this.LIZ);
    }

    public C470460IQf(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470460IQf)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470460IQf) obj).LIZ}, new Object[]{this.LIZ});
    }
}
