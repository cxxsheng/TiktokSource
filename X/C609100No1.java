package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0No1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609100No1 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C609100No1) {
            return CheckNpe.checkEqual(((C609100No1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECWindowInnerFlowProductElementVO$ECBuyButtonVO:%s,%s", LIZ());
    }

    public C609100No1(String des, String url) {
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = des;
        this.LIZIZ = url;
    }
}
