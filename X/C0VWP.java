package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWP {
    public final String LIZ;
    public final boolean LIZIZ;
    public final C0VW8 LIZJ;
    public C0VWK LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VWP) {
            return CheckNpe.checkEqual(((C0VWP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyControllerParam:%s,%s,%s,%s", LIZ());
    }

    public C0VWP(String loginMethod, boolean z, C0VW8 strategyModel, C0VWK recorderModel) {
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        Intrinsics.checkNotNullParameter(strategyModel, "strategyModel");
        Intrinsics.checkNotNullParameter(recorderModel, "recorderModel");
        this.LIZ = loginMethod;
        this.LIZIZ = z;
        this.LIZJ = strategyModel;
        this.LIZLLL = recorderModel;
    }
}
