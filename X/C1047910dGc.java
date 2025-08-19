package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047910dGc {

    @SerializedName("group_data")
    public C1046960dF5[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1047910dGc) && Intrinsics.areEqual(this.LIZ, ((C1047910dGc) obj).LIZ);
    }

    public final int hashCode() {
        C1046960dF5[] c1046960dF5Arr = this.LIZ;
        if (c1046960dF5Arr == null) {
            return 0;
        }
        return Arrays.hashCode(c1046960dF5Arr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtManagerConfigs(groups=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1046960dF5[] LIZ() {
        return this.LIZ;
    }

    public C1047910dGc() {
        this(new C1046960dF5[0]);
    }

    public final void LIZIZ(C1046960dF5[] c1046960dF5Arr) {
        this.LIZ = c1046960dF5Arr;
    }

    public C1047910dGc(C1046960dF5[] c1046960dF5Arr) {
        this.LIZ = c1046960dF5Arr;
    }
}
