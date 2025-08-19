package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S8V, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8V extends AbstractC727990SaI {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0S8V) {
            return CheckNpe.checkEqual(((C0S8V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$InitStickerFailedEvent:%s,%s", LIZ());
    }

    public C0S8V(String stickerId, int i) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZ = stickerId;
        this.LIZIZ = i;
    }
}
