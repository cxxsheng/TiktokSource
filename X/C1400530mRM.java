package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400530mRM implements InterfaceC1400570mRQ {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1400530mRM) {
            return CheckNpe.checkEqual(((C1400530mRM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMomentPost$SCALE_ACCURACY:%s", LIZ());
    }

    @Override // X.InterfaceC1400570mRQ
    public final float getValue() {
        return this.LIZ;
    }

    public C1400530mRM(float f) {
        this.LIZ = f;
    }
}
