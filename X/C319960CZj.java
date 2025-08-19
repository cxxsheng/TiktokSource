package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319960CZj {

    @SerializedName("name")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319960CZj) && Intrinsics.areEqual(this.LIZ, ((C319960CZj) obj).LIZ);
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
        sb.append("POI(name=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C319960CZj() {
        this(null);
    }

    public C319960CZj(String str) {
        this.LIZ = str;
    }
}
