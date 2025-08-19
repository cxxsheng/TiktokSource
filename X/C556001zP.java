package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C556001zP {
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C556001zP) {
            return CheckNpe.checkEqual(((C556001zP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSingleVideoEditPagePrePublishBlackListExperiments$ParsedBlackList:%s,%s", LIZ());
    }

    public C556001zP(Set<String> enterFromSet, Set<String> shootWaySet) {
        Intrinsics.checkNotNullParameter(enterFromSet, "enterFromSet");
        Intrinsics.checkNotNullParameter(shootWaySet, "shootWaySet");
        this.LIZ = enterFromSet;
        this.LIZIZ = shootWaySet;
    }
}
