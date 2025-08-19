package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775920UPb implements InterfaceC775090ULw {
    public float a = 0.0f;
    public float b = 0.0f;
    public final float c = 0.0f;
    public final float d = 0.0f;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775920UPb) {
            return CheckNpe.checkEqual(((C775920UPb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Scale2D:%s,%s,%s,%s", LIZ());
    }
}
