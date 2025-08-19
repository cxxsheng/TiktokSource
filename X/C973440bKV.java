package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973440bKV {

    @SerializedName("dito_data")
    public final C975320bNX LIZ;

    @SerializedName("received_card_num")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973440bKV)) {
            return false;
        }
        C973440bKV c973440bKV = (C973440bKV) obj;
        return Intrinsics.areEqual(this.LIZ, c973440bKV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973440bKV.LIZIZ);
    }

    public final int hashCode() {
        C975320bNX c975320bNX = this.LIZ;
        int iHashCode = (c975320bNX == null ? 0 : c975320bNX.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSaasNodeData(ditoData=");
        sb.append(this.LIZ);
        sb.append(", receivedCardNum=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C975320bNX LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C973440bKV() {
        this(null, null);
    }

    public C973440bKV(C975320bNX c975320bNX, Integer num) {
        this.LIZ = c975320bNX;
        this.LIZIZ = num;
    }
}
