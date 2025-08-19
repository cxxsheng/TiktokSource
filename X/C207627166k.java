package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207627166k {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C207627166k) {
            return CheckNpe.checkEqual(((C207627166k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MAScreenShootComponent$RefreshResult:%s,%s", LIZ());
    }

    public C207627166k(String realPath, boolean z) {
        Intrinsics.checkNotNullParameter(realPath, "realPath");
        this.LIZ = realPath;
        this.LIZIZ = z;
    }
}
