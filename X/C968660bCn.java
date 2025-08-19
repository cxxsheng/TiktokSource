package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968660bCn implements InterfaceC968640bCl {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968660bCn) {
            return CheckNpe.checkEqual(((C968660bCn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzM2nResultLog:%s,%s,%s,%s", LIZ());
    }

    public C968660bCn(String domain, List<String> reqComponents, List<String> resultComponents, List<String> filterOutComponents) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(reqComponents, "reqComponents");
        Intrinsics.checkNotNullParameter(resultComponents, "resultComponents");
        Intrinsics.checkNotNullParameter(filterOutComponents, "filterOutComponents");
        this.LIZ = domain;
        this.LIZIZ = reqComponents;
        this.LIZJ = resultComponents;
        this.LIZLLL = filterOutComponents;
    }
}
