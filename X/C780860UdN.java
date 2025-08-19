package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780860UdN {

    @SerializedName("anchor_type")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780860UdN)) {
            return false;
        }
        C780860UdN c780860UdN = (C780860UdN) obj;
        return this.LIZ == c780860UdN.LIZ && Intrinsics.areEqual(this.LIZIZ, c780860UdN.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorQueryAnchor(anchorType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780860UdN() {
        this(0, null);
    }

    public C780860UdN(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
