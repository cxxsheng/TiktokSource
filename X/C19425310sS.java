package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19425310sS {
    public String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FriendTitle:%s", this.LIZ);
    }

    public C19425310sS(String count) {
        Intrinsics.checkNotNullParameter(count, "count");
        this.LIZ = count;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19425310sS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19425310sS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
