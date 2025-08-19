package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037V {

    @SerializedName("bottom_bar")
    public final C037U LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C037V) && Intrinsics.areEqual(this.LIZ, ((C037V) obj).LIZ);
    }

    public final int hashCode() {
        C037U c037u = this.LIZ;
        if (c037u == null) {
            return 0;
        }
        return c037u.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIExtraParams(bottomBar=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C037U LIZ() {
        return this.LIZ;
    }

    public C037V() {
        this(null);
    }

    public C037V(C037U c037u) {
        this.LIZ = c037u;
    }
}
