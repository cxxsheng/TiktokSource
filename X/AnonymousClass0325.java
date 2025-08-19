package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0325, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0325 {

    @SerializedName("suitable_tabs")
    public final List<C2162408Sl> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0325) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0325) obj).LIZ);
    }

    public final int hashCode() {
        List<C2162408Sl> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideButtonResq(suitableTabs=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0325() {
        this(null);
    }

    public AnonymousClass0325(List<C2162408Sl> list) {
        this.LIZ = list;
    }
}
