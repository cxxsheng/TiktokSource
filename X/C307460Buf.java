package X;

import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Buf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307460Buf {
    public final IncompatibleTag LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C307460Buf) {
            return CheckNpe.checkEqual(((C307460Buf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayModeCheckResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C307460Buf(IncompatibleTag incompatibleTag, int i, boolean z, String reason, String toast) {
        Intrinsics.checkNotNullParameter(incompatibleTag, "incompatibleTag");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = incompatibleTag;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = reason;
        this.LJ = toast;
    }

    public /* synthetic */ C307460Buf(IncompatibleTag incompatibleTag, int i, boolean z, String str, int i2) {
        this(incompatibleTag, (i2 & 2) != 0 ? -1 : i, z, (i2 & 8) != 0 ? "" : str, (i2 & 16) == 0 ? null : "");
    }
}
