package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20993084e {

    @SerializedName("data")
    public C20992084d LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20993084e) && Intrinsics.areEqual(this.LIZ, ((C20993084e) obj).LIZ);
    }

    public final int hashCode() {
        C20992084d c20992084d = this.LIZ;
        if (c20992084d == null) {
            return 0;
        }
        return c20992084d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetRedDotResponse(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20992084d LIZ() {
        return this.LIZ;
    }

    public C20993084e() {
        this(null);
    }

    public C20993084e(C20992084d c20992084d) {
        this.LIZ = c20992084d;
    }
}
