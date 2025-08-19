package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KIV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KIV {

    @SerializedName("tips")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0KIV) && Intrinsics.areEqual(this.LIZ, ((C0KIV) obj).LIZ);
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
        sb.append("DataInfo(tips=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0KIV() {
        this(null);
    }

    public C0KIV(String str) {
        this.LIZ = str;
    }
}
