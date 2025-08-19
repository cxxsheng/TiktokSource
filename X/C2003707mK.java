package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003707mK {

    @SerializedName("app_info_not_allow_field_list")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2003707mK) && Intrinsics.areEqual(this.LIZ, ((C2003707mK) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifBridgeSettings(appInfoNotAllowFieldList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2003707mK() {
        this(null);
    }

    public C2003707mK(List<String> list) {
        this.LIZ = list;
    }
}
