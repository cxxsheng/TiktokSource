package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SY {

    @SerializedName("status_text_map")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZ;

    @SerializedName("background_icon")
    public final C02I7 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16SY)) {
            return false;
        }
        C16SY c16sy = (C16SY) obj;
        return Intrinsics.areEqual(this.LIZ, c16sy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C02I7 c02i7 = this.LIZIZ;
        return iHashCode + (c02i7 != null ? c02i7.hashCode() : 0);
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

    public C16SY() {
        this(null, null);
    }

    public C16SY(String str, C02I7 c02i7) {
        this.LIZ = str;
        this.LIZIZ = c02i7;
    }
}
