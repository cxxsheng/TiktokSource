package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VND, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VND {

    @SerializedName("ticket")
    public final String LIZ;

    @SerializedName("error_code")
    public final Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VND)) {
            return false;
        }
        C0VND c0vnd = (C0VND) obj;
        return Intrinsics.areEqual(this.LIZ, c0vnd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vnd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vnd.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(ticket=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorDescription=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0VND() {
        this(null, null, null);
    }

    public C0VND(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
