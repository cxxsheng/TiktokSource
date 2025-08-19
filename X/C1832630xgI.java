package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832630xgI {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("default_value")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832630xgI)) {
            return false;
        }
        C1832630xgI c1832630xgI = (C1832630xgI) obj;
        return Intrinsics.areEqual(this.LIZ, c1832630xgI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832630xgI.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckItemInfo(title=");
        sb.append(this.LIZ);
        sb.append(", default=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1832630xgI() {
        this(null, null);
    }

    public C1832630xgI(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
