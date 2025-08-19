package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2020807p5 {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2020807p5) {
            return CheckNpe.checkEqual(((C2020807p5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloneXAvatarChangeTempModel:%s,%s", LIZ());
    }

    public C2020807p5(boolean z, String avatarLocalFilePath) {
        Intrinsics.checkNotNullParameter(avatarLocalFilePath, "avatarLocalFilePath");
        this.LIZ = z;
        this.LIZIZ = avatarLocalFilePath;
    }
}
