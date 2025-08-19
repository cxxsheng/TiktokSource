package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JCX {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JCX) {
            return CheckNpe.checkEqual(((C0JCX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiInvokeInfo:%s,%s", LIZ());
    }

    public C0JCX(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        this.LIZ = apiName;
        this.LIZIZ = true;
    }
}
