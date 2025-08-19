package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ku6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536430Ku6 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C536430Ku6) {
            return CheckNpe.checkEqual(((C536430Ku6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvatarFileCropProcessorResult:%s,%s,%s,%s", LIZ());
    }

    public C536430Ku6(boolean z, String avatarPath, String secureFramePath, boolean z2) {
        Intrinsics.checkNotNullParameter(avatarPath, "avatarPath");
        Intrinsics.checkNotNullParameter(secureFramePath, "secureFramePath");
        this.LIZ = z;
        this.LIZIZ = avatarPath;
        this.LIZJ = secureFramePath;
        this.LIZLLL = z2;
    }
}
