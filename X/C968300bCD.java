package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968300bCD {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968300bCD)) {
            return false;
        }
        C968300bCD c968300bCD = (C968300bCD) obj;
        return Intrinsics.areEqual(this.LIZ, c968300bCD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968300bCD.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C968300bCD() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaskData(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968300bCD(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
