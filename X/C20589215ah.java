package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20589215ah {

    @SerializedName("share_title")
    public final String LIZ;

    @SerializedName("share_content")
    public final String LIZIZ;

    @SerializedName("rank_type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20589215ah)) {
            return false;
        }
        C20589215ah c20589215ah = (C20589215ah) obj;
        return Intrinsics.areEqual(this.LIZ, c20589215ah.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20589215ah.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20589215ah.LIZJ);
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
        sb.append("CommentShareInfoStruct(shareTitle=");
        sb.append(this.LIZ);
        sb.append(", shareContent=");
        sb.append(this.LIZIZ);
        sb.append(", rankType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C20589215ah() {
        this(null, null, null);
    }

    public C20589215ah(String str, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
    }
}
