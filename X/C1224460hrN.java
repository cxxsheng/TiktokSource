package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224460hrN {
    public final String LIZ;
    public final C405970FpA LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1224460hrN) {
            return CheckNpe.checkEqual(((C1224460hrN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessInfoConfig$ListFragmentInfo:%s,%s", LIZ());
    }

    public C1224460hrN(String className, C405970FpA fragmentInfo) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(fragmentInfo, "fragmentInfo");
        this.LIZ = className;
        this.LIZIZ = fragmentInfo;
    }
}
