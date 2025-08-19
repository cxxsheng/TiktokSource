package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CI, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CI {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("group_id")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("cover")
    public final String LIZLLL;

    @SerializedName("jump_url")
    public final String LJ;

    @SerializedName("progress")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10CI)) {
            return false;
        }
        C10CI c10ci = (C10CI) obj;
        return Intrinsics.areEqual(this.LIZ, c10ci.LIZ) && this.LIZIZ == c10ci.LIZIZ && Intrinsics.areEqual(this.LIZJ, c10ci.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ci.LIZLLL) && Intrinsics.areEqual(this.LJ, c10ci.LJ) && Intrinsics.areEqual(this.LJFF, c10ci.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardExtraInfo(id=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", cover=");
        sb.append(this.LIZLLL);
        sb.append(", jumpUrl=");
        sb.append(this.LJ);
        sb.append(", progress=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C10CI() {
        this(null, 0, null, null, null, null);
    }

    public C10CI(String str, int i, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = num;
    }
}
