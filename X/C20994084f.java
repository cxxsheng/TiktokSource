package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20994084f {

    @SerializedName("schema")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20994084f) && Intrinsics.areEqual(this.LIZ, ((C20994084f) obj).LIZ);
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
        sb.append("DcardDebugSettings(schema=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20994084f() {
        this(null);
    }

    public C20994084f(String str) {
        this.LIZ = str;
    }
}
