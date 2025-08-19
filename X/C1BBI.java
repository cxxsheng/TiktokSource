package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BBI {
    public final Aweme LIZ;
    public final CardConfig LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final C1BBY LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BBI)) {
            return false;
        }
        C1BBI c1bbi = (C1BBI) obj;
        return Intrinsics.areEqual(this.LIZ, c1bbi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bbi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bbi.LIZJ) && this.LIZLLL == c1bbi.LIZLLL && this.LJ == c1bbi.LJ && this.LJFF == c1bbi.LJFF && Intrinsics.areEqual(this.LJI, c1bbi.LJI) && this.LJII == c1bbi.LJII;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        CardConfig cardConfig = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (cardConfig != null ? cardConfig.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        return ((((((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardMobInfo(aweme=");
        sb.append(this.LIZ);
        sb.append(", cardConfig=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
        sb.append(this.LIZJ);
        sb.append(", attachTS=");
        sb.append(this.LIZLLL);
        sb.append(", positionInAdapter=");
        sb.append(this.LJ);
        sb.append(", positionInLayout=");
        sb.append(this.LJFF);
        sb.append(", pageMobInfo=");
        sb.append(this.LJI);
        sb.append(", positionOffset=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BBI(Aweme aweme, CardConfig cardConfig, String cardType, long j, int i, int i2, C1BBY pageMobInfo, int i3) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        this.LIZ = aweme;
        this.LIZIZ = cardConfig;
        this.LIZJ = cardType;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = pageMobInfo;
        this.LJII = i3;
    }
}
