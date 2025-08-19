package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408260Fsr {

    @SerializedName("role_id_list")
    public final List<Long> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C408260Fsr) && Intrinsics.areEqual(this.LIZ, ((C408260Fsr) obj).LIZ);
    }

    public final int hashCode() {
        List<Long> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(roleIdList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408260Fsr() {
        this(null);
    }

    public C408260Fsr(List<Long> list) {
        this.LIZ = list;
    }
}
