package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982870bZi {
    public final NearbyC2CardData LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C982870bZi)) {
            return false;
        }
        C982870bZi c982870bZi = (C982870bZi) obj;
        return Intrinsics.areEqual(this.LIZ, c982870bZi.LIZ) && this.LIZIZ == c982870bZi.LIZIZ && this.LIZJ == c982870bZi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c982870bZi.LIZLLL) && Intrinsics.areEqual(this.LJ, c982870bZi.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyInsertCardDataEvent(cardData=");
        sb.append(this.LIZ);
        sb.append(", column=");
        sb.append(this.LIZIZ);
        sb.append(", row=");
        sb.append(this.LIZJ);
        sb.append(", lifeActionType=");
        sb.append(this.LIZLLL);
        sb.append(", triggerIndex=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C982870bZi(NearbyC2CardData cardData, String str, String str2) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.LIZ = cardData;
        this.LIZIZ = 0;
        this.LIZJ = 1;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
