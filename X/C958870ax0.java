package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ax0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958870ax0 {
    public final String LIZ;
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958870ax0) {
            return CheckNpe.checkEqual(((C958870ax0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleColorRing:%s,%s", LIZ());
    }

    public C958870ax0(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = i;
    }
}
