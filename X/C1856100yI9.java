package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yI9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856100yI9 {

    @SerializedName("title_text")
    public final String LIZ;

    @SerializedName("btn_text")
    public final String LIZIZ;

    @SerializedName("max_show_time")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856100yI9)) {
            return false;
        }
        C1856100yI9 c1856100yI9 = (C1856100yI9) obj;
        return Intrinsics.areEqual(this.LIZ, c1856100yI9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1856100yI9.LIZIZ) && this.LIZJ == c1856100yI9.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentivePrivateChatAcceptBannerConfig(titleText=");
        sb.append(this.LIZ);
        sb.append(", btnText=");
        sb.append(this.LIZIZ);
        sb.append(", maxShowTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1856100yI9() {
        this(null, null, 3);
    }

    public C1856100yI9(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
