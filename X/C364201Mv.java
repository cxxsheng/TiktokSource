package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364201Mv {

    @SerializedName("recovery_status_code_list")
    public final List<Integer> LIZ;

    @SerializedName("recovery_error_code_list")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C364201Mv)) {
            return false;
        }
        C364201Mv c364201Mv = (C364201Mv) obj;
        return Intrinsics.areEqual(this.LIZ, c364201Mv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c364201Mv.LIZIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoImmediateRecoveryConfig(recoveryStatusCodeList=");
        sb.append(this.LIZ);
        sb.append(", recoveryErrorCodeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public C364201Mv() {
        this(null, null);
    }

    public C364201Mv(List<Integer> list, List<Integer> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
