package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194849114y {

    @SerializedName("smart_phone")
    public C194846114v LIZ;

    @SerializedName("chat")
    public C194846114v LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194849114y)) {
            return false;
        }
        C194849114y c194849114y = (C194849114y) obj;
        return Intrinsics.areEqual(this.LIZ, c194849114y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c194849114y.LIZIZ);
    }

    public final int hashCode() {
        C194846114v c194846114v = this.LIZ;
        int iHashCode = (c194846114v == null ? 0 : c194846114v.hashCode()) * 31;
        C194846114v c194846114v2 = this.LIZIZ;
        return iHashCode + (c194846114v2 != null ? c194846114v2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmChainScenes(smartPhoneConfig=");
        sb.append(this.LIZ);
        sb.append(", chatConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C194846114v LIZ() {
        return this.LIZIZ;
    }

    public final C194846114v LIZIZ() {
        return this.LIZ;
    }

    public C194849114y() {
        this(null, null);
    }

    public C194849114y(C194846114v c194846114v, C194846114v c194846114v2) {
        this.LIZ = c194846114v;
        this.LIZIZ = c194846114v2;
    }
}
