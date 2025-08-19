package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15rO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20692715rO {

    @SerializedName("left_text")
    public final String LIZ;

    @SerializedName("right_text")
    public final String LIZIZ;

    @SerializedName("duration_ms")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20692715rO)) {
            return false;
        }
        C20692715rO c20692715rO = (C20692715rO) obj;
        return Intrinsics.areEqual(this.LIZ, c20692715rO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20692715rO.LIZIZ) && this.LIZJ == c20692715rO.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareProfileLinkSnackBarConfig(leftText=");
        sb.append(this.LIZ);
        sb.append(", rightText=");
        sb.append(this.LIZIZ);
        sb.append(", durationMS=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C20692715rO() {
        this("快捷分享主页链接给朋友", "复制链接", 5000L);
    }

    public C20692715rO(String str, String str2, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
    }
}
