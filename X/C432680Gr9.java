package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432680Gr9 {

    @SerializedName("fragments")
    public final List<C1113670eyg> LIZ;

    @SerializedName("align_mode")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C432680Gr9)) {
            return false;
        }
        C432680Gr9 c432680Gr9 = (C432680Gr9) obj;
        return Intrinsics.areEqual(this.LIZ, c432680Gr9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c432680Gr9.LIZIZ);
    }

    public final int hashCode() {
        List<C1113670eyg> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateExtra(fragments=");
        sb.append(this.LIZ);
        sb.append(", alignMode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C1113670eyg> LIZIZ() {
        return this.LIZ;
    }

    public C432680Gr9(List<C1113670eyg> list, String alignMode) {
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        this.LIZ = list;
        this.LIZIZ = alignMode;
    }
}
