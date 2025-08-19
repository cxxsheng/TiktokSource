package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0S, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0S {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0O0S) {
            return CheckNpe.checkEqual(((C0O0S) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowDynamicLayoutCacheEntity:%s,%s,%s", LIZ());
    }

    public C0O0S(String layoutName, String version, String layout) {
        Intrinsics.checkNotNullParameter(layoutName, "layoutName");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ = layoutName;
        this.LIZIZ = version;
        this.LIZJ = layout;
    }
}
