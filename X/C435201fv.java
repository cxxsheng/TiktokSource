package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C435201fv {

    @SerializedName("key")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C435201fv)) {
            return false;
        }
        C435201fv c435201fv = (C435201fv) obj;
        return Intrinsics.areEqual(this.LIZ, c435201fv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c435201fv.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestChannelItem(channelKey=");
        sb.append(this.LIZ);
        sb.append(", channelTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C435201fv() {
        this(null, null);
    }

    public C435201fv(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
