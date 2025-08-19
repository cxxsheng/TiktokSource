package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ON, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ON {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public /* synthetic */ C15ON() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15ON) {
            return CheckNpe.checkEqual(((C15ON) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoodsDetailExitState:%s,%s,%s", LIZ());
    }

    public C15ON(String closeMethod, String projectDetailType, int i) {
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        Intrinsics.checkNotNullParameter(projectDetailType, "projectDetailType");
        this.LIZ = closeMethod;
        this.LIZIZ = projectDetailType;
        this.LIZJ = i;
    }
}
