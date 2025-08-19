package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Sd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729760Sd9 {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C729760Sd9) {
            return CheckNpe.checkEqual(((C729760Sd9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniImageTemplateApi$ShowMobParams:%s", LIZ());
    }

    public C729760Sd9(long j) {
        this.LIZ = j;
    }
}
