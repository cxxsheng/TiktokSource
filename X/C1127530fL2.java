package X;

import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127530fL2 {
    public final String LIZ;
    public final PayTributeTaskConfData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1127530fL2) {
            return CheckNpe.checkEqual(((C1127530fL2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PayTributeTaskManager$TimerTaskConfWrapper:%s,%s", LIZ());
    }

    public C1127530fL2(String token, PayTributeTaskConfData conf) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(conf, "conf");
        this.LIZ = token;
        this.LIZIZ = conf;
    }
}
