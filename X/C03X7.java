package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03X7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03X7 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03X7) {
            return CheckNpe.checkEqual(((C03X7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameLabelBuildHelper$VideoInfoData:%s,%s", LIZ());
    }

    public C03X7(String aid, String enterFrom) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = aid;
        this.LIZIZ = enterFrom;
    }
}
