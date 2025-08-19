package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXS {

    @SerializedName("slide_category")
    public final String LIZ;

    @SerializedName("panel_category_list")
    public final List<C435301fw> LIZIZ;

    @SerializedName("panel_category_params")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXS)) {
            return false;
        }
        C0CXS c0cxs = (C0CXS) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cxs.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C435301fw> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCameraEffectConfig(slideCategory=");
        sb.append(this.LIZ);
        sb.append(", panelCategoryList=");
        sb.append(this.LIZIZ);
        sb.append(", panelCategoryParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C435301fw> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0CXS() {
        this(null, null, null);
    }

    public C0CXS(String str, List<C435301fw> list, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
