package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ge7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341321Ge7 {

    @SerializedName("CardRawData")
    public final C2343141Gh3 LIZ;

    @SerializedName("ControlData")
    public final C2343441GhX LIZIZ;

    @SerializedName("StickerData")
    public final C953050anc LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341321Ge7)) {
            return false;
        }
        C2341321Ge7 c2341321Ge7 = (C2341321Ge7) obj;
        return Intrinsics.areEqual(this.LIZ, c2341321Ge7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341321Ge7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341321Ge7.LIZJ);
    }

    public final int hashCode() {
        C2343141Gh3 c2343141Gh3 = this.LIZ;
        int iHashCode = (c2343141Gh3 == null ? 0 : c2343141Gh3.hashCode()) * 31;
        C2343441GhX c2343441GhX = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2343441GhX == null ? 0 : c2343441GhX.hashCode())) * 31;
        C953050anc c953050anc = this.LIZJ;
        return iHashCode2 + (c953050anc != null ? c953050anc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseCardInfo(cardRawData=");
        sb.append(this.LIZ);
        sb.append(", controlData=");
        sb.append(this.LIZIZ);
        sb.append(", stickerData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2343141Gh3 LIZ() {
        return this.LIZ;
    }

    public final C2343441GhX LIZIZ() {
        return this.LIZIZ;
    }

    public final C953050anc LIZJ() {
        return this.LIZJ;
    }

    public C2341321Ge7() {
        this(null, null, null);
    }

    public C2341321Ge7(C2343141Gh3 c2343141Gh3, C2343441GhX c2343441GhX, C953050anc c953050anc) {
        this.LIZ = c2343141Gh3;
        this.LIZIZ = c2343441GhX;
        this.LIZJ = c953050anc;
    }
}
