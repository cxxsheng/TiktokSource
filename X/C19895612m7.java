package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19895612m7 {
    public final String LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C19895612m7() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19895612m7) {
            return CheckNpe.checkEqual(((C19895612m7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdatePostTabAwemeEvent:%s,%s", LIZ());
    }

    public C19895612m7(String awemeId, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = z;
    }
}
