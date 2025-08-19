package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896080Yyp {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("cdn_download_timeout")
    public final long LIZIZ;

    @SerializedName("enable_card_filter")
    public final Integer LIZJ;

    @SerializedName("card_filter_whitelist")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C896080Yyp)) {
            return false;
        }
        C896080Yyp c896080Yyp = (C896080Yyp) obj;
        return this.LIZ == c896080Yyp.LIZ && this.LIZIZ == c896080Yyp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c896080Yyp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c896080Yyp.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConf(enable=");
        sb.append(this.LIZ);
        sb.append(", cdnDownloadTimeout=");
        sb.append(this.LIZIZ);
        sb.append(", enableCardFilter=");
        sb.append(this.LIZJ);
        sb.append(", cardFilterWhitelist=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public C896080Yyp() {
        this(1, 0L, 0, null);
    }

    public C896080Yyp(int i, long j, Integer num, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = num;
        this.LIZLLL = list;
    }
}
