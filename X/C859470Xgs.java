package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859470Xgs implements InterfaceC778360UYl {
    public final User LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C859470Xgs) {
            return CheckNpe.checkEqual(((C859470Xgs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateObdItemRecUser:%s,%s,%s,%s", LIZ());
    }

    public C859470Xgs(User user, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = i;
        this.LIZJ = false;
        this.LIZLLL = false;
    }
}
