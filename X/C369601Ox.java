package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369601Ox {

    @SerializedName("url")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C369601Ox) && Intrinsics.areEqual(this.LIZ, ((C369601Ox) obj).LIZ);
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
        sb.append("ArrowIconStyle(url=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C369601Ox(String str) {
        this.LIZ = str;
    }
}
