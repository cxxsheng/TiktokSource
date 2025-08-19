package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320260CaD {

    @SerializedName("url")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C320260CaD) && Intrinsics.areEqual(this.LIZ, ((C320260CaD) obj).LIZ);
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

    public C320260CaD() {
        this(null);
    }

    public C320260CaD(String str) {
        this.LIZ = str;
    }
}
