package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224480hrP {
    public final String LIZ;
    public final C969480bE7 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1224480hrP) {
            return CheckNpe.checkEqual(((C1224480hrP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessInfoConfig$ListHandlerInfo:%s,%s", LIZ());
    }

    public C1224480hrP(String className, C969480bE7 handlerInfo) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(handlerInfo, "handlerInfo");
        this.LIZ = className;
        this.LIZIZ = handlerInfo;
    }
}
