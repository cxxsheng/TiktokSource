package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9Y, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9Y {
    public final boolean LIZ;
    public final C608702Iw<C365201Nf> LIZIZ;

    public C1B9Y() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B9Y) {
            return CheckNpe.checkEqual(((C1B9Y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractiveConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C1B9Y(int i) {
        this(false, new C608702Iw(null, null));
    }

    public C1B9Y(boolean z, C608702Iw<C365201Nf> sectionModelTransformer) {
        Intrinsics.checkNotNullParameter(sectionModelTransformer, "sectionModelTransformer");
        this.LIZ = z;
        this.LIZIZ = sectionModelTransformer;
    }
}
