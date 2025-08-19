package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660310PoQ extends AbstractC660220PoH {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C660310PoQ) {
            return CheckNpe.checkEqual(((C660310PoQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoloKtvEditAction$UpdateVoiceVolume:%s", LIZ());
    }

    public C660310PoQ(int i) {
        this.LIZ = i;
    }
}
