package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363050E5c {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final DownLinkData LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C363050E5c) && Intrinsics.areEqual(this.LIZ, ((C363050E5c) obj).LIZ);
    }

    public final int hashCode() {
        DownLinkData downLinkData = this.LIZ;
        if (downLinkData == null) {
            return 0;
        }
        return downLinkData.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongLinkProtocolData(content=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DownLinkData LIZ() {
        return this.LIZ;
    }

    public C363050E5c() {
        this(null);
    }

    public C363050E5c(DownLinkData downLinkData) {
        this.LIZ = downLinkData;
    }
}
