package X;

import com.ss.android.ugc.aweme.tools.infini.core.audio.VolumeChangeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SIA {
    public final VolumeChangeType LIZ;
    public final float LIZIZ;
    public final C0SGY LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SIA) {
            return CheckNpe.checkEqual(((C0SIA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VolumeChangeOp:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0SIA(VolumeChangeType volumeChangeType, float f) {
        this(volumeChangeType, f, new C0SGY(false, false, false, 7));
    }

    public C0SIA(VolumeChangeType type, float f, C0SGY bizExtra) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
        this.LIZ = type;
        this.LIZIZ = f;
        this.LIZJ = bizExtra;
    }
}
