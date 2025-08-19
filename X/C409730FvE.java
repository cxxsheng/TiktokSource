package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409730FvE {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_message")
    public String LIZIZ;

    @SerializedName("material_list")
    public List<MaterialStruct> LIZJ;

    @SerializedName("has_more")
    public Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409730FvE)) {
            return false;
        }
        C409730FvE c409730FvE = (C409730FvE) obj;
        return Intrinsics.areEqual(this.LIZ, c409730FvE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409730FvE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409730FvE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409730FvE.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<MaterialStruct> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialSearchListResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", materialList=");
        sb.append(this.LIZJ);
        sb.append(", hasMore=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final List<MaterialStruct> LIZIZ() {
        return this.LIZJ;
    }

    public C409730FvE() {
        this(null, null, null, Boolean.FALSE);
    }

    public C409730FvE(Integer num, String str, List<MaterialStruct> list, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = bool;
    }
}
