package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9Z, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9Z {
    public final int LIZ;
    public final boolean LIZIZ;
    public final C608702Iw<String> LIZJ;

    public C1B9Z() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B9Z) {
            return CheckNpe.checkEqual(((C1B9Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleConfig:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1B9Z(int i) {
        this(2, false, new C608702Iw(null, null));
    }

    public C1B9Z(int i, boolean z, C608702Iw<String> sectionModelTransformer) {
        Intrinsics.checkNotNullParameter(sectionModelTransformer, "sectionModelTransformer");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = sectionModelTransformer;
    }
}
