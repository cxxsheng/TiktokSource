package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20921716nE {
    public final ILinkMicBattleInviteMessage LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPkAnchorLauncher$BattleInviteEvent:%s", this.LIZ);
    }

    public C20921716nE(ILinkMicBattleInviteMessage inviteMessage) {
        Intrinsics.checkNotNullParameter(inviteMessage, "inviteMessage");
        this.LIZ = inviteMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20921716nE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20921716nE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
