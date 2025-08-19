package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239450iFY {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionEventGroup:%s", this.LIZ);
    }

    public C1239450iFY(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.LIZ = groupName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1239450iFY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1239450iFY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
