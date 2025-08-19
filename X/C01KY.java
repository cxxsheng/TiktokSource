package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KY {

    @SerializedName("async_decode_cards")
    public List<ECHybridLynxPreDecodeConfigDTO> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01KY) && Intrinsics.areEqual(this.LIZ, ((C01KY) obj).LIZ);
    }

    public final int hashCode() {
        List<ECHybridLynxPreDecodeConfigDTO> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxCardPreDecodeConfig(async_decode_cards=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECHybridLynxPreDecodeConfigDTO> LIZ() {
        return this.LIZ;
    }

    public C01KY() {
        this(null);
    }

    public C01KY(List<ECHybridLynxPreDecodeConfigDTO> list) {
        this.LIZ = list;
    }
}
