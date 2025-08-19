package X;

import com.bytedance.android.live.revlink.impl.mergepk.params.LinkmicBizType;
import com.bytedance.android.live.revlink.impl.mergepk.params.ReplyType;
import com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20923616nX {
    public final int LIZ;
    public final LinkmicBizType LIZIZ;
    public final String LIZJ;
    public final ReplyType LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public C20923616nX() {
        this(0, null, null, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20923616nX) {
            return CheckNpe.checkEqual(((C20923616nX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BizCommonParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20923616nX(int i, LinkmicBizType bizType, String gameAppId, boolean z, int i2) {
        ReplyType replyStatus;
        i = (i2 & 1) != 0 ? ILinkMicBizInviteMessage.BizInviteType.BizInviteDefault.ordinal() : i;
        bizType = (i2 & 2) != 0 ? LinkmicBizType.LinkmicBizTypeUnknown : bizType;
        gameAppId = (i2 & 4) != 0 ? "" : gameAppId;
        if ((i2 & 8) != 0) {
            replyStatus = ReplyType.Undefined;
        } else {
            replyStatus = null;
        }
        z = (i2 & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(gameAppId, "gameAppId");
        Intrinsics.checkNotNullParameter(replyStatus, "replyStatus");
        this.LIZ = i;
        this.LIZIZ = bizType;
        this.LIZJ = gameAppId;
        this.LIZLLL = replyStatus;
        this.LJ = z;
        this.LJFF = false;
    }
}
