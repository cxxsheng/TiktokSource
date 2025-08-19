package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2032107qu {

    @SerializedName("biz_code")
    public final String LIZ;

    @SerializedName("config_list")
    public final List<C442101h2> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2032107qu)) {
            return false;
        }
        C2032107qu c2032107qu = (C2032107qu) obj;
        return Intrinsics.areEqual(this.LIZ, c2032107qu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2032107qu.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C442101h2> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFullPageBizSettingConfig(bizCode=");
        sb.append(this.LIZ);
        sb.append(", matchConfigList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C442101h2> LIZIZ() {
        return this.LIZIZ;
    }

    public C2032107qu() {
        this(null, new ArrayList());
    }

    public C2032107qu(String str, List<C442101h2> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
