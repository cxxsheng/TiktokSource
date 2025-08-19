package com.bytedance.android.ec.common.api.card;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RequestCardParams {
    public final int LIZ;
    public final boolean LIZIZ;
    public final CardType LIZJ;
    public final Runnable LIZLLL;
    public final Runnable LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestCardParams)) {
            return false;
        }
        RequestCardParams requestCardParams = (RequestCardParams) obj;
        return this.LIZ == requestCardParams.LIZ && this.LIZIZ == requestCardParams.LIZIZ && this.LIZJ == requestCardParams.LIZJ && Intrinsics.areEqual(this.LIZLLL, requestCardParams.LIZLLL) && Intrinsics.areEqual(this.LJ, requestCardParams.LJ);
    }

    public final int hashCode() {
        return (((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final CardType getCardType() {
        return this.LIZJ;
    }

    public final Runnable getHideCard() {
        return this.LJ;
    }

    public final boolean getInterrupt() {
        return this.LIZIZ;
    }

    public final int getPriority() {
        return this.LIZ;
    }

    public final Runnable getShowCard() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCardParams(priority=");
        sb.append(this.LIZ);
        sb.append(", interrupt=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
        sb.append(this.LIZJ.name());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public RequestCardParams(int i, boolean z, CardType cardType, Runnable showCard, Runnable hideCard) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(showCard, "showCard");
        Intrinsics.checkNotNullParameter(hideCard, "hideCard");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = cardType;
        this.LIZLLL = showCard;
        this.LJ = hideCard;
    }
}
