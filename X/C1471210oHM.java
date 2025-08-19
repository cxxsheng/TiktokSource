package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471210oHM {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1471210oHM) {
            return CheckNpe.checkEqual(((C1471210oHM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExplainCardSettingViewModel$ChangeTitleEvent:%s,%s", LIZ());
    }

    public C1471210oHM(int i, String newTitle) {
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        this.LIZ = i;
        this.LIZIZ = newTitle;
    }
}
