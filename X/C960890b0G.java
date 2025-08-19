package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960890b0G {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960890b0G) {
            return CheckNpe.checkEqual(((C960890b0G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeGroupDisturbChangeEvent:%s,%s", LIZ());
    }

    public C960890b0G(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
