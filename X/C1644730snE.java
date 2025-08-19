package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644730snE {
    public final ILiteGiftProtocol LIZ;
    public final int LIZIZ;
    public final DataCenter LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1644730snE)) {
            return false;
        }
        C1644730snE c1644730snE = (C1644730snE) obj;
        return Intrinsics.areEqual(this.LIZ, c1644730snE.LIZ) && this.LIZIZ == c1644730snE.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1644730snE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1644730snE.LIZLLL);
    }

    public final int hashCode() {
        ILiteGiftProtocol iLiteGiftProtocol = this.LIZ;
        return ((((((iLiteGiftProtocol == null ? 0 : iLiteGiftProtocol.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftTransactionInfo(currentGift=");
        sb.append(this.LIZ);
        sb.append(", sendGiftCount=");
        sb.append(this.LIZIZ);
        sb.append(", dataCenter=");
        sb.append(this.LIZJ);
        sb.append(", transactionId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1644730snE(IGift iGift, int i, DataCenter dataCenter, String transactionId) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.LIZ = iGift;
        this.LIZIZ = i;
        this.LIZJ = dataCenter;
        this.LIZLLL = transactionId;
    }
}
