package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CY3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY3 {

    @SerializedName("sidebar_first_show")
    public final C0CY4 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CY3) && Intrinsics.areEqual(this.LIZ, ((C0CY3) obj).LIZ);
    }

    public final int hashCode() {
        C0CY4 c0cy4 = this.LIZ;
        if (c0cy4 == null) {
            return 0;
        }
        return c0cy4.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientBubbleConf(sidebarFirstShow=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CY3() {
        this(null);
    }

    public C0CY3(C0CY4 c0cy4) {
        this.LIZ = c0cy4;
    }
}
