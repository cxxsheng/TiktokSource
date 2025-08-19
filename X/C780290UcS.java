package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780290UcS {

    @SerializedName("level")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C780290UcS) && Intrinsics.areEqual(this.LIZ, ((C780290UcS) obj).LIZ);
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
        sb.append("ComponentLevelConfig(level=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C780290UcS() {
        this(null);
    }

    public C780290UcS(String str) {
        this.LIZ = str;
    }
}
