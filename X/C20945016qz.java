package X;

import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20945016qz {
    public final int LIZ;
    public final ILinkReplyResult LIZIZ;
    public final int LIZJ;
    public final C20941516qQ LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20945016qz) {
            return CheckNpe.checkEqual(((C20945016qz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PKLinkDataContext$ReplySuccessEvent:%s,%s,%s,%s", LIZ());
    }

    public C20945016qz(int i, ILinkReplyResult replyResult, int i2, C20941516qQ replyParams) {
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        this.LIZ = i;
        this.LIZIZ = replyResult;
        this.LIZJ = i2;
        this.LIZLLL = replyParams;
    }
}
