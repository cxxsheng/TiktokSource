package X;

import android.content.pm.PackageInstaller;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12PB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12PB {
    public final int LIZ;
    public final PackageInstaller.Session LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12PB) {
            return CheckNpe.checkEqual(((C12PB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuaSessionInstallInfo:%s,%s", LIZ());
    }

    public C12PB(int i, PackageInstaller.Session session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = i;
        this.LIZIZ = session;
    }
}
