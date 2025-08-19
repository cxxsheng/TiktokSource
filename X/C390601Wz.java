package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390601Wz {

    @SerializedName("anchor_type")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390601Wz)) {
            return false;
        }
        C390601Wz c390601Wz = (C390601Wz) obj;
        return Intrinsics.areEqual(this.LIZ, c390601Wz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390601Wz.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorDotNoticeRequest(anchorType=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390601Wz() {
        this(null, null);
    }

    public C390601Wz(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
