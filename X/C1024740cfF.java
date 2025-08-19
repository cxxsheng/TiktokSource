package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024740cfF {
    public final String LIZ;

    public C1024740cfF() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemoveFriendModel:%s", this.LIZ);
    }

    public C1024740cfF(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1024740cfF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1024740cfF) obj).LIZ}, new Object[]{this.LIZ});
    }
}
