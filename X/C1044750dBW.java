package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044750dBW extends AbstractC1044730dBU {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1044750dBW) {
            return CheckNpe.checkEqual(((C1044750dBW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentListEvent$ExpandReplyComments:%s,%s", LIZ());
    }

    public C1044750dBW(String replyButtonCid, int i) {
        Intrinsics.checkNotNullParameter(replyButtonCid, "replyButtonCid");
        this.LIZ = replyButtonCid;
        this.LIZIZ = i;
    }
}
