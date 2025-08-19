package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01y5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C547801y5 {

    @SerializedName("word")
    public final List<C958790aws> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C547801y5) && Intrinsics.areEqual(this.LIZ, ((C547801y5) obj).LIZ);
    }

    public final int hashCode() {
        List<C958790aws> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockWordGetResponse(words=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C958790aws> LIZ() {
        return this.LIZ;
    }

    public C547801y5(List<C958790aws> list) {
        this.LIZ = list;
    }
}
