package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777330UUm {

    @SerializedName("doc_id")
    public String LIZ;

    @SerializedName("rank")
    public Integer LIZIZ;

    @SerializedName("need_render")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777330UUm)) {
            return false;
        }
        C777330UUm c777330UUm = (C777330UUm) obj;
        return Intrinsics.areEqual(this.LIZ, c777330UUm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777330UUm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777330UUm.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderCardInfo(docId=");
        sb.append(this.LIZ);
        sb.append(", rank=");
        sb.append(this.LIZIZ);
        sb.append(", needRender=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C777330UUm() {
        this(null, null, null);
    }

    public C777330UUm(String str, Integer num, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = bool;
    }
}
