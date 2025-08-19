package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319750CYo {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("enable_fix")
    public final Boolean LIZIZ;

    @SerializedName("msg_fold_item_configs")
    public final List<C785040Uk7> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319750CYo)) {
            return false;
        }
        C319750CYo c319750CYo = (C319750CYo) obj;
        return Intrinsics.areEqual(this.LIZ, c319750CYo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319750CYo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319750CYo.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C785040Uk7> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldMsgRootConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableFix=");
        sb.append(this.LIZIZ);
        sb.append(", msgFoldItemConfigs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C785040Uk7> LIZJ() {
        return this.LIZJ;
    }

    public C319750CYo() {
        this(Boolean.FALSE, Boolean.FALSE, null);
    }

    public C319750CYo(Boolean bool, Boolean bool2, List<C785040Uk7> list) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = list;
    }
}
