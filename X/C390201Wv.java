package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390201Wv {

    @SerializedName("ref_idxs")
    public List<? extends Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C390201Wv) && Intrinsics.areEqual(this.LIZ, ((C390201Wv) obj).LIZ);
    }

    public final int hashCode() {
        List<? extends Object> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ref(refIdxs=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390201Wv() {
        this(null);
    }

    public C390201Wv(List<? extends Object> list) {
        this.LIZ = list;
    }
}
