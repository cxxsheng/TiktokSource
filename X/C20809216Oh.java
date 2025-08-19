package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20809216Oh {

    @SerializedName("v1SchemaList")
    public final List<String> LIZ;

    @SerializedName("v2SchemaList")
    public final List<String> LIZIZ;

    @SerializedName("usingNewUpdateApi")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20809216Oh)) {
            return false;
        }
        C20809216Oh c20809216Oh = (C20809216Oh) obj;
        return Intrinsics.areEqual(this.LIZ, c20809216Oh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20809216Oh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20809216Oh.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadV2Config(v1SchemaList=");
        sb.append(this.LIZ);
        sb.append(", v2SchemaList=");
        sb.append(this.LIZIZ);
        sb.append(", usingNewUpdateApi=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C20809216Oh() {
        this(null, null, null);
    }

    public C20809216Oh(List<String> list, List<String> list2, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = bool;
    }
}
