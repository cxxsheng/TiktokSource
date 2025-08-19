package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2039007s1 {

    @SerializedName("ep_info")
    public final Object LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2039007s1) && Intrinsics.areEqual(this.LIZ, ((C2039007s1) obj).LIZ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdditionModulesData(epInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZ;
    }

    public C2039007s1() {
        this(null);
    }

    public C2039007s1(Object obj) {
        this.LIZ = obj;
    }
}
