package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470580IQr {
    public final String LIZ;
    public final Map<String, C1693460u3p> LIZIZ;

    public C470580IQr() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470580IQr) {
            return CheckNpe.checkEqual(((C470580IQr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IaaPageRecord:%s,%s", LIZ());
    }

    public C470580IQr(String containerHashCode) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(containerHashCode, "containerHashCode");
        this.LIZ = containerHashCode;
        this.LIZIZ = linkedHashMap;
    }
}
