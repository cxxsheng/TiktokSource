package X;

import com.bytedance.android.livesdk.gift.model.IBaseGift;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643690slY {
    public final long LIZ;
    public final List<Long> LIZIZ;
    public final List<IBaseGift> LIZJ;
    public long LIZLLL;
    public List<Long> LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1643690slY) {
            return CheckNpe.checkEqual(((C1643690slY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PagingGiftListModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C1643690slY(long j, long j2, List giftListIds, List remainingBaseGifts, List curResponseLoadGiftIds) {
        Intrinsics.checkNotNullParameter(giftListIds, "giftListIds");
        Intrinsics.checkNotNullParameter(remainingBaseGifts, "remainingBaseGifts");
        Intrinsics.checkNotNullParameter(curResponseLoadGiftIds, "curResponseLoadGiftIds");
        this.LIZ = j;
        this.LIZIZ = giftListIds;
        this.LIZJ = remainingBaseGifts;
        this.LIZLLL = j2;
        this.LJ = curResponseLoadGiftIds;
    }
}
