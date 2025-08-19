package X;

import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428090Gjk {
    public final int LIZ;
    public final String LIZIZ;
    public final InfiniResourceFrom LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C428090Gjk) {
            return CheckNpe.checkEqual(((C428090Gjk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaterialsCheckApi$MaterialInfo:%s,%s,%s,%s", LIZ());
    }

    public C428090Gjk(int i, String path, InfiniResourceFrom from, String checkType) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        this.LIZ = i;
        this.LIZIZ = path;
        this.LIZJ = from;
        this.LIZLLL = checkType;
    }
}
