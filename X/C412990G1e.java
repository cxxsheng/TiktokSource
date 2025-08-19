package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412990G1e {

    @SerializedName("from_user_id")
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    @SerializedName("comment_id")
    public final String LIZJ;

    @SerializedName("feed_view_state")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412990G1e)) {
            return false;
        }
        C412990G1e c412990G1e = (C412990G1e) obj;
        return Intrinsics.areEqual(this.LIZ, c412990G1e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412990G1e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412990G1e.LIZJ) && this.LIZLLL == c412990G1e.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionFeedMarkViewState(fromUid=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", cid=");
        sb.append(this.LIZJ);
        sb.append(", feedViewState=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public C412990G1e() {
        this("", "", "", 0);
    }

    public C412990G1e(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
