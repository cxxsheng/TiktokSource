package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01JW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JW {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01JW) {
            return CheckNpe.checkEqual(((C01JW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchVideoPlayExperienceEventKey:%s,%s", LIZ());
    }

    public C01JW(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
