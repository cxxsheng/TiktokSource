package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MG {

    @SerializedName("match_config")
    public final List<C2032107qu> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MG) && Intrinsics.areEqual(this.LIZ, ((C01MG) obj).LIZ);
    }

    public final int hashCode() {
        List<C2032107qu> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFullPageSettingModel(bizConfigList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2032107qu> LIZ() {
        return this.LIZ;
    }

    public C01MG() {
        this(new ArrayList());
    }

    public C01MG(List<C2032107qu> list) {
        this.LIZ = list;
    }
}
