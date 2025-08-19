package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XtR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867260XtR {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C867260XtR) {
            return CheckNpe.checkEqual(((C867260XtR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchGuideEvent:%s,%s", LIZ());
    }

    public C867260XtR(String sourceType) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.LIZ = 0;
        this.LIZIZ = sourceType;
    }
}
