package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764880Tsh {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public List<String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764880Tsh) {
            return CheckNpe.checkEqual(((C764880Tsh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryPublishPermissionItem:%s,%s,%s,%s", LIZ());
    }

    public C764880Tsh(List dontShareList, int i, int i2) {
        Intrinsics.checkNotNullParameter(dontShareList, "dontShareList");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = true;
        this.LIZLLL = dontShareList;
    }
}
