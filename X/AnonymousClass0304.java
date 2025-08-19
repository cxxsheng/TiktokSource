package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0304, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0304 {

    @SerializedName("urls")
    public final List<C964530b68> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0304) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0304) obj).LIZ);
    }

    public final int hashCode() {
        List<C964530b68> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadInfo(urls=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C964530b68> LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0304() {
        this(null);
    }

    public AnonymousClass0304(List<C964530b68> list) {
        this.LIZ = list;
    }
}
