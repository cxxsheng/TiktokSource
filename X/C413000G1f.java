package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413000G1f {

    @SerializedName("from_user_id")
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C413000G1f)) {
            return false;
        }
        C413000G1f c413000G1f = (C413000G1f) obj;
        return Intrinsics.areEqual(this.LIZ, c413000G1f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c413000G1f.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionFeedMark(uid=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C413000G1f() {
        this(null, null);
    }

    public C413000G1f(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
