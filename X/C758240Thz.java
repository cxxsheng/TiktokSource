package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Thz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758240Thz {
    public final C758230Thy<Pair<Boolean, String>> LIZ;
    public boolean LIZIZ;

    public C758240Thz() {
        this(false, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C758240Thz) {
            return CheckNpe.checkEqual(((C758240Thz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackCoverData:%s,%s", LIZ());
    }

    public C758240Thz(boolean z, int i) {
        C758230Thy<Pair<Boolean, String>> coverPath;
        if ((i & 1) != 0) {
            coverPath = new C758230Thy<>();
        } else {
            coverPath = null;
        }
        z = (i & 2) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        this.LIZ = coverPath;
        this.LIZIZ = z;
    }
}
