package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307420Bub {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C307420Bub) {
            return CheckNpe.checkEqual(((C307420Bub) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayModeInfo:%s,%s", LIZ());
    }

    public C307420Bub(int i, String playModeName) {
        Intrinsics.checkNotNullParameter(playModeName, "playModeName");
        this.LIZ = i;
        this.LIZIZ = playModeName;
    }
}
