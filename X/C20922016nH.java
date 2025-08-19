package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20922016nH {
    public final ILinkMicBizInviteMessage LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPkAnchorLauncher$BizInviteEvent:%s", this.LIZ);
    }

    public C20922016nH(ILinkMicBizInviteMessage bizInviteMessage) {
        Intrinsics.checkNotNullParameter(bizInviteMessage, "bizInviteMessage");
        this.LIZ = bizInviteMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20922016nH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20922016nH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
