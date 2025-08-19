package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C781902uk {

    @SerializedName("lynx_fallback_scenes")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C781902uk) && Intrinsics.areEqual(this.LIZ, ((C781902uk) obj).LIZ);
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
        sb.append("DCardFallbackSettings(fallbackScenes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C781902uk() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C781902uk(List<String> list) {
        this.LIZ = list;
    }
}
