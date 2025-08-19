package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01L4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L4 {

    @SerializedName("convert_params")
    public final List<Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01L4) && Intrinsics.areEqual(this.LIZ, ((C01L4) obj).LIZ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchResourceUrlRequestBody(convertParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01L4() {
        this(new ArrayList());
    }

    public C01L4(List<Object> list) {
        this.LIZ = list;
    }
}
