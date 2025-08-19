package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964830b6c {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("style")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964830b6c)) {
            return false;
        }
        C964830b6c c964830b6c = (C964830b6c) obj;
        return Intrinsics.areEqual(this.LIZ, c964830b6c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964830b6c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964830b6c.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachVerifyParams(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C964830b6c() {
        this(null, null, null);
    }

    public C964830b6c(String str, @MsgReachType String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
    }
}
