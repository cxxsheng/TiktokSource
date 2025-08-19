package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ppl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530980ppl {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1530980ppl) {
            return CheckNpe.checkEqual(((C1530980ppl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IESGurdObserverCleanInfo:%s,%s", LIZ());
    }

    public C1530980ppl(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
