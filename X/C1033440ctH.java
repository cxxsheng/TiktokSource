package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033440ctH implements InterfaceC1033450ctI {
    public final User LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033440ctH) {
            return CheckNpe.checkEqual(((C1033440ctH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CFSelectUserItem:%s,%s,%s,%s", LIZ());
    }

    public C1033440ctH(int i, User user, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = z2;
    }
}
