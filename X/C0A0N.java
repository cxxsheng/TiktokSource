package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0N, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0N {

    @SerializedName("channel_name")
    public String LIZ;

    @SerializedName("channel_id")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A0N)) {
            return false;
        }
        C0A0N c0a0n = (C0A0N) obj;
        return Intrinsics.areEqual(this.LIZ, c0a0n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a0n.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelInfo(channelName=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0A0N() {
        this(null, null);
    }

    public C0A0N(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
