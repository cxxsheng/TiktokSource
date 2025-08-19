package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2124608Dx {

    @SerializedName("aweme_detail")
    public Aweme LIZ;

    @SerializedName("status_code")
    public Integer LIZIZ;

    @SerializedName("status_msg")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2124608Dx)) {
            return false;
        }
        C2124608Dx c2124608Dx = (C2124608Dx) obj;
        return Intrinsics.areEqual(this.LIZ, c2124608Dx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2124608Dx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2124608Dx.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentAwemeDetailResponse(aweme=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C2124608Dx() {
        this(null, null, null);
    }

    public C2124608Dx(Aweme aweme, Integer num, String str) {
        this.LIZ = aweme;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
