package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B22, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B22 {

    @SerializedName("data")
    public final C0B21 LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final FeedExtra LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0B22)) {
            return false;
        }
        C0B22 c0b22 = (C0B22) obj;
        return Intrinsics.areEqual(this.LIZ, c0b22.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0b22.LIZIZ);
    }

    public final int hashCode() {
        C0B21 c0b21 = this.LIZ;
        int iHashCode = (c0b21 == null ? 0 : c0b21.hashCode()) * 31;
        FeedExtra feedExtra = this.LIZIZ;
        return iHashCode + (feedExtra != null ? feedExtra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedInnerCardResponse(feedInnerCardData=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0B21 LIZ() {
        return this.LIZ;
    }

    public C0B22() {
        this(null, null);
    }

    public C0B22(C0B21 c0b21, FeedExtra feedExtra) {
        this.LIZ = c0b21;
        this.LIZIZ = feedExtra;
    }
}
