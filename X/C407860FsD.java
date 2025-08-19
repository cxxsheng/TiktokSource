package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407860FsD {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LIZJ;
    public final Long LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407860FsD)) {
            return false;
        }
        C407860FsD c407860FsD = (C407860FsD) obj;
        return Intrinsics.areEqual(this.LIZ, c407860FsD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407860FsD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407860FsD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407860FsD.LIZLLL) && Intrinsics.areEqual(this.LJ, c407860FsD.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Extra extra = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (extra == null ? 0 : extra.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyContentResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", timestamp=");
        sb.append(this.LIZLLL);
        sb.append(", logId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Extra LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C407860FsD() {
        this(null, null, null, Long.valueOf(System.currentTimeMillis()), null);
    }

    public C407860FsD(Integer num, String str, Extra extra, Long l, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = extra;
        this.LIZLLL = l;
        this.LJ = str2;
    }
}
