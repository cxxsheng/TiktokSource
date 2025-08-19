package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW9 {

    @SerializedName("format")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CW9) && Intrinsics.areEqual(this.LIZ, ((C0CW9) obj).LIZ);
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
        sb.append("ImageXModifyFormat(formatValue=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0CW9() {
        this(null);
    }

    public C0CW9(String str) {
        this.LIZ = str;
    }
}
