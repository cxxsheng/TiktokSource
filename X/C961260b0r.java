package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961260b0r {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961260b0r) {
            return CheckNpe.checkEqual(((C961260b0r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BindVirtualData:%s,%s", LIZ());
    }

    public C961260b0r(String finalBtm, Map<String, ? extends Object> bcmMap) {
        Intrinsics.checkNotNullParameter(finalBtm, "finalBtm");
        Intrinsics.checkNotNullParameter(bcmMap, "bcmMap");
        this.LIZ = finalBtm;
        this.LIZIZ = bcmMap;
    }
}
