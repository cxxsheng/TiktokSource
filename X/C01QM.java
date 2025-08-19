package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QM {

    @SerializedName("verify_mode")
    public final int LIZ;

    @SerializedName("param_limit_policy")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01QM)) {
            return false;
        }
        C01QM c01qm = (C01QM) obj;
        return this.LIZ == c01qm.LIZ && Intrinsics.areEqual(this.LIZIZ, c01qm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECStoreJsbPolicyUnit(verifyMode=");
        sb.append(this.LIZ);
        sb.append(", paramLimitPolicy=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C01QM() {
        this(0, null);
    }

    public C01QM(int i, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
