package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759360vm7 {
    public final String LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C1759360vm7() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759360vm7) {
            return CheckNpe.checkEqual(((C1759360vm7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BootLandingNode:%s,%s", LIZ());
    }

    public C1759360vm7(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = z;
    }
}
