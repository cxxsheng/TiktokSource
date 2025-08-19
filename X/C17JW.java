package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17JW, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17JW implements InterfaceC21056917Lo {
    public final long LIZ;
    public final C17L5 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17JW) {
            return CheckNpe.checkEqual(((C17JW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaMultiLinkAudienceLaunchContext:%s,%s", LIZ());
    }

    public C17JW(long j, C17L5 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = j;
        this.LIZIZ = source;
    }
}
