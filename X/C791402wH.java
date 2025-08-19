package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C791402wH {

    @SerializedName("bcm_pages")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C791402wH) && Intrinsics.areEqual(this.LIZ, ((C791402wH) obj).LIZ);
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
        sb.append("BcmConfig(bcmPages=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C791402wH() {
        this(null);
    }

    public C791402wH(List<String> list) {
        this.LIZ = list;
    }
}
