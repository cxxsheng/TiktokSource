package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404180FmH implements InterfaceC404220FmL {

    @SerializedName("target_template")
    public final String LIZ;

    @SerializedName("custom_params")
    public final List<String> LIZIZ;

    @SerializedName("final_params")
    public final HashMap<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404180FmH)) {
            return false;
        }
        C404180FmH c404180FmH = (C404180FmH) obj;
        return Intrinsics.areEqual(this.LIZ, c404180FmH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404180FmH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404180FmH.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        HashMap<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaceTmplModel(targetTemplateName=");
        sb.append(this.LIZ);
        sb.append(", customParams=");
        sb.append(this.LIZIZ);
        sb.append(", finalParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC404320FmV
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404300FmT
    public final HashMap<String, Object> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC404300FmT
    public final List<String> getCustomParams() {
        return this.LIZIZ;
    }

    public C404180FmH(String str, List<String> list, HashMap<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
