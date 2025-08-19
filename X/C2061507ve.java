package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061507ve {

    @SerializedName("can_show_sidebar_entrance")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2061507ve) && Intrinsics.areEqual(this.LIZ, ((C2061507ve) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionData(canShow=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C2061507ve() {
        this(Boolean.FALSE);
    }

    public C2061507ve(Boolean bool) {
        this.LIZ = bool;
    }
}
