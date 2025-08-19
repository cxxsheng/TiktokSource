package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2176308Xu {

    @SerializedName("aweme_title")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2176308Xu) && Intrinsics.areEqual(this.LIZ, ((C2176308Xu) obj).LIZ);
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
        sb.append("PoiDetailGridVideoTitleData(title=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2176308Xu() {
        this(null);
    }

    public C2176308Xu(String str) {
        this.LIZ = str;
    }
}
