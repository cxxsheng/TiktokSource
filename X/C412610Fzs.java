package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412610Fzs {

    @SerializedName("toast")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C412610Fzs) && Intrinsics.areEqual(this.LIZ, ((C412610Fzs) obj).LIZ);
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
        sb.append("EndFloatViewModel(toast=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C412610Fzs() {
        this(null);
    }

    public C412610Fzs(String str) {
        this.LIZ = str;
    }
}
