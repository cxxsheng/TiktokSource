package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062190dde {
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
        if (obj instanceof C1062190dde) {
            return CheckNpe.checkEqual(((C1062190dde) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentJsbMobParams:%s,%s,%s", LIZ());
    }

    public C1062190dde(String enterFrom, String serviceId, String jsbName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        this.LIZ = enterFrom;
        this.LIZIZ = serviceId;
        this.LIZJ = jsbName;
    }
}
