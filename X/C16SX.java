package X;

import com.bytedance.locallife.common.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SX {

    @SerializedName("status_text_map")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZ;

    @SerializedName("background_icon")
    public final C02I6 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16SX)) {
            return false;
        }
        C16SX c16sx = (C16SX) obj;
        return Intrinsics.areEqual(this.LIZ, c16sx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sx.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C02I6 c02i6 = this.LIZIZ;
        return iHashCode + (c02i6 != null ? c02i6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponShareTagInfo(statusTextMap=");
        sb.append(this.LIZ);
        sb.append(", backgroundIcon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C16SX() {
        this(null, null);
    }

    public C16SX(String str, C02I6 c02i6) {
        this.LIZ = str;
        this.LIZIZ = c02i6;
    }
}
