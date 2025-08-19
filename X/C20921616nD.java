package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20921616nD {
    public final ILinkMicBattleRejectMessage LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20921616nD) && Intrinsics.areEqual(this.LIZ, ((C20921616nD) obj).LIZ);
    }

    public final int hashCode() {
        ILinkMicBattleRejectMessage iLinkMicBattleRejectMessage = this.LIZ;
        if (iLinkMicBattleRejectMessage == null) {
            return 0;
        }
        return iLinkMicBattleRejectMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleReplyEvent(rejectMessage=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20921616nD() {
        this(null);
    }

    public C20921616nD(ILinkMicBattleRejectMessage iLinkMicBattleRejectMessage) {
        this.LIZ = iLinkMicBattleRejectMessage;
    }
}
