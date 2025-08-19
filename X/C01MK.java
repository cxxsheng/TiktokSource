package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MK {

    @SerializedName("acks")
    public final List<C390601Wz> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MK) && Intrinsics.areEqual(this.LIZ, ((C01MK) obj).LIZ);
    }

    public final int hashCode() {
        List<C390601Wz> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorDotNoticeRequestList(acks=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01MK() {
        this(null);
    }

    public C01MK(List<C390601Wz> list) {
        this.LIZ = list;
    }
}
