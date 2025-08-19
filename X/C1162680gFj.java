package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162680gFj {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SetTabIndexEvent:%s", this.LIZ);
    }

    public C1162680gFj(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1162680gFj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1162680gFj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
