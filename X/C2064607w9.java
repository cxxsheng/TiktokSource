package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2064607w9 {

    @SerializedName("text")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2064607w9) && Intrinsics.areEqual(this.LIZ, ((C2064607w9) obj).LIZ);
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
        sb.append("Button(text=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2064607w9() {
        this(null);
    }

    public C2064607w9(String str) {
        this.LIZ = str;
    }
}
