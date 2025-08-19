package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.031f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8176031f {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8176031f) {
            return CheckNpe.checkEqual(((C8176031f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TalkRoomActions$AdjustMicSeatLocationInfo:%s", LIZ());
    }

    public C8176031f(float f) {
        this.LIZ = f;
    }
}
