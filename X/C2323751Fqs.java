package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323751Fqs {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2323751Fqs) {
            return CheckNpe.checkEqual(((C2323751Fqs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateKey:%s,%s,%s", LIZ());
    }

    public C2323751Fqs(String id, String hashCode) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        this.LIZ = id;
        this.LIZIZ = hashCode;
        this.LIZJ = "";
    }
}
