package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2184608aP {
    public final C2182908a8 LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2184608aP) {
            return CheckNpe.checkEqual(((C2184608aP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubViewExposeData:%s,%s", LIZ());
    }

    public C2184608aP(C2182908a8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = false;
    }
}
