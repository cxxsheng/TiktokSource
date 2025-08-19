package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MCT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCT implements C0LRA {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MCT) {
            return CheckNpe.checkEqual(((C0MCT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeUnreadBubbleState:%s,%s", LIZ());
    }

    public C0MCT() {
        this(0, false);
    }

    public C0MCT(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
