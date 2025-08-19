package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C512701sQ {

    @SerializedName("icon_url")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C512701sQ) && Intrinsics.areEqual(this.LIZ, ((C512701sQ) obj).LIZ);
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
        sb.append("HeadInfo(iconUrl=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C512701sQ() {
        this(null);
    }

    public C512701sQ(String str) {
        this.LIZ = str;
    }
}
