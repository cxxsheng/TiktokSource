package X;

import com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060790dbO {
    public final boolean LIZ;
    public final AnchorInfoValidityCheckResultMsg LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1060790dbO) {
            return CheckNpe.checkEqual(((C1060790dbO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorInfoValidityCheckResult:%s,%s", LIZ());
    }

    public C1060790dbO(boolean z, AnchorInfoValidityCheckResultMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = z;
        this.LIZIZ = msg;
    }
}
