package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NF {

    @SerializedName("exit_network_info")
    public final List<C0CW4> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NF) && Intrinsics.areEqual(this.LIZ, ((C01NF) obj).LIZ);
    }

    public final int hashCode() {
        List<C0CW4> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendUserBizActionResponse(exitInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0CW4> LIZ() {
        return this.LIZ;
    }

    public C01NF() {
        this(null);
    }

    public C01NF(List<C0CW4> list) {
        this.LIZ = list;
    }
}
