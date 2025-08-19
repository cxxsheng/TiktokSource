package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPL {

    @SerializedName("ai_type")
    public final int LIZ;

    @SerializedName("cover_url")
    public List<String> LIZIZ;

    @SerializedName("updateTime")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GPL)) {
            return false;
        }
        C0GPL c0gpl = (C0GPL) obj;
        return this.LIZ == c0gpl.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gpl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gpl.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIRecordInfo(aiType=");
        sb.append(this.LIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", updateTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C0GPL(int i, List<String> coverUrl, Integer num) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.LIZ = i;
        this.LIZIZ = coverUrl;
        this.LIZJ = num;
    }
}
