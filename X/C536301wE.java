package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536301wE {

    @SerializedName("black_list")
    public final List<Long> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C536301wE) && Intrinsics.areEqual(this.LIZ, ((C536301wE) obj).LIZ);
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
        sb.append("ProfileLikeToCollectSettingBean(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> LIZ() {
        return this.LIZ;
    }

    public C536301wE() {
        this(null);
    }

    public C536301wE(List<Long> list) {
        this.LIZ = list;
    }
}
