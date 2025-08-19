package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758410vka extends AbstractC1758430vkc {
    public final int LIZ;

    public C1758410vka() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758410vka) {
            return CheckNpe.checkEqual(((C1758410vka) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeResultState$Default:%s", LIZ());
    }

    public C1758410vka(int i) {
        this.LIZ = 0;
    }
}
