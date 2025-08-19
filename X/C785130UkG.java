package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785130UkG {
    public final int LIZ;
    public final Message LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785130UkG) {
            return CheckNpe.checkEqual(((C785130UkG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowStrongDangerFromResponseEvent:%s,%s", LIZ());
    }

    public C785130UkG(int i, Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = message;
    }
}
