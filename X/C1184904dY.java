package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1184904dY {

    @SerializedName("from_user_id")
    public final String LIZ;

    @SerializedName("comment_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1184904dY)) {
            return false;
        }
        C1184904dY c1184904dY = (C1184904dY) obj;
        return Intrinsics.areEqual(this.LIZ, c1184904dY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1184904dY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionFeedMarkComment(uid=");
        sb.append(this.LIZ);
        sb.append(", cid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1184904dY() {
        this("", "");
    }

    public C1184904dY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
