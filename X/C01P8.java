package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P8 {

    @SerializedName("high_risk_cid")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01P8) && Intrinsics.areEqual(this.LIZ, ((C01P8) obj).LIZ);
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
        sb.append("GlobalDefinition(highRiskCIdList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C01P8() {
        this(null);
    }

    public C01P8(List<String> list) {
        this.LIZ = list;
    }
}
