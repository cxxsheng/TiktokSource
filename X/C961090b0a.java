package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961090b0a {

    @SerializedName("raw_config")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C961090b0a) && Intrinsics.areEqual(this.LIZ, ((C961090b0a) obj).LIZ);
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
        sb.append("ChatPageStaticData(rawConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C961090b0a() {
        this(null);
    }

    public C961090b0a(String str) {
        this.LIZ = str;
    }
}
