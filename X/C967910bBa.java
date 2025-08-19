package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967910bBa {

    @SerializedName("request_info")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C967910bBa) && Intrinsics.areEqual(this.LIZ, ((C967910bBa) obj).LIZ);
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
        sb.append("Extra(requestInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967910bBa() {
        this(null);
    }

    public C967910bBa(String str) {
        this.LIZ = str;
    }
}
