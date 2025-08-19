package X;

import com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BA0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BA0 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C2CoverStrategy LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BA0) {
            return CheckNpe.checkEqual(((C1BA0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2CoverSizeRule:%s,%s,%s", LIZ());
    }

    public C1BA0(C2CoverStrategy strategy, float f, float f2) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = strategy;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
