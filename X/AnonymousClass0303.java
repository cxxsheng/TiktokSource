package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0303, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0303 {

    @SerializedName("infos")
    public final List<C609760Np5> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0303) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0303) obj).LIZ);
    }

    public final int hashCode() {
        List<C609760Np5> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowAuthorManagerInfoDTO(labelInfos=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C609760Np5> LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0303() {
        this(null);
    }

    public AnonymousClass0303(List<C609760Np5> list) {
        this.LIZ = list;
    }
}
