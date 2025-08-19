package X;

import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ar5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279760Ar5 {

    @SerializedName("tag_info")
    public final Map<String, ECWindowTagListDTO> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C279760Ar5) && Intrinsics.areEqual(this.LIZ, ((C279760Ar5) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, ECWindowTagListDTO> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowProductRefreshInfo(tagListMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, ECWindowTagListDTO> LIZ() {
        return this.LIZ;
    }

    public C279760Ar5(Map<String, ECWindowTagListDTO> map) {
        this.LIZ = map;
    }
}
