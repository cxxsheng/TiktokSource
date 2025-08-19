package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394101Yi {

    @SerializedName("tab_id")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C394101Yi) && Intrinsics.areEqual(this.LIZ, ((C394101Yi) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SortListConfigItem(tabId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C394101Yi() {
        this(null);
    }

    public C394101Yi(String str) {
        this.LIZ = str;
    }
}
