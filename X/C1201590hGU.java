package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201590hGU {
    public final C1197360h9f LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1201590hGU) {
            return CheckNpe.checkEqual(((C1201590hGU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiSendQueryEvent:%s,%s,%s,%s", LIZ());
    }

    public C1201590hGU(C1197360h9f config, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }

    public /* synthetic */ C1201590hGU(C1197360h9f c1197360h9f, boolean z, boolean z2, int i) {
        this(c1197360h9f, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2, (i & 8) != 0);
    }
}
