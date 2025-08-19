package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ITs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471370ITs {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471370ITs) {
            return CheckNpe.checkEqual(((C471370ITs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateParams:%s,%s", LIZ());
    }

    public C471370ITs(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
