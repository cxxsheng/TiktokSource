package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404650Fn2 {

    @SerializedName("policy")
    public final List<C1291900jc9> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C404650Fn2) && Intrinsics.areEqual(this.LIZ, ((C404650Fn2) obj).LIZ);
    }

    public final int hashCode() {
        List<C1291900jc9> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryPolicyList(policyList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1291900jc9> LIZ() {
        return this.LIZ;
    }

    public C404650Fn2() {
        this(null);
    }

    public C404650Fn2(List<C1291900jc9> list) {
        this.LIZ = list;
    }
}
