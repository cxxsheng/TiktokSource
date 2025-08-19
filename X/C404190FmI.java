package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404190FmI implements InterfaceC404300FmT {

    @SerializedName("custom_params")
    public final List<String> LIZ;

    @SerializedName("final_params")
    public final HashMap<String, Object> LIZIZ;

    @SerializedName("is_origin_image")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404190FmI)) {
            return false;
        }
        C404190FmI c404190FmI = (C404190FmI) obj;
        return Intrinsics.areEqual(this.LIZ, c404190FmI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404190FmI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404190FmI.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        HashMap<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TmplModel(customParams=");
        sb.append(this.LIZ);
        sb.append(", finalParams=");
        sb.append(this.LIZIZ);
        sb.append(", isOriginImage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC404300FmT
    public final HashMap<String, Object> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC404300FmT
    public final List<String> getCustomParams() {
        return this.LIZ;
    }

    public C404190FmI() {
        this(null, null, null);
    }

    public static C404190FmI LIZ(C404190FmI c404190FmI, HashMap map) {
        return new C404190FmI(c404190FmI.LIZ, map, c404190FmI.LIZJ);
    }

    public C404190FmI(List<String> list, HashMap<String, Object> map, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = bool;
    }
}
