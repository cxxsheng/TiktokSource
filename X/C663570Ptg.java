package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ptg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663570Ptg extends AbstractC664820Pvh {
    public final IBaseUser LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final LinkmicPositionItem LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C663570Ptg)) {
            return false;
        }
        C663570Ptg c663570Ptg = (C663570Ptg) obj;
        return Intrinsics.areEqual(this.LJIIJ, c663570Ptg.LJIIJ) && this.LJIIJJI == c663570Ptg.LJIIJJI && this.LJIIL == c663570Ptg.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c663570Ptg.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LJIIJ.hashCode() * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31;
        LinkmicPositionItem linkmicPositionItem = this.LJIILIIL;
        return iHashCode + (linkmicPositionItem == null ? 0 : linkmicPositionItem.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreOnlineItemData(user=");
        sb.append(this.LJIIJ);
        sb.append(", selfLinkPlayerStatus=");
        sb.append(this.LJIIJJI);
        sb.append(", position=");
        sb.append(this.LJIIL);
        sb.append(", positionNameItem=");
        sb.append(this.LJIILIIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C663570Ptg(IBaseUser user, int i, int i2, LinkmicPositionItem linkmicPositionItem) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LJIIJ = user;
        this.LJIIJJI = i;
        this.LJIIL = i2;
        this.LJIILIIL = linkmicPositionItem;
    }
}
