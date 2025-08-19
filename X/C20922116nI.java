package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20922116nI {
    public final ILinkMicBizReplyMessage LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPkAnchorLauncher$BizReplyEvent:%s", this.LIZ);
    }

    public C20922116nI(ILinkMicBizReplyMessage bizReplyMessage) {
        Intrinsics.checkNotNullParameter(bizReplyMessage, "bizReplyMessage");
        this.LIZ = bizReplyMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20922116nI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20922116nI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
