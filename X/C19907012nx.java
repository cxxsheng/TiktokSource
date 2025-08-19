package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19907012nx {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19907012nx) {
            return CheckNpe.checkEqual(((C19907012nx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefinedTimingInfo:%s,%s,%s", LIZ());
    }

    public C19907012nx(String preTrigger, String curTrigger, String intervalName) {
        Intrinsics.checkNotNullParameter(preTrigger, "preTrigger");
        Intrinsics.checkNotNullParameter(curTrigger, "curTrigger");
        Intrinsics.checkNotNullParameter(intervalName, "intervalName");
        this.LIZ = preTrigger;
        this.LIZIZ = curTrigger;
        this.LIZJ = intervalName;
    }
}
