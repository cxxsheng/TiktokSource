package X;

import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXO {

    @SerializedName("preload_cards")
    public List<ECPreloadConfigItemV3> LIZ;

    @SerializedName("preload_scene")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXO)) {
            return false;
        }
        C0CXO c0cxo = (C0CXO) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxo.LIZIZ);
    }

    public final int hashCode() {
        List<ECPreloadConfigItemV3> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxCardPreCreateInnerConfig(preloadTemplateConfig=");
        sb.append(this.LIZ);
        sb.append(", preloadScene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CXO() {
        this(null, null);
    }

    public C0CXO(List<ECPreloadConfigItemV3> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
