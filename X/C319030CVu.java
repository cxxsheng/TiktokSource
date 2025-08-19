package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319030CVu {

    @SerializedName("biz_event_type")
    public final Integer LIZ;

    @SerializedName("video_share_network_info")
    public final C0CW4 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319030CVu)) {
            return false;
        }
        C319030CVu c319030CVu = (C319030CVu) obj;
        return Intrinsics.areEqual(this.LIZ, c319030CVu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319030CVu.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C0CW4 c0cw4 = this.LIZIZ;
        return iHashCode + (c0cw4 != null ? c0cw4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendUserBizActionRequestBody(bizEventType=");
        sb.append(this.LIZ);
        sb.append(", videoShareRecommendGroup=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319030CVu() {
        this(null, null);
    }

    public C319030CVu(Integer num, C0CW4 c0cw4) {
        this.LIZ = num;
        this.LIZIZ = c0cw4;
    }
}
