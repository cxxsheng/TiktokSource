package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958530awS {
    public final String LIZ;

    public C958530awS() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotSeeHimMomentFeedEvent:%s", this.LIZ);
    }

    public C958530awS(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958530awS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C958530awS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
