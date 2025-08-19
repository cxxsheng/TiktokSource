package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ytr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893000Ytr {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C893000Ytr) {
            return CheckNpe.checkEqual(((C893000Ytr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventCenter$SearchFragmentStatus:%s,%s", LIZ());
    }

    public C893000Ytr(String labelName, boolean z) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        this.LIZ = labelName;
        this.LIZIZ = z;
    }
}
