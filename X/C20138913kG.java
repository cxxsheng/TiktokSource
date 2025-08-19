package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20138913kG {
    public final String LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20138913kG) {
            return CheckNpe.checkEqual(((C20138913kG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayingListCache:%s,%s,%s", LIZ());
    }

    public C20138913kG(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = false;
        this.LIZJ = true;
    }
}
