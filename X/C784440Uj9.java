package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784440Uj9 implements InterfaceC778360UYl {
    public final User LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateObdItemCF:%s", this.LIZ);
    }

    public C784440Uj9(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784440Uj9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C784440Uj9) obj).LIZ}, new Object[]{this.LIZ});
    }
}
