package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Su8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740290Su8 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackUUID:%s", this.LIZ);
    }

    public C740290Su8(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740290Su8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C740290Su8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
