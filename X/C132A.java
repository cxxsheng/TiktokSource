package X;

import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.132A, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C132A {
    public final String LIZ;
    public final SmartSdkConfig LIZIZ;
    public final C131Z LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C132A) {
            return CheckNpe.checkEqual(((C132A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartMixEngineRunner$MultipleRunner:%s,%s,%s", LIZ());
    }

    public C132A(String multiName, SmartSdkConfig sdkConfig, AnonymousClass1328 runner) {
        Intrinsics.checkNotNullParameter(multiName, "multiName");
        Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
        Intrinsics.checkNotNullParameter(runner, "runner");
        this.LIZ = multiName;
        this.LIZIZ = sdkConfig;
        this.LIZJ = runner;
    }
}
