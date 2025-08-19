package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C845903Cc {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C845903Cc) {
            return CheckNpe.checkEqual(((C845903Cc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockDailyChangeModel:%s,%s", LIZ());
    }

    public C845903Cc(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = i;
    }
}
