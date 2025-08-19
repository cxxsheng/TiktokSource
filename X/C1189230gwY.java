package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189230gwY {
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
        if (obj instanceof C1189230gwY) {
            return CheckNpe.checkEqual(((C1189230gwY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiDeepThinkInfo:%s,%s,%s", LIZ());
    }

    public C1189230gwY() {
        this(false, "", 0);
    }

    public C1189230gwY(boolean z, String aiSearchDeepThinkModelName, int i) {
        Intrinsics.checkNotNullParameter(aiSearchDeepThinkModelName, "aiSearchDeepThinkModelName");
        this.LIZ = z;
        this.LIZIZ = aiSearchDeepThinkModelName;
        this.LIZJ = i;
    }
}
