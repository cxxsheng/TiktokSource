package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409710FvC {

    @SerializedName("template_list")
    public List<MaterialStruct> LIZ;

    @SerializedName("cursor")
    public Long LIZIZ;

    @SerializedName("has_more")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409710FvC)) {
            return false;
        }
        C409710FvC c409710FvC = (C409710FvC) obj;
        return Intrinsics.areEqual(this.LIZ, c409710FvC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409710FvC.LIZIZ) && this.LIZJ == c409710FvC.LIZJ;
    }

    public final int hashCode() {
        List<MaterialStruct> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.LIZIZ;
        return ((iHashCode + (l != null ? l.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateListResponse(materialList=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final List<MaterialStruct> LIZJ() {
        return this.LIZ;
    }

    public C409710FvC() {
        this(null, null, 0);
    }

    public final void LIZLLL(int i) {
        this.LIZJ = i;
    }

    public final void LJ(List<MaterialStruct> list) {
        this.LIZ = list;
    }

    public C409710FvC(List<MaterialStruct> list, Long l, int i) {
        this.LIZ = list;
        this.LIZIZ = l;
        this.LIZJ = i;
    }
}
