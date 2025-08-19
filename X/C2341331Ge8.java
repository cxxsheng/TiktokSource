package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ge8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341331Ge8 {

    @SerializedName("CardRawData")
    public final C2343151Gh4 LIZ;

    @SerializedName("ControlData")
    public final C2343451GhY LIZIZ;

    @SerializedName("StickerData")
    public final C953060and LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341331Ge8)) {
            return false;
        }
        C2341331Ge8 c2341331Ge8 = (C2341331Ge8) obj;
        return Intrinsics.areEqual(this.LIZ, c2341331Ge8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341331Ge8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341331Ge8.LIZJ);
    }

    public final int hashCode() {
        C2343151Gh4 c2343151Gh4 = this.LIZ;
        int iHashCode = (c2343151Gh4 == null ? 0 : c2343151Gh4.hashCode()) * 31;
        C2343451GhY c2343451GhY = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2343451GhY == null ? 0 : c2343451GhY.hashCode())) * 31;
        C953060and c953060and = this.LIZJ;
        return iHashCode2 + (c953060and != null ? c953060and.hashCode() : 0);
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

    public final C2343151Gh4 LIZ() {
        return this.LIZ;
    }

    public final C2343451GhY LIZIZ() {
        return this.LIZIZ;
    }

    public final C953060and LIZJ() {
        return this.LIZJ;
    }

    public C2341331Ge8() {
        this(null, null, null);
    }

    public C2341331Ge8(C2343151Gh4 c2343151Gh4, C2343451GhY c2343451GhY, C953060and c953060and) {
        this.LIZ = c2343151Gh4;
        this.LIZIZ = c2343451GhY;
        this.LIZJ = c953060and;
    }
}
