package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497660JWv {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C497660JWv) {
            return CheckNpe.checkEqual(((C497660JWv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IdentityInfo:%s,%s", LIZ());
    }

    public C497660JWv(String identityName, String identityCode) {
        Intrinsics.checkNotNullParameter(identityName, "identityName");
        Intrinsics.checkNotNullParameter(identityCode, "identityCode");
        this.LIZ = identityName;
        this.LIZIZ = identityCode;
    }
}
