package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Us7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790000Us7 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C790000Us7) {
            return CheckNpe.checkEqual(((C790000Us7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadPriorityParams:%s,%s,%s", LIZ());
    }

    public C790000Us7(boolean z, String namePrefix, int i) {
        Intrinsics.checkNotNullParameter(namePrefix, "namePrefix");
        this.LIZ = z;
        this.LIZIZ = namePrefix;
        this.LIZJ = i;
    }
}
