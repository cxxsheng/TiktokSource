package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01SF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SF {

    @SerializedName("feed")
    public final List<C01XA> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01SF) && Intrinsics.areEqual(this.LIZ, ((C01SF) obj).LIZ);
    }

    public final int hashCode() {
        List<C01XA> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionRequestData(feedList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01SF() {
        this(new ArrayList());
    }

    public C01SF(List<C01XA> list) {
        this.LIZ = list;
    }
}
