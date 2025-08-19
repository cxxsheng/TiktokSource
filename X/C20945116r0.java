package X;

import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20945116r0 {
    public final C20987116xm LIZ;
    public final ILinkReplyResult LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20945116r0) {
            return CheckNpe.checkEqual(((C20945116r0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplySuccessEvent:%s,%s,%s", LIZ());
    }

    public C20945116r0(C20987116xm params, ILinkReplyResult replyResult, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        this.LIZ = params;
        this.LIZIZ = replyResult;
        this.LIZJ = j;
    }
}
