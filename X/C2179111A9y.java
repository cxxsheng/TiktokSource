package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179111A9y {

    @SerializedName("android")
    public final C2179101A9x LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2179111A9y) && Intrinsics.areEqual(this.LIZ, ((C2179111A9y) obj).LIZ);
    }

    public final int hashCode() {
        C2179101A9x c2179101A9x = this.LIZ;
        if (c2179101A9x == null) {
            return 0;
        }
        return c2179101A9x.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageShadowConfig(globalConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2179101A9x LIZ() {
        return this.LIZ;
    }

    public C2179111A9y() {
        this(null);
    }

    public C2179111A9y(C2179101A9x c2179101A9x) {
        this.LIZ = c2179101A9x;
    }
}
