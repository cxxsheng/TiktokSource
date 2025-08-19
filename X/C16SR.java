package X;

import com.bytedance.locallife.common.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SR {

    @SerializedName("bubble_icon")
    public final C02I4 LIZ;

    @SerializedName("bubble_status_text_map")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZIZ;

    @SerializedName("bubble_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16SR)) {
            return false;
        }
        C16SR c16sr = (C16SR) obj;
        return Intrinsics.areEqual(this.LIZ, c16sr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16sr.LIZJ);
    }

    public final int hashCode() {
        C02I4 c02i4 = this.LIZ;
        int iHashCode = (c02i4 == null ? 0 : c02i4.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponShareBubbleInfo(bubbleIcon=");
        sb.append(this.LIZ);
        sb.append(", bubbleStatusTextMap=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C16SR() {
        this(null, null, null);
    }

    public C16SR(C02I4 c02i4, String str, String str2) {
        this.LIZ = c02i4;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
