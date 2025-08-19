package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A97, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A97 {

    @SerializedName("user_type")
    public final int LIZ;

    @SerializedName("index")
    public final int LIZIZ;

    @SerializedName("user_id")
    public final long LIZJ;

    @SerializedName(Constants.APP_ID)
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A97)) {
            return false;
        }
        C0A97 c0a97 = (C0A97) obj;
        return this.LIZ == c0a97.LIZ && this.LIZIZ == c0a97.LIZIZ && this.LIZJ == c0a97.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0a97.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZLLL;
        return i2 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialGetPreciseUserInfoRequest(userType=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(", appId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A97() {
        this(4, 0, -1L, null);
    }

    public C0A97(int i, int i2, long j, Integer num) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = num;
    }
}
