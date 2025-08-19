package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ueh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781680Ueh {

    @SerializedName("anchor_type")
    public int LIZ;

    @SerializedName("item_id")
    public String LIZIZ;

    @SerializedName("anchor")
    public C780860UdN LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C1029610cn6 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781680Ueh)) {
            return false;
        }
        C781680Ueh c781680Ueh = (C781680Ueh) obj;
        return this.LIZ == c781680Ueh.LIZ && Intrinsics.areEqual(this.LIZIZ, c781680Ueh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781680Ueh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781680Ueh.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C780860UdN c780860UdN = this.LIZJ;
        int iHashCode2 = (iHashCode + (c780860UdN == null ? 0 : c780860UdN.hashCode())) * 31;
        C1029610cn6 c1029610cn6 = this.LIZLLL;
        return iHashCode2 + (c1029610cn6 != null ? c1029610cn6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorQueryItem(anchorType=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", anchor=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781680Ueh() {
        this(0, null, null, null);
    }

    public C781680Ueh(int i, String str, C780860UdN c780860UdN, C1029610cn6 c1029610cn6) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c780860UdN;
        this.LIZLLL = c1029610cn6;
    }
}
