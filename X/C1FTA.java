package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FTA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FTA {
    public final C502010Jfg LIZ;
    public final List<C20463514vW> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1FTA) {
            return CheckNpe.checkEqual(((C1FTA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemePermissionRecord:%s,%s,%s", LIZ());
    }

    public C1FTA(C502010Jfg trackInfo, List<C20463514vW> diffs, String time) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffs, "diffs");
        Intrinsics.checkNotNullParameter(time, "time");
        this.LIZ = trackInfo;
        this.LIZIZ = diffs;
        this.LIZJ = time;
    }
}
