package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2075507xu {

    @SerializedName("colors")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2075507xu) && Intrinsics.areEqual(this.LIZ, ((C2075507xu) obj).LIZ);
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
        sb.append("SocialTextBackgroundConfig(colors=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2075507xu() {
        this(null);
    }

    public C2075507xu(List<String> list) {
        this.LIZ = list;
    }
}
