package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320270CaE {

    @SerializedName("url")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C320270CaE) && Intrinsics.areEqual(this.LIZ, ((C320270CaE) obj).LIZ);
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
        sb.append("Feedback(url=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C320270CaE() {
        this(null);
    }

    public C320270CaE(String str) {
        this.LIZ = str;
    }
}
