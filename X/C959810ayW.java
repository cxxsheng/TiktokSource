package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959810ayW {

    @SerializedName("activity")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TOPIC)
    public final String LIZIZ;

    @SerializedName("body")
    public final C959800ayV LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959810ayW)) {
            return false;
        }
        C959810ayW c959810ayW = (C959810ayW) obj;
        return Intrinsics.areEqual(this.LIZ, c959810ayW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959810ayW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c959810ayW.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C959800ayV c959800ayV = this.LIZJ;
        return iHashCode2 + (c959800ayV != null ? c959800ayV.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionTriggerRequest(activityId=");
        sb.append(this.LIZ);
        sb.append(", topic=");
        sb.append(this.LIZIZ);
        sb.append(", taskToken=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C959810ayW() {
        this("", "", null);
    }

    public C959810ayW(String str, String str2, C959800ayV c959800ayV) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c959800ayV;
    }
}
