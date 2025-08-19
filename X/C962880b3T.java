package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962880b3T {

    @SerializedName("online")
    public final List<String> LIZ;

    @SerializedName("ppe")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962880b3T)) {
            return false;
        }
        C962880b3T c962880b3T = (C962880b3T) obj;
        return Intrinsics.areEqual(this.LIZ, c962880b3T.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962880b3T.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfirmDynamicUrl(online=");
        sb.append(this.LIZ);
        sb.append(", ppe=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C962880b3T(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
