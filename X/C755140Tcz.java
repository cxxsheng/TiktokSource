package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755140Tcz {
    public final String LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C755140Tcz) {
            return CheckNpe.checkEqual(((C755140Tcz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLEFilterWrap:%s,%s", LIZ());
    }

    public C755140Tcz(String filterId, float f) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        this.LIZ = filterId;
        this.LIZIZ = f;
    }
}
